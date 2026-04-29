package com.qrcode.monetization.ads;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.qrcode.monetization.R;
import com.qrcode.monetization.config.RemoteConfigManager;

public class NativeAdManager {
    private final Context context;
    private final RemoteConfigManager remoteConfigManager;
    private NativeAd nativeAdLanguage;
    private NativeAd nativeAdLanguageHF;
    private NativeAd nativeAdLanguageDup;
    private NativeAd nativeAdLanguageDupHF;
    private NativeAd nativeAdOnboarding;
    private NativeAd nativeAdOnboardingHF;
    private NativeAd nativeAdOnboardingFullscreen;
    private NativeAd nativeAdOnboardingFullscreenHF;
    private NativeAd nativeAdWelcome;
    private NativeAd nativeAdWelcomeHF;

    public NativeAdManager(Context context, RemoteConfigManager remoteConfigManager) {
        this.context = context;
        this.remoteConfigManager = remoteConfigManager;
    }

    public void loadAd() {
        loadNativeAd("native_language_config", "ca-app-pub-5177080990623855/3041936233", ad -> nativeAdLanguage = ad);
        loadNativeAdHF("ca-app-pub-5177080990623855/1884158420", ad -> nativeAdLanguageHF = ad);
        loadNativeAd("native_language_dup_config", "ca-app-pub-5177080990623855/4318750074", ad -> nativeAdLanguageDup = ad);
        loadNativeAdHF("ca-app-pub-5177080990623855/8433863713", ad -> nativeAdLanguageDupHF = ad);
        loadNativeAd("native_onboarding_config", "ca-app-pub-5177080990623855/5843674028", ad -> nativeAdOnboarding = ad);
        loadNativeAdHF("ca-app-pub-5177080990623855/6993014874", ad -> nativeAdOnboardingHF = ad);
        loadNativeAd("native_onboard_fullscreen_1_config", "ca-app-pub-5177080990623855/1086171361", ad -> nativeAdOnboardingFullscreen = ad);
        loadNativeAdHF("ca-app-pub-5177080990623855/4993626786", ad -> nativeAdOnboardingFullscreenHF = ad);
        loadNativeAd("native_welcome_config", "ca-app-pub-5177080990623855/6418299808", ad -> nativeAdWelcome = ad);
        loadNativeAdHF("ca-app-pub-5177080990623855/3971874529", ad -> nativeAdWelcomeHF = ad);
    }

    private void loadNativeAd(String configName, String backupAdUnit, OnAdLoadedListener listener) {
        String adUnit = remoteConfigManager.getAdUnitFromConfig(configName, backupAdUnit);
        loadNativeAdFromUnit(adUnit, listener);
    }

    private void loadNativeAdHF(String adUnit, OnAdLoadedListener listener) {
        loadNativeAdFromUnit(adUnit, listener);
    }

    private void loadNativeAdFromUnit(String adUnit, OnAdLoadedListener listener) {
        AdLoader adLoader = new AdLoader.Builder(context, adUnit)
            .forNativeAd(ad -> listener.onLoaded(ad))
            .withAdListener(new AdListener() {
                @Override
                public void onAdFailedToLoad(LoadAdError adError) {
                    super.onAdFailedToLoad(adError);
                }
            })
            .build();
        adLoader.loadAd(new AdRequest.Builder().build());
    }

    public View getLanguageAdView(ViewGroup parent, Activity activity) {
        return getNativeAdView(nativeAdLanguage, nativeAdLanguageHF, parent, activity, "native_small_cta_bottom");
    }

    public View getLanguageDupAdView(ViewGroup parent, Activity activity) {
        return getNativeAdView(nativeAdLanguageDup, nativeAdLanguageDupHF, parent, activity, "native_small_cta_bottom");
    }

    public View getOnboardingAdView(ViewGroup parent, Activity activity) {
        return getNativeAdView(nativeAdOnboarding, nativeAdOnboardingHF, parent, activity, "native_small_cta_bottom");
    }

    public View getOnboardingFullscreenAdView(ViewGroup parent, Activity activity) {
        return getNativeAdView(nativeAdOnboardingFullscreen, nativeAdOnboardingFullscreenHF, parent, activity, "native_fullscreen");
    }

    public View getWelcomeAdView(ViewGroup parent, Activity activity) {
        return getNativeAdView(nativeAdWelcome, nativeAdWelcomeHF, parent, activity, "native_medium_cta_bottom");
    }

    private View getNativeAdView(NativeAd primaryAd, NativeAd hfAd, ViewGroup parent, Activity activity, String layoutType) {
        NativeAd adToUse = primaryAd != null ? primaryAd : hfAd;
        if (adToUse == null) return null;

        int layoutRes = getLayoutResource(layoutType);
        NativeAdView adView = (NativeAdView) LayoutInflater.from(activity).inflate(layoutRes, parent, false);
        adView.setNativeAd(adToUse);
        return adView;
    }

    private int getLayoutResource(String layoutType) {
        switch (layoutType) {
            case "native_small_cta_top":
                return R.layout.native_small_cta_top;
            case "native_small_cta_bottom":
                return R.layout.native_small_cta_bottom;
            case "native_medium_cta_top":
                return R.layout.native_medium_cta_top;
            case "native_medium_cta_bottom":
                return R.layout.native_medium_cta_bottom;
            case "native_fullscreen":
                return R.layout.native_fullscreen;
            default:
                return R.layout.native_small_cta_bottom;
        }
    }

    public void destroyAd(NativeAd ad) {
        if (ad != null) {
            ad.destroy();
        }
    }

    private interface OnAdLoadedListener {
        void onLoaded(NativeAd ad);
    }
}