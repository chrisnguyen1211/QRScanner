package com.qrcode.monetization;

import android.app.Application;
import android.content.Context;
import com.google.android.gms.ads.MobileAds;
import com.qrcode.monetization.ads.*;
import com.qrcode.monetization.config.RemoteConfigManager;

public class MonetizationSDK {
    private static MonetizationSDK instance;
    private Application application;
    private String appId;
    private boolean initialized = false;

    private InterstitialAdManager interstitialAdManager;
    private AppOpenAdManager appOpenAdManager;
    private NativeAdManager nativeAdManager;
    private BannerAdManager bannerAdManager;
    private RemoteConfigManager remoteConfigManager;

    private MonetizationSDK() {}

    public static synchronized MonetizationSDK getInstance() {
        if (instance == null) {
            instance = new MonetizationSDK();
        }
        return instance;
    }

    public void initialize(Application application, String appId) {
        this.application = application;
        this.appId = appId;
        MobileAds.initialize(application, appId);
        remoteConfigManager = new RemoteConfigManager(application);
        interstitialAdManager = new InterstitialAdManager(application, remoteConfigManager);
        appOpenAdManager = new AppOpenAdManager(application, remoteConfigManager);
        nativeAdManager = new NativeAdManager(application, remoteConfigManager);
        bannerAdManager = new BannerAdManager(application, remoteConfigManager);
        initialized = true;
    }

    public Application getApplication() {
        return application;
    }

    public Context getContext() {
        return application;
    }

    public boolean isInitialized() {
        return initialized;
    }

    public InterstitialAdManager getInterstitialAdManager() {
        return interstitialAdManager;
    }

    public AppOpenAdManager getAppOpenAdManager() {
        return appOpenAdManager;
    }

    public NativeAdManager getNativeAdManager() {
        return nativeAdManager;
    }

    public BannerAdManager getBannerAdManager() {
        return bannerAdManager;
    }

    public RemoteConfigManager getRemoteConfigManager() {
        return remoteConfigManager;
    }

    public void loadAllAds() {
        interstitialAdManager.loadAd();
        appOpenAdManager.loadAd();
        nativeAdManager.loadAd();
        bannerAdManager.loadAd();
    }
}