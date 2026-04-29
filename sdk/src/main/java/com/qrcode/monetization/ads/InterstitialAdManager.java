package com.qrcode.monetization.ads;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.qrcode.monetization.config.RemoteConfigManager;

public class InterstitialAdManager {
    private final Context context;
    private final RemoteConfigManager remoteConfigManager;
    private InterstitialAd interstitialAdSplash;
    private InterstitialAd interstitialAdSplashHF;
    private InterstitialAd interstitialAdAll;
    private InterstitialAd interstitialAdAllHF;
    private long lastInterstitialShowTime = 0;
    private InterstitialAdLoadCallback loadCallback;

    public InterstitialAdManager(Context context, RemoteConfigManager remoteConfigManager) {
        this.context = context;
        this.remoteConfigManager = remoteConfigManager;
        this.loadCallback = createLoadCallback();
    }

    private InterstitialAdLoadCallback createLoadCallback() {
        return new InterstitialAdLoadCallback() {
            @Override
            public void onAdLoaded(InterstitialAd ad) {
                super.onAdLoaded(ad);
            }

            @Override
            public void onAdFailedToLoad(LoadAdError adError) {
                super.onAdFailedToLoad(adError);
            }
        };
    }

    public void loadAd() {
        loadSplashAd();
        loadSplashHFAd();
        loadAllAd();
        loadAllHFAd();
    }

    private void loadSplashAd() {
        String adUnit = remoteConfigManager.getAdUnitFromConfig("inter_splash_config", "ca-app-pub-5177080990623855/9906207967");
        loadInterstitialAd(adUnit, ad -> interstitialAdSplash = ad);
    }

    private void loadSplashHFAd() {
        String adUnit = "ca-app-pub-5177080990623855/5260905466";
        loadInterstitialAd(adUnit, ad -> interstitialAdSplashHF = ad);
    }

    private void loadAllAd() {
        String adUnit = remoteConfigManager.getAdUnitFromConfig("inter_inapp_config", "ca-app-pub-5177080990623855/6354495282");
        loadInterstitialAd(adUnit, ad -> interstitialAdAll = ad);
    }

    private void loadAllHFAd() {
        String adUnit = "ca-app-pub-5177080990623855/5955354662";
        loadInterstitialAd(adUnit, ad -> interstitialAdAllHF = ad);
    }

    private void loadInterstitialAd(String adUnit, OnAdLoadedListener listener) {
        AdRequest adRequest = new AdRequest.Builder().build();
        InterstitialAd.load(context, adUnit, adRequest, new InterstitialAdLoadCallback() {
            @Override
            public void onAdLoaded(InterstitialAd ad) {
                super.onAdLoaded(ad);
                listener.onLoaded(ad);
            }

            @Override
            public void onAdFailedToLoad(LoadAdError adError) {
                super.onAdFailedToLoad(adError);
            }
        });
    }

    public void showSplashAd(Activity activity, Runnable onDismissed) {
        if (interstitialAdSplash != null) {
            interstitialAdSplash.setFullScreenContentCallback(createFullScreenCallback(onDismissed));
            interstitialAdSplash.show(activity);
            interstitialAdSplash = null;
            loadSplashAd();
        } else if (interstitialAdSplashHF != null) {
            interstitialAdSplashHF.setFullScreenContentCallback(createFullScreenCallback(onDismissed));
            interstitialAdSplashHF.show(activity);
            interstitialAdSplashHF = null;
            loadSplashHFAd();
        } else {
            if (onDismissed != null) onDismissed.run();
        }
    }

    public void showAllAd(Activity activity, Runnable onDismissed) {
        long interval = remoteConfigManager.getInterstitialInterval();
        if (System.currentTimeMillis() - lastInterstitialShowTime < interval) {
            if (onDismissed != null) onDismissed.run();
            return;
        }

        if (interstitialAdAll != null) {
            interstitialAdAll.setFullScreenContentCallback(createFullScreenCallback(onDismissed));
            interstitialAdAll.show(activity);
            interstitialAdAll = null;
            lastInterstitialShowTime = System.currentTimeMillis();
            loadAllAd();
        } else if (interstitialAdAllHF != null) {
            interstitialAdAllHF.setFullScreenContentCallback(createFullScreenCallback(onDismissed));
            interstitialAdAllHF.show(activity);
            interstitialAdAllHF = null;
            lastInterstitialShowTime = System.currentTimeMillis();
            loadAllHFAd();
        } else {
            if (onDismissed != null) onDismissed.run();
        }
    }

    private FullScreenContentCallback createFullScreenCallback(Runnable onDismissed) {
        return new FullScreenContentCallback() {
            @Override
            public void onAdDismissedFullScreenContent() {
                super.onAdDismissedFullScreenContent();
                if (onDismissed != null) onDismissed.run();
            }

            @Override
            public void onAdFailedToShowFullScreenContent(AdError adError) {
                super.onAdFailedToShowFullScreenContent(adError);
                if (onDismissed != null) onDismissed.run();
            }
        };
    }

    public boolean isSplashAdLoaded() {
        return interstitialAdSplash != null || interstitialAdSplashHF != null;
    }

    public boolean isAllAdLoaded() {
        return interstitialAdAll != null || interstitialAdAllHF != null;
    }

    public void resetInterstitialTimer() {
        lastInterstitialShowTime = 0;
    }

    private interface OnAdLoadedListener {
        void onLoaded(InterstitialAd ad);
    }
}