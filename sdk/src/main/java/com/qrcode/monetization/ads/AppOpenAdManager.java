package com.qrcode.monetization.ads;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.qrcode.monetization.config.RemoteConfigManager;
import java.util.Date;

public class AppOpenAdManager {
    private final Context context;
    private final RemoteConfigManager remoteConfigManager;
    private AppOpenAd appOpenAdResume;
    private AppOpenAd appOpenAdResumeHF;
    private AppOpenAd appOpenAdSplash;
    private AppOpenAd appOpenAdSplashHF;
    private boolean isShowingAd = false;

    public AppOpenAdManager(Context context, RemoteConfigManager remoteConfigManager) {
        this.context = context;
        this.remoteConfigManager = remoteConfigManager;
    }

    public void loadAd() {
        loadResumeAd();
        loadResumeHFAd();
        loadSplashAd();
        loadSplashHFAd();
    }

    private void loadResumeAd() {
        String adUnit = remoteConfigManager.getAdUnitFromConfig("app_open_resume_config", "ca-app-pub-5177080990623855/6446219967");
        loadAppOpenAd(adUnit, ad -> appOpenAdResume = ad);
    }

    private void loadResumeHFAd() {
        String adUnit = "ca-app-pub-5177080990623855/3101645980";
        loadAppOpenAd(adUnit, ad -> appOpenAdResumeHF = ad);
    }

    private void loadSplashAd() {
        String adUnit = "ca-app-pub-5177080990623855/4877762088";
        loadAppOpenAd(adUnit, ad -> appOpenAdSplash = ad);
    }

    private void loadSplashHFAd() {
        String adUnit = "ca-app-pub-5177080990623855/6433866812";
        loadAppOpenAd(adUnit, ad -> appOpenAdSplashHF = ad);
    }

    private void loadAppOpenAd(String adUnit, OnAdLoadedListener listener) {
        AppOpenAd.load(context, adUnit, new AdRequest.Builder().build(), AppOpenAd.APP_OPEN_AD_ORIENTATION_PORTRAIT,
            new AppOpenAd.AppOpenAdLoadCallback() {
                @Override
                public void onAdLoaded(AppOpenAd ad) {
                    super.onAdLoaded(ad);
                    listener.onLoaded(ad);
                }

                @Override
                public void onAdFailedToLoad(LoadAdError adError) {
                    super.onAdFailedToLoad(adError);
                }
            });
    }

    public void showResumeAd(Activity activity, Runnable onDismissed) {
        if (isShowingAd) return;

        if (appOpenAdResume != null) {
            showAd(activity, appOpenAdResume, onDismissed);
            appOpenAdResume = null;
            loadResumeAd();
        } else if (appOpenAdResumeHF != null) {
            showAd(activity, appOpenAdResumeHF, onDismissed);
            appOpenAdResumeHF = null;
            loadResumeHFAd();
        } else {
            if (onDismissed != null) onDismissed.run();
        }
    }

    public void showSplashAd(Activity activity, Runnable onDismissed) {
        if (isShowingAd) return;

        if (appOpenAdSplash != null) {
            showAd(activity, appOpenAdSplash, onDismissed);
            appOpenAdSplash = null;
            loadSplashAd();
        } else if (appOpenAdSplashHF != null) {
            showAd(activity, appOpenAdSplashHF, onDismissed);
            appOpenAdSplashHF = null;
            loadSplashHFAd();
        } else {
            if (onDismissed != null) onDismissed.run();
        }
    }

    private void showAd(Activity activity, AppOpenAd ad, Runnable onDismissed) {
        isShowingAd = true;
        ad.setFullScreenContentCallback(new FullScreenContentCallback() {
            @Override
            public void onAdDismissedFullScreenContent() {
                super.onAdDismissedFullScreenContent();
                isShowingAd = false;
                if (onDismissed != null) onDismissed.run();
            }

            @Override
            public void onAdFailedToShowFullScreenContent(AdError adError) {
                super.onAdFailedToShowFullScreenContent(adError);
                isShowingAd = false;
                if (onDismissed != null) onDismissed.run();
            }
        });
        ad.show(activity);
    }

    public boolean isResumeAdLoaded() {
        return appOpenAdResume != null || appOpenAdResumeHF != null;
    }

    public boolean isSplashAdLoaded() {
        return appOpenAdSplash != null || appOpenAdSplashHF != null;
    }

    private interface OnAdLoadedListener {
        void onLoaded(AppOpenAd ad);
    }
}