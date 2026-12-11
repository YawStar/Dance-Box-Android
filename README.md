# YawStar Dance-Box (Android)

YawStar Dance-Box သည် Android အတွက် Kotlin ဖြင့် ရေးသားထားသော VPN/proxy client
project ဖြစ်သည်။ VPN tunnel နှင့် proxy profile များကို upstream **sing-box**
core ဖြင့် run လုပ်သည်။ VLESS, VMess နှင့် Shadowsocks အပါအဝင် upstream က
ပံ့ပိုးသည့် protocol များကို အသုံးပြုနိုင်သည်။

> ⚠️ **သတိပေးချက်**
> ဤ app တွင် ပါဝင်သော free proxy server များသည် မတည်ငြိမ်နိုင်ပြီး
> သင့် privacy လိုအပ်ချက်နှင့် မကိုက်ညီနိုင်ပါ။ မယုံကြည်ရသော proxy မှတစ်ဆင့်
> အရေးကြီးသော account/password များကို **မသုံးပါနှင့်**။

---

## ၁။ စတင်အသုံးပြုခြင်း (အသုံးပြုသူများအတွက်)

1. App ကို ပထမဆုံးဖွင့်သောအခါ YawStar ၏ subscription ကို အလိုအလျောက်
   ထည့်သွင်းပြီး refresh လုပ်ပေးသည်။
2. Feed မှာ `proxy_configs_deduplicated.txt` ဖြစ်ပါသည်။
3. ထည့်ထားသော subscription များကို **Profiles / Groups** ထဲတွင် တွေ့နိုင်ပြီး
   update လုပ်ခြင်းနှင့် server ရွေးချယ်ခြင်းကို app ထဲမှာပင် ဆက်လုပ်နိုင်သည်။
4. Server တစ်ခုကို ရွေးပြီး VPN ကို ချိတ်ဆက်အသုံးပြုနိုင်သည်။

---

## ၂။ Android ဖုန်းဖြင့် GitHub Actions မှ APK ထုတ်ယူခြင်း

1. Project ၏ ZIP ကို download လုပ်ပြီး extract လုပ်ပါ။
2. Extract လုပ်ထားသည့် project files အားလုံးကို GitHub repository အသစ်
   တစ်ခုထဲသို့ upload လုပ်ပါ။
3. Repository ၏ **Actions** tab ထဲဝင်ပြီး **Build YawStar Dance-Box APK**
   workflow အောင်မြင်သည်အထိ စောင့်ပါ။ Push တစ်ကြိမ်တိုင်း build စတင်မည်။
4. အောင်မြင်သွားလျှင် workflow run အောက်ဆုံးရှိ **Artifacts** မှ
   `YawStar-Dance-Box-debug-apks` ကို download လုပ်ပါ။
5. ZIP ထဲမှ သင့်ဖုန်း၏ CPU architecture နှင့် ကိုက်ညီသော APK ကို
   install လုပ်ပါ။ ခေတ်သစ် Android ဖုန်းအများစုမှာ `arm64-v8a` ဖြစ်တတ်သည်။
6. Android က install ခွင့်တောင်းပါက browser သို့မဟုတ် file manager အတွက်
   **"Install unknown apps"** ကို ခွင့်ပြုပါ။

### Signature ပြဿနာ (Update တင်ရာတွင်)

ဤ workflow သည် **debug certificate** ဖြင့် install လုပ်နိုင်သော APK များကို
ထုတ်ပေးသည်။ GitHub runner တစ်ကြိမ်နှင့်တစ်ကြိမ် debug signing key မတူနိုင်သဖြင့်
နောက် build ကို update အဖြစ်တင်ရာတွင် signature မတူဟု ပြနိုင်သည်။
ထိုအခါ **အဟောင်းကို uninstall လုပ်ပြီး** APK အသစ်ကို install လုပ်ပါ။

Release အဖြစ် ဆက်လက်ဖြန့်ချိမည်ဆိုလျှင် မိမိထိန်းသိမ်းထားသော signing key ကို
GitHub Secrets ထဲတွင် သတ်မှတ်ပြီး ကိုယ်ပိုင် signing workflow ကို
အသုံးပြုပါ။

---

## ၃။ Project ဖွဲ့စည်းပုံ (Developer များအတွက်)

| ဖိုင်/ဖိုလ်ဒါ | ရှင်းလင်းချက် |
|---|---|
| `app/` | Android app၊ Kotlin source နှင့် resources |
| `.github/workflows/ci.yml` | GitHub Actions မှ unit test နှင့် APK build/artifact upload |
| `.github/actions/` | sing-box-based core၊ Android app assets နှင့် Gradle build အတွက် upstream build steps |
| `nb4a.properties` | Package name, version နှင့် pinned upstream core commit |
| `LICENSE` | GPL-3.0 license |

### Build Variant

GitHub Actions workflow သည် အောက်ပါတို့ကို run လုပ်သည် —

- `app:testOssDebugUnitTest`
- `app:assembleOssDebug`

ပြီးနောက် ABI သုံးမျိုးအတွက် APK များကို artifact အဖြစ် ထုတ်ပေးသည် —

- `arm64-v8a`
- `armeabi-v7a`
- `x86_64`

Core library နှင့် generated assets များကို upstream workflow မှ source ကနေ
build/download လုပ်သည်။

---

## ၄။ မူရင်း project နှင့် license

ဤ repository သည် [throneproj/ThroneForAndroid](https://github.com/throneproj/ThroneForAndroid)
ကို အခြေခံထားသော **community customization** ဖြစ်သည်။

- မူရင်း Throne/sing-box project **မဟုတ်ပါ**
- ၎င်းတို့၏ တရားဝင် release သို့မဟုတ် ထောက်ခံမှုလည်း **မဟုတ်ပါ**
- App source, attribution နှင့် GPL-3.0 license ကို ဆက်လက်ထည့်သွင်းထားသည်

ပြင်ဆင်ချက်များနှင့် license ဆိုင်ရာ အသေးစိတ်ကို
[YAWSTAR_MODIFICATIONS.md](YAWSTAR_MODIFICATIONS.md) တွင် ဖတ်ပါ။

---

## ၅။ ပံ့ပိုးမှုနှင့် တုံ့ပြန်ချက်

- Bug report သို့မဟုတ် feature request အတွက် repository ၏ **Issues** ကို
  အသုံးပြုပါ။
- ဤ project သည် community-driven ဖြစ်ပြီး တရားဝင် support မရှိပါ။