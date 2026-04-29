# QRScanner Monetization SDK

SDK monetization cho ứng dụng QR Code với AdMob.

## Ads Configuration

| Ad Type | Ad Unit | Config Key |
|---------|---------|------------|
| Inter Splash | ca-app-pub-5177080990623855/9906207967 | inter_splash_config |
| Inter Splash HF | ca-app-pub-5177080990623855/5260905466 | |
| Inter All | ca-app-pub-5177080990623855/6354495282 | inter_inapp_config |
| Inter All HF | ca-app-pub-5177080990623855/5955354662 | |
| AppOpen Resume | ca-app-pub-5177080990623855/6446219967 | app_open_resume_config |
| AppOpen Resume HF | ca-app-pub-5177080990623855/3101645980 | |
| AppOpen Splash | ca-app-pub-5177080990623855/4877762088 | |
| AppOpen Splash HF | ca-app-pub-5177080990623855/6433866812 | |
| Native Language | ca-app-pub-5177080990623855/3041936233 | native_language_config |
| Native Language HF | ca-app-pub-5177080990623855/1884158420 | |
| Native Language Dup | ca-app-pub-5177080990623855/4318750074 | native_language_dup_config |
| Native Language Dup HF | ca-app-pub-5177080990623855/8433863713 | |
| Native Onboarding | ca-app-pub-5177080990623855/5843674028 | native_onboarding_config |
| Native Onboarding HF | ca-app-pub-5177080990623855/6993014874 | |
| Native Onboarding Fullscreen 1 | ca-app-pub-5177080990623855/1086171361 | native_onboard_fullscreen_1_config |
| Native Onboarding Fullscreen HF | ca-app-pub-5177080990623855/4993626786 | |
| Native Onboarding Fullscreen 2 | ca-app-pub-5177080990623855/1086171361 | native_onboard_fullscreen_2_config |
| Native Welcome | ca-app-pub-5177080990623855/6418299808 | native_welcome_config |
| Native Welcome HF | ca-app-pub-5177080990623855/3971874529 | |
| Banner All | ca-app-pub-5177080990623855/3780302839 | banner_all_config |
| Banner All HF | ca-app-pub-5177080990623855/9894599672 | |

## Setup

### Step 1: Clone và thêm vào project

```bash
# Clone repo
git clone https://github.com/chrisnguyen1211/QRScanner.git

# Hoặc copy folder `sdk` vào project của bạn
```

### Step 2: Cấu hình settings.gradle

```gradle
// settings.gradle
include ':sdk'
project(':sdk').projectDir = new File(rootProject.projectDir, '../QRScanner/sdk')
```

### Step 3: Thêm dependency vào app/build.gradle

```gradle
dependencies {
    implementation project(':sdk')
}
```

### Step 4: Thêm vào AndroidManifest.xml

```xml
<application
    android:name=".MyApp"
    ...>

    <meta-data
        android:name="com.google.android.gms.ads.APPLICATION_ID"
        android:value="ca-app-pub-5177080990623855~1213015094"/>
</application>
```

### Step 5: Thêm ProGuard rules

```proguard
# proguard-rules.pro
-keep class com.qrcode.monetization.** { *; }
-keep class com.google.android.gms.ads.** { *; }
```

## Sử dụng

### Khởi tạo SDK

```java
// MyApp.java
public class MyApp extends Application {
    @Override
    public void onCreate() {
        super.onCreate();

        String appId = "ca-app-pub-5177080990623855~1213015094";
        MonetizationSDK sdk = MonetizationSDK.getInstance();
        sdk.initialize(this, appId);
        sdk.loadAllAds();
    }
}
```

### Interstitial Ads

**Inter Splash - hiển thị sau màn Splash:**

```java
MonetizationSDK.getInstance().getInterstitialAdManager()
    .showSplashAd(activity, () -> {
        // Chuyển sang màn chính
        startActivity(new Intent(this, MainActivity.class));
        finish();
    });
```

**Inter All - hiển thị khi nhấn nút back, tạo QR code:**

```java
MonetizationSDK.getInstance().getInterstitialAdManager()
    .showAllAd(activity, () -> {
        // Thực hiện action
        createQRCode();
    });
```

### AppOpen Ads

**Khi user thoát app và quay lại:**

```java
@Override
protected void onResume() {
    super.onResume();
    MonetizationSDK.getInstance().getAppOpenAdManager()
        .showResumeAd(this, null);
}
```

### Banner Ads

```java
// Trong Activity hoặc Fragment
View bannerView = MonetizationSDK.getInstance().getBannerAdManager()
    .getBannerAllView(activity);
container.addView(bannerView);
```

### Native Ads

**Native Language (dưới cùng màn Language):**

```java
View nativeView = MonetizationSDK.getInstance().getNativeAdManager()
    .getLanguageAdView(parentContainer, activity);
container.addView(nativeView);
```

**Native Onboarding:**

```java
View nativeView = MonetizationSDK.getInstance().getNativeAdManager()
    .getOnboardingAdView(parentContainer, activity);
```

**Native Fullscreen (giữa màn onboard):**

```java
View nativeView = MonetizationSDK.getInstance().getNativeAdManager()
    .getOnboardingFullscreenAdView(parentContainer, activity);
```

**Native Welcome (màn choose barcode type):**

```java
View nativeView = MonetizationSDK.getInstance().getNativeAdManager()
    .getWelcomeAdView(parentContainer, activity);
```

## Native Layout Types

| Type | Mô tả |
|------|-------|
| `native_small_cta_top` | Native không media, CTA ở trên |
| `native_small_cta_bottom` | Native không media, CTA ở dưới |
| `native_medium_cta_top` | Native có media, CTA ở trên |
| `native_medium_cta_bottom` | Native có media, CTA ở dưới |
| `native_fullscreen` | Native full màn hình |

## Remote Config

SDK hỗ trợ Remote Config để thay đổi cấu hình ads từ xa:

```java
// Cập nhật config
MonetizationSDK.getInstance().getRemoteConfigManager()
    .updateConfig("inter_inapp_config", jsonString);
```

## License

MIT License
