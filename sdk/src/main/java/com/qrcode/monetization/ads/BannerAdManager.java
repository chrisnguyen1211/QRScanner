package com.qrcode.monetization.ads;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.qrcode.monetization.config.RemoteConfigManager;

public class BannerAdManager {
    private final Context context;
    private final RemoteConfigManager remoteConfigManager;
    private AdView adViewBannerAll;
    private AdView adViewBannerAllHF;

    public BannerAdManager(Context context, RemoteConfigManager remoteConfigManager) {
        this.context = context;
        this.remoteConfigManager = remoteConfigManager;
    }

    public void loadAd() {
        loadBannerAd("banner_all_config", "ca-app-pub-5177080990623855/3780302839", ad -> adViewBannerAll = ad);
        loadBannerAdHF("ca-app-pub-5177080990623855/9894599672", ad -> adViewBannerAllHF = ad);
    }

    private void loadBannerAd(String configName, String backupAdUnit, OnAdLoadedListener listener) {
        String adUnit = remoteConfigManager.getAdUnitFromConfig(configName, backupAdUnit);
        loadBannerAdFromUnit(adUnit, listener);
    }

    private void loadBannerAdHF(String adUnit, OnAdLoadedListener listener) {
        loadBannerAdFromUnit(adUnit, listener);
    }

    private void loadBannerAdFromUnit(String adUnit, OnAdLoadedListener listener) {
        AdView adView = new AdView(context);
        adView.setAdUnitId(adUnit);
        adView.setAdSize(AdSize.BANNER);
        adView.loadAd(new AdRequest.Builder().build());
        adView.setAdListener(new AdListener() {
            @Override
            public void onAdLoaded() {
                super.onAdLoaded();
                listener.onLoaded(adView);
            }

            @Override
            public void onAdFailedToLoad(LoadAdError adError) {
                super.onAdFailedToLoad(adError);
            }
        });
    }

    public View getBannerAllView(Activity activity) {
        return getBannerView(adViewBannerAll, adViewBannerAllHF, activity);
    }

    private View getBannerView(AdView primaryAd, AdView hfAd, Activity activity) {
        AdView adToUse = primaryAd != null ? primaryAd : hfAd;
        if (adToUse == null) return null;

        ViewGroup.LayoutParams params = new ViewGroup.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        );
        adToUse.setLayoutParams(params);
        return adToUse;
    }

    public void pauseAd(AdView adView) {
        if (adView != null) {
            adView.pause();
        }
    }

    public void resumeAd(AdView adView) {
        if (adView != null) {
            adView.resume();
        }
    }

    public void destroyAd(AdView adView) {
        if (adView != null) {
            adView.destroy();
        }
    }

    private interface OnAdLoadedListener {
        void onLoaded(AdView ad);
    }
}