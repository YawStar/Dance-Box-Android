package io.nekohasekai.sagernet.ui

import android.content.Context
import io.nekohasekai.sagernet.database.GroupRepo
import io.nekohasekai.sagernet.database.ProfileManager
import io.nekohasekai.sagernet.group.SubscriptionClient
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import java.util.concurrent.atomic.AtomicBoolean

/** Adds the owner's two requested feeds on first launch; updates and connection handling stay with Throne's core. */
object YawStarSubscriptions {
    private const val PREFS = "yawstar_subscriptions"
    private const val DEFAULT_REMOVED = "default_group_removed"
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val adding = AtomicBoolean(false)

    private data class Feed(val key: String, val url: String, val title: String)

    private val feeds = listOf(
        Feed(
            key = "deduplicated_added",
            url = "https://raw.githubusercontent.com/YawStar/Proxy-Hunter/refs/heads/main/configs/proxy_configs_deduplicated.txt",
            title = "🎯 YS Proxy Hunter",
        )
    )

    /**
     * Drops the empty "Default" group once, so the feed group is the only tab. Default is the group created first (lowest
     * id); it is only removed when it is a manual group with no profiles and another group exists, so nothing the user
     * added is lost, and GroupRepo.delete never removes the last group. Runs once: a group made later is left alone.
     */
    private suspend fun removeEmptyDefaultGroup(preferences: android.content.SharedPreferences) {
        if (preferences.getBoolean(DEFAULT_REMOVED, false)) return
        val groups = GroupRepo.all()
        val default = groups.minByOrNull { it.id }
        if (groups.size > 1 && default != null && default.url.isBlank() && ProfileManager.memberIds(default.id).isEmpty()) {
            GroupRepo.delete(default.id)
        }
        preferences.edit().putBoolean(DEFAULT_REMOVED, true).apply()
    }

    fun addOnFirstLaunch(activity: MainActivity) {
        val preferences = activity.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        if (feeds.all { preferences.getBoolean(it.key, false) } &&
            preferences.getBoolean(DEFAULT_REMOVED, false)
        ) return
        if (!adding.compareAndSet(false, true)) return

        scope.launch {
            try {
                for (feed in feeds) {
                    if (preferences.getBoolean(feed.key, false)) continue

                    // Avoid creating duplicates if setup was interrupted after the group was written.
                    if (GroupRepo.all().any { it.url == feed.url }) {
                        preferences.edit().putBoolean(feed.key, true).apply()
                        continue
                    }

                    val groupId = SubscriptionClient.subscribeUrl(feed.url, feed.title, autoUpdate = true)
                    if (groupId > 0L) preferences.edit().putBoolean(feed.key, true).apply()
                }
                if (feeds.all { preferences.getBoolean(it.key, false) }) removeEmptyDefaultGroup(preferences)
            } finally {
                adding.set(false)
            }
        }
    }
}
