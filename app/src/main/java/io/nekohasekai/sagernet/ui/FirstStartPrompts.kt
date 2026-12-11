package io.nekohasekai.sagernet.ui

import android.Manifest
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import io.nekohasekai.sagernet.R
import io.nekohasekai.sagernet.SagerNet
import io.nekohasekai.sagernet.database.DataStore
import io.nekohasekai.sagernet.ui.settings.GeneralSettingsFragment
import io.nekohasekai.sagernet.utils.BatteryOptimizations

/**
 * The first start: the notification permission (13+), then the battery-optimization exemption, each asked once.
 * [shown] is set before the battery prompt shows, so a kill or a rotation never asks twice. Create it while the
 * activity initialises.
 */
class FirstStartPrompts(private val activity: MainActivity) {

    private val notificationPermission = activity.registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { askBattery() }

    private val batteryRequest = activity.registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) {
        // The request reports nothing useful: ask the system what was decided.
        if (!BatteryOptimizations.isIgnoring(activity)) showLaterHint()
        finish()
    }

    /**
     * Kept out of the database: a reinstall restores it from the cloud backup (only sager_net.db is backed up), and
     * the prompts must run again there. An upgrade carries the old database flag over; a fresh install that got the
     * database back from a backup (first install time == last update time) does not.
     */
    private val prefs by lazy { activity.getSharedPreferences(PREFS, Context.MODE_PRIVATE) }

    private var shown: Boolean
        get() {
            if (prefs.contains(KEY_SHOWN)) return prefs.getBoolean(KEY_SHOWN, false)
            val info = try {
                activity.packageManager.getPackageInfo(activity.packageName, 0)
            } catch (_: PackageManager.NameNotFoundException) {
                null
            }
            val upgraded = info != null && info.lastUpdateTime > info.firstInstallTime
            return (DataStore.batteryPromptShown && upgraded).also { shown = it }
        }
        set(value) = prefs.edit().putBoolean(KEY_SHOWN, value).apply()

    /** Runs once when the whole first-start sequence (welcome, then the permission prompts) has ended or was skipped. */
    private var onFinished: (() -> Unit)? = null

    private fun finish() {
        val done = onFinished ?: return
        onFinished = null
        done()
    }

    /**
     * [onFinished] runs after the sequence, or at once when there is nothing to show: work that pops up its own dialog
     * (the feed import report) waits for it instead of landing on top of the welcome pages.
     */
    fun start(onFinished: () -> Unit = {}) {
        this.onFinished = onFinished
        if (shown) {
            finish()
            return
        }
        if (prefs.getBoolean(KEY_WELCOME, false)) askPermissions() else showWelcome()
    }

    /** Page 1: what the feed tab is and how to connect. Anything but "Next" (Skip, back, outside tap) skips ahead. */
    private fun showWelcome() {
        if (activity.isFinishing || activity.isDestroyed) return
        MaterialAlertDialogBuilder(activity)
            .setTitle(R.string.welcome_title)
            .setMessage(
                activity.getString(
                    R.string.welcome_message,
                    activity.getString(R.string.profiles_test),
                    activity.getString(R.string.profiles_test_url),
                    activity.getString(R.string.test_panel_action_select_fastest),
                )
            )
            .setPositiveButton(R.string.welcome_next) { _, _ -> showWelcomePermissions() }
            .setNegativeButton(R.string.welcome_skip) { _, _ -> finishWelcome() }
            .setOnCancelListener { finishWelcome() }
            .show()
    }

    /** Page 2: why the notification and battery prompts that follow are asked. */
    private fun showWelcomePermissions() {
        if (activity.isFinishing || activity.isDestroyed) return
        MaterialAlertDialogBuilder(activity)
            .setTitle(R.string.welcome_permissions_title)
            .setMessage(R.string.welcome_permissions_message)
            .setPositiveButton(R.string.welcome_continue) { _, _ -> finishWelcome() }
            .setOnCancelListener { finishWelcome() }
            .show()
    }

    /** Remembered once the welcome ends, so it never repeats; a kill before this shows it again next launch. */
    private fun finishWelcome() {
        prefs.edit().putBoolean(KEY_WELCOME, true).apply()
        askPermissions()
    }

    private fun askPermissions() {
        if (shown) {
            finish()
            return
        }
        if (Build.VERSION.SDK_INT >= 33 && !SagerNet.isTv &&
            ContextCompat.checkSelfPermission(activity, Manifest.permission.POST_NOTIFICATIONS) !=
            PackageManager.PERMISSION_GRANTED
        ) {
            if (activity.shouldShowRequestPermissionRationale(Manifest.permission.POST_NOTIFICATIONS)) {
                MaterialAlertDialogBuilder(activity)
                    .setTitle(R.string.notification_permission)
                    .setMessage(R.string.notification_permission_rationale)
                    .setPositiveButton(R.string.wifi_permission_continue) { _, _ -> requestNotifications() }
                    .setNegativeButton(R.string.not_now) { _, _ -> askBattery() }
                    .setOnCancelListener { askBattery() }
                    .show()
            } else {
                requestNotifications()
            }
        } else {
            askBattery()
        }
    }

    private fun requestNotifications() {
        try {
            notificationPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
        } catch (_: ActivityNotFoundException) {
            askBattery()
        }
    }

    private fun askBattery() {
        if (shown) {
            finish()
            return
        }
        shown = true
        if (BatteryOptimizations.isIgnoring(activity)) {
            finish()
            return
        }
        // No request screen (TVs, trimmed ROMs): nothing to offer.
        val intent = BatteryOptimizations.requestIntent(activity)
        if (intent == null) {
            finish()
            return
        }
        if (activity.isFinishing || activity.isDestroyed) return
        MaterialAlertDialogBuilder(activity)
            .setTitle(R.string.battery_prompt_title)
            .setMessage(R.string.battery_prompt_message)
            .setPositiveButton(R.string.battery_prompt_allow) { _, _ ->
                try {
                    batteryRequest.launch(intent)
                } catch (_: ActivityNotFoundException) {
                    showLaterHint()
                    finish()
                } catch (_: SecurityException) {
                    showLaterHint()
                    finish()
                }
            }
            .setNegativeButton(R.string.not_now) { _, _ ->
                showLaterHint()
                finish()
            }
            .setOnCancelListener {
                showLaterHint()
                finish()
            }
            .show()
    }

    private fun showLaterHint() {
        if (activity.isFinishing || activity.isDestroyed) return
        activity.snackbar(R.string.battery_prompt_later).setAction(R.string.settings) {
            activity.openSettingsScreen(
                GeneralSettingsFragment::class.java.name, activity.getString(R.string.settings_general)
            )
        }.show()
    }

    private companion object {
        const val PREFS = "first_start"
        const val KEY_SHOWN = "prompts_shown"
        const val KEY_WELCOME = "welcome_shown"
    }
}
