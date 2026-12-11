<div align="center">

<img src=".github/images/logo.png" width="128" alt="YawStar Dance-Box logo">

# YawStar Dance-Box (Android)

**Android proxy & VPN client — [YawStar Dance-Box](https://github.com/YawStar/Dance-Box) ကို အခြေခံပြီး [sing-box](https://github.com/SagerNet/sing-box) core ဖြင့် မောင်းနှင်ထားသည်**

[![License](https://img.shields.io/badge/License-GPL--3.0-6E7781?style=flat-square)](LICENSE)

</div>

**YawStar Dance-Box** သည် Android အတွက် Kotlin ဖြင့်ရေးသားထားသော VPN/proxy client project ဖြစ်ပါသည်။ Proxy profiles နှင့် subscriptions များကို စီမံခန့်ခွဲခြင်း၊ rule-based routing စနစ်ဖြင့် traffic လမ်းကြောင်းခွဲခြင်းတို့ကို VPN အဖြစ်သော်လည်းကောင်း၊ proxy-only service အဖြစ်သော်လည်းကောင်း အသုံးပြုနိုင်ပါသည်။ 

[YawStar Dance-Box](https://github.com/YawStar/Dance-Box) desktop ဗားရှင်းနှင့် core/data model တူညီသောကြောင့် profiles များ၊ share links များ၊ route profiles များနှင့် backup ဖိုင်များကို အပြန်အလှန် ပြောင်းရွှေ့အသုံးပြုနိုင်ပါသည်။ (အသေးစိတ်လမ်းညွှန်များကို [YawStar Dance-Box Documentation](https://github.com/YawStar/Dance-Box) တွင် ကြည့်ရှုနိုင်ပါသည်။)

<p align="center">
  <img width="300" alt="App main screen" src=".github/images/screenshot.png" />
</p>

---

## စတင်အသုံးပြုခြင်း (Getting Started)

ပထမဆုံး app ကိုဖွင့်သည့်အခါ [YawStar Proxy Hunter](https://github.com/YawStar/Proxy-Hunter) ၏ subscription ကို အလိုအလျောက်ထည့်သွင်းပြီး refresh လုပ်ပေးပါမည်—
- `proxy_configs_deduplicated.txt`

ထည့်သွင်းပြီးသား subscription များကို **Profiles / Groups** ထဲတွင် တွေ့ရှိနိုင်ပြီး update လုပ်ခြင်းနှင့် server ရွေးချယ်ခြင်းတို့ကို app ထဲတွင် ဆက်လက်လုပ်ဆောင်နိုင်ပါသည်။

> **လုံခြုံရေး သတိပေးချက်-** Free proxy server များသည် မတည်ငြိမ်နိုင်သည့်အပြင် သင့် privacy လိုအပ်ချက်နှင့် မကိုက်ညီနိုင်ပါ။ မယုံကြည်ရသော proxy များမှတစ်ဆင့် အရေးကြီးသော account နှင့် password များ အသုံးပြုခြင်းကို ရှောင်ကြဉ်ပါ။

---

## ထည့်သွင်းအသုံးပြုခြင်း (Installation)

App ကို download လုပ်ရန် [GitHub Releases](`https://github.com/YawStar/Dance-Box-Android/releases`) သို့ သွားရောက်ရယူနိုင်ပါသည်။

- **စနစ်လိုအပ်ချက်-** Android 7.0 (API 24) နှင့်အထက် (Android TV အပါအဝင်) တွင် အသုံးပြုနိုင်ပါသည်။
- **CPU Architectures နှင့် Release ဖိုင်များ-** ဖုန်း၏ CPU architecture အလိုက် APK များ (`arm64-v8a`၊ `armeabi-v7a`၊ `x86_64` — ဥပမာ `YawStar-Dance-Box-1.0.3-arm64-v8a.apk`၊ `YawStar-Dance-Box-1.0.3-armeabi-v7a.apk`၊ `YawStar-Dance-Box-1.0.3-x86_64.apk`) နှင့်အတူ checksum စစ်ဆေးရန် `SHA256SUMS` နှင့် update metadata အတွက် `dance-box-update.json` တို့ကို release assets ထဲတွင် ထည့်သွင်းပေးထားပါသည်။
- **ဗားရှင်းအဟောင်းမှ ပြောင်းလဲခြင်း (Upgrading)-** Signing key မတူညီပါက (ဥပမာ- Throne 1.x မှ ပြောင်းလဲခြင်း သို့မဟုတ် signing key ပြောင်းလဲထားသော build အသစ်တင်ခြင်း) Android မှ signature conflict ပြနိုင်ပါသည်။ ထိုအခါ app အဟောင်းကို ဦးစွာ uninstall လုပ်ပြီးမှ အသစ်ကို install လုပ်ပါ။
---

## APK ဖိုင်ရွေးချယ် တပ်ဆင်ခြင်း (Choosing the Right APK)

သင့် Android စက်၏ CPU architecture (ABI) နှင့် ကိုက်ညီသော APK ဖိုင်ကို ရွေးချယ် install လုပ်ပါ—

- **`YawStar-Dance-Box-1.0.3-arm64-v8a.apk`:** ခေတ်မီ 64-bit Android ဖုန်း၊ tablet နှင့် Android TV အများစုအတွက် အသုံးပြုပါ။ ကိုယ့်စက်က 64-bit ဖြစ်ပါက ဤဖိုင်ကို ဦးစားပေး ရွေးချယ်ပါ။
- **`YawStar-Dance-Box-1.0.3-armeabi-v7a.apk`:** 32-bit Android စက်ဟောင်းများ သို့မဟုတ် 32-bit OS/system သုံးထားသော စက်များအတွက် အသုံးပြုပါ။
- **`YawStar-Dance-Box-1.0.3-x86_64.apk`:** 64-bit x86/x64 processor သုံး Android emulator များ သို့မဟုတ် PC/laptop ပေါ်ရှိ Android စနစ်များအတွက် အသုံးပြုပါ။

**မှတ်ချက်:**
- ဖိုင်အမည်များတွင် ဖုန်းမော်ဒယ်အမည်အစား CPU architecture (`arm64-v8a`၊ `armeabi-v7a`၊ `x86_64`) ကို ဖော်ပြထားပါသည်။
- ဖိုင်ပျက်စီးမှု သို့မဟုတ် ပြောင်းလဲမှု ရှိမရှိ စစ်ဆေးလိုပါက `SHA256SUMS` ဖိုင်နှင့် တိုက်ဆိုင်စစ်ဆေးနိုင်ပါသည်။
- Install လုပ်သည့်အခါ Android မှ ခွင့်ပြုချက်တောင်းပါက browser သို့မဟုတ် file manager အတွက် **Install unknown apps** ကို ဖွင့်ပေးပါ။

<ElicitationsGroup message="စက်အမျိုးအစား သို့မဟုတ် install လုပ်ရာတွင် အခက်အခဲရှိပါက အောက်ပါအတိုင်း ရွေးချယ်မေးမြန်းနိုင်ပါသည်—">
  <Elicitation label="CPU အမျိုးအစား စစ်နည်း" query="ကျွန်ုပ်၏ Android ဖုန်းသည် arm64-v8a လား armeabi-v7a လား မသေချာပါ။ မည်သို့ စစ်ဆေးရမည်နည်း။"/>
  <Elicitation label="Install error တက်နေသည်" query="APK ကို install လုပ်ရာတွင် signature conflict သို့မဟုတ် install error တက်နေပါသည်။ မည်သို့ ဖြေရှင်းရမည်နည်း။"/>
</ElicitationsGroup>

---

## ပံ့ပိုးပေးထားသော Protocols များ (Supported Protocols)

- SOCKS
- HTTP(S)
- Shadowsocks
- Trojan
- VMess
- VLESS
- TUIC
- Hysteria
- Hysteria2
- AnyTLS
- Mieru
- Snell
- NaïveProxy
- TrustTunnel
- ShadowTLS
- Wireguard
- AmneziaWG
- MASQUE
- SSH
- DNSTT / VayDNS
- MasterDNS
- Xray VLESS (XHTTP/XDrive)
- OpenVPN/OpenConnect
- Custom Outbound (Both Sing-box and Xray)
- Custom Config (Both Sing-box and Xray)
- Chaining outbounds

### Subscription နှင့် Link Formats များ
Share links များ၊ Sing-box JSON configs များ၊ v2rayN link format များအပြင် Shadowsocks နှင့် Clash format များကိုလည်း (အကန့်အသတ်ဖြင့်) ပံ့ပိုးပေးထားပါသည်။

---

## Project Layout နှင့် Build Variant

### ဖိုင်ဖွဲ့စည်းပုံ (Project Layout)
- `app/` — Android app၊ Kotlin source code နှင့် resources များ
- `.github/workflows/ci.yml` — GitHub Actions မှ unit test နှင့် APK build/artifact upload စနစ်
- `.github/actions/` — sing-box-based core၊ Android app assets နှင့် Gradle build အတွက် upstream build အဆင့်များ
- `nb4a.properties` — Package name၊ version နှင့် pinned upstream core commit အချက်အလက်များ
- `LICENSE` — GPL-3.0 license

### Build Variant
GitHub Actions workflow သည် `app:testOssDebugUnitTest` နှင့် `app:assembleOssDebug` တို့ကို run လုပ်ပြီး ABI သုံးမျိုး (`arm64-v8a`, `armeabi-v7a`, `x86_64`) အတွက် APK များကို artifact အဖြစ် ထုတ်ပေးပါသည်။ Core library နှင့် generated assets များကို upstream workflow က source မှ တိုက်ရိုက် build/download လုပ်ပါသည်။

---

### Credits
- [SagerNet/sing-box](https://github.com/SagerNet/sing-box)
- [XTLS/Xray-core](https://github.com/xtls/xray-core)
- [SagerNet/sing-box-dashboard](https://github.com/SagerNet/sing-box-dashboard)
- [MatsuriDayo/NekoBoxForAndroid](https://github.com/MatsuriDayo/NekoBoxForAndroid)
- [SagerNet/SagerNet](https://github.com/SagerNet/SagerNet)
- [shadowsocks/shadowsocks-android](https://github.com/shadowsocks/shadowsocks-android)

---

### 📜 License

This project is licensed under the GPL-3.0 License - see the [LICENSE](LICENSE) file for details.

### 👤 About the Developer

Developed with 💖 by **YawHackka**

- 🐙 GitHub: [@yawstar](https://github.com/yawstar)
- ✈️ Telegram: [@yawstarofficial](https://t.me/yawstarofficial)
- 🥷 Repository: [YawStar Proxy Hunter](https://github.com/YawStar/Proxy-Hunter)
- 📦 VPN Client: [YawStar Dance-Box](https://github.com/YawStar/Dance-Box)
- 💰 Support the author: [Donate](https://yawstardancebox.github.io/donate/)

---

<div align="center">

**[⬆ Back to Top](#top)**

Made with 💚 by YawHackka

</div>
</div>