# YawStar Dance-Box (Android)

YawStar Dance-Box သည် Android အတွက် Kotlin ဖြင့်ရေးထားသော VPN/proxy client project ဖြစ်သည်။ Throne for Android ကို အခြေခံထားပြီး VPN tunnel နှင့် proxy profiles ကို upstream sing-box core ဖြင့် run လုပ်သည်။ VLESS, VMess နှင့် Shadowsocks အပါအဝင် upstream က ပံ့ပိုးသည့် protocol များကို အသုံးပြုနိုင်သည်။

## စတင်အသုံးပြုခြင်း

ပထမဆုံး app ကိုဖွင့်သည့်အခါ YawStar ရဲ့ subscription နှစ်ခုကို အလိုအလျောက်ထည့်ပြီး refresh လုပ်ပေးသည်။ Feed များမှာ `proxy_configs_deduplicated.txt` နှင့် `proxy_configs_tested.txt` ဖြစ်သည်။ ထည့်ထားသော subscription များကို Profiles/Groups ထဲတွင် တွေ့နိုင်ပြီး update နှင့် server ရွေးချယ်မှုကို app ထဲတွင် ဆက်လုပ်နိုင်သည်။ Free proxy server များသည် မတည်ငြိမ်နိုင်ပြီး သင့်ရဲ့ privacy လိုအပ်ချက်နှင့်မကိုက်နိုင်ပါ။ မယုံကြည်ရသော proxy မှတစ်ဆင့် အရေးကြီးသော account/password များ မသုံးပါနှင့်။

## Android ဖုန်းဖြင့် GitHub Actions ကနေ APK ထုတ်ရန်

1. ZIP ကို download လုပ်ပြီး extract လုပ်ပါ။ Extract လုပ်ထားသည့် project files အားလုံးကို GitHub repository အသစ်တစ်ခုထဲ upload လုပ်ပါ။
2. Repository ရဲ့ **Actions** tab ထဲဝင်ပြီး **Build YawStar Dance-Box APK** workflow အောင်မြင်သည်အထိ စောင့်ပါ။ Push တစ်ကြိမ်တိုင်း build စတင်မည်။
3. အောင်မြင်သွားလျှင် workflow run အောက်ဆုံးရှိ **Artifacts** မှ `YawStar-Dance-Box-debug-apks` ကို download လုပ်ပါ။ ZIP ထဲက သင့်ဖုန်းရဲ့ CPU architecture နှင့်ကိုက်ညီသော APK ကို install လုပ်ပါ။ ခေတ်သစ် Android ဖုန်းအများစုမှာ `arm64-v8a` ဖြစ်တတ်သည်။
4. Android က install ခွင့်တောင်းပါက browser သို့မဟုတ် file manager အတွက် “Install unknown apps” ခွင့်ပြုပါ။

ဒီ workflow က debug certificate ဖြင့် install လုပ်နိုင်သော APK များကို ထုတ်ပေးသည်။ GitHub runner တစ်ကြိမ်နဲ့တစ်ကြိမ် debug signing key မတူနိုင်သဖြင့် နောက် build ကို update အဖြစ်တင်ရာတွင် signature မတူဟု ပြနိုင်သည်။ ထိုအခါ အဟောင်းကို uninstall လုပ်ပြီး APK အသစ်ကို install လုပ်ပါ။ Release အဖြစ်ဆက်လက်ဖြန့်ချိမည်ဆိုလျှင် မိမိထိန်းသိမ်းထားသော signing key ကို GitHub Secrets ထဲသတ်မှတ်ပြီး ကိုယ်ပိုင် signing workflow သုံးပါ။

## မူရင်း project နှင့် license

ဤ repository သည် [throneproj/ThroneForAndroid](https://github.com/throneproj/ThroneForAndroid) ကို အခြေခံထားသော community customization ဖြစ်သည်။ မူရင်း Throne/sing-box project မဟုတ်သလို ၎င်းတို့၏ တရားဝင် release သို့မဟုတ် ထောက်ခံမှုလည်း မဟုတ်ပါ။ App source, attribution နှင့် GPL-3.0 license ကို ဆက်လက်ထည့်သွင်းထားသည်။ ပြင်ဆင်ချက်များနှင့် license ဆိုင်ရာ အသေးစိတ်ကို [YAWSTAR_MODIFICATIONS.md](YAWSTAR_MODIFICATIONS.md) တွင်ဖတ်ပါ။

## Project layout

- `app/` — Android app၊ Kotlin source နှင့် resources
- `.github/workflows/ci.yml` — GitHub Actions မှ unit test နှင့် APK build/artifact upload
- `.github/actions/` — sing-box-based core, Android app assets နှင့် Gradle build အတွက် upstream build steps
- `nb4a.properties` — package name, version နှင့် pinned upstream core commit
- `LICENSE` — GPL-3.0 license

## Build variant

GitHub Actions workflow သည် `app:testOssDebugUnitTest` နှင့် `app:assembleOssDebug` ကို run လုပ်ပြီး ABI သုံးမျိုး (`arm64-v8a`, `armeabi-v7a`, `x86_64`) အတွက် APK များကို artifact အဖြစ်ထုတ်ပေးသည်။ Core library နှင့် generated assets များကို upstream workflow က source ကနေ build/download လုပ်သည်။
