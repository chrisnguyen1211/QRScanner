package com.qrcode.monetization.config;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;

public class RemoteConfigManager {
    private static final String PREFS_NAME = "qrcode_monetization_prefs";
    private static final String KEY_REMOTE_CONFIG = "remote_config";

    private final Context context;
    private final Gson gson;
    private final SharedPreferences prefs;
    private final Map<String, String> defaultConfigs;
    private Map<String, AdConfig> configMap;

    public RemoteConfigManager(Context context) {
        this.context = context;
        this.gson = new Gson();
        this.prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        this.defaultConfigs = new HashMap<>();
        this.configMap = new HashMap<>();
        initDefaultConfigs();
        loadConfigs();
    }

    private void initDefaultConfigs() {
        defaultConfigs.put("inter_splash_config", "{\"enable\":true,\"list_ads\":[{\"enable_ad\":false,\"type\":\"inter\",\"adunit\":\"ca-app-pub-5177080990623855/5260905466\"},{\"enable_ad\":true,\"type\":\"inter\",\"adunit\":\"ca-app-pub-5177080990623855/9906207967\"}]}");
        defaultConfigs.put("app_open_resume_config", "{\"enable\":true,\"list_ads\":[{\"enable_ad\":false,\"type\":\"appopen\",\"adunit\":\"ca-app-pub-5177080990623855/3101645980\"},{\"enable_ad\":true,\"type\":\"appopen\",\"adunit\":\"ca-app-pub-5177080990623855/6446219967\"}]}");
        defaultConfigs.put("native_language_config", "{\"enable\":true,\"type_layout\":\"native_small_cta_bottom\",\"list_ads\":[{\"enable_ad\":false,\"adunit\":\"ca-app-pub-5177080990623855/1884158420\"},{\"enable_ad\":true,\"adunit\":\"ca-app-pub-5177080990623855/3041936233\"}]}");
        defaultConfigs.put("native_language_dup_config", "{\"enable\":true,\"type_layout\":\"native_small_cta_bottom\",\"list_ads\":[{\"enable_ad\":false,\"adunit\":\"ca-app-pub-5177080990623855/8433863713\"},{\"enable_ad\":true,\"adunit\":\"ca-app-pub-5177080990623855/4318750074\"}]}");
        defaultConfigs.put("native_onboarding_config", "{\"enable\":true,\"type_layout\":\"native_small_cta_bottom\",\"ads_onboard1\":true,\"ads_onboard2\":true,\"ads_onboard3\":true,\"ads_onboard4\":true,\"list_ads\":[{\"enable_ad\":false,\"adunit\":\"ca-app-pub-5177080990623855/6993014874\"},{\"enable_ad\":true,\"adunit\":\"ca-app-pub-5177080990623855/5843674028\"}]}");
        defaultConfigs.put("native_onboard_fullscreen_1_config", "{\"enable\":true,\"type_layout\":\"native_fullscreen\",\"list_ads\":[{\"enable_ad\":false,\"adunit\":\"ca-app-pub-5177080990623855/4993626786\"},{\"enable_ad\":true,\"adunit\":\"ca-app-pub-5177080990623855/1086171361\"}]}");
        defaultConfigs.put("native_onboard_fullscreen_2_config", "{\"enable\":true,\"type_layout\":\"native_fullscreen\",\"list_ads\":[{\"enable_ad\":false,\"adunit\":\"ca-app-pub-5177080990623855/4993626786\"},{\"enable_ad\":true,\"adunit\":\"ca-app-pub-5177080990623855/1086171361\"}]}");
        defaultConfigs.put("native_welcome_config", "{\"enable\":true,\"type_layout\":\"native_medium_cta_bottom\",\"list_ads\":[{\"enable_ad\":false,\"adunit\":\"ca-app-pub-5177080990623855/3971874529\"},{\"enable_ad\":true,\"adunit\":\"ca-app-pub-5177080990623855/6418299808\"}]}");
        defaultConfigs.put("banner_all_config", "{\"enable\":true,\"collapsible\":\"false\",\"list_ads\":[{\"enable_ad\":false,\"adunit\":\"ca-app-pub-5177080990623855/9894599672\"},{\"enable_ad\":true,\"adunit\":\"ca-app-pub-5177080990623855/3780302839\"}]}");
        defaultConfigs.put("inter_inapp_config", "{\"enable\":true,\"interval\":60000,\"list_ads\":[{\"enable_ad\":false,\"type\":\"inter\",\"adunit\":\"ca-app-pub-5177080990623855/5955354662\"},{\"enable_ad\":true,\"type\":\"inter\",\"adunit\":\"ca-app-pub-5177080990623855/6354495282\"}]}");
    }

    private void loadConfigs() {
        String savedConfig = prefs.getString(KEY_REMOTE_CONFIG, null);
        if (savedConfig != null) {
            Map<String, String> saved = gson.fromJson(savedConfig, Map.class);
            if (saved != null) {
                for (Map.Entry<String, String> entry : saved.entrySet()) {
                    configMap.put(entry.getKey(), gson.fromJson(entry.getValue(), AdConfig.class));
                }
            }
        }
        for (Map.Entry<String, String> entry : defaultConfigs.entrySet()) {
            if (!configMap.containsKey(entry.getKey())) {
                configMap.put(entry.getKey(), gson.fromJson(entry.getValue(), AdConfig.class));
            }
        }
    }

    public void updateConfig(String configName, String jsonConfig) {
        configMap.put(configName, gson.fromJson(jsonConfig, AdConfig.class));
        saveConfigs();
    }

    private void saveConfigs() {
        Map<String, String> toSave = new HashMap<>();
        for (Map.Entry<String, AdConfig> entry : configMap.entrySet()) {
            toSave.put(entry.getKey(), gson.toJson(entry.getValue()));
        }
        prefs.edit().putString(KEY_REMOTE_CONFIG, gson.toJson(toSave)).apply();
    }

    public AdConfig getConfig(String configName) {
        return configMap.get(configName);
    }

    public String getAdUnitFromConfig(String configName, String backupAdUnit) {
        AdConfig config = configMap.get(configName);
        if (config != null && config.isEnable()) {
            for (AdConfig.AdUnit adUnit : config.getListAds()) {
                if (adUnit.isEnableAd()) {
                    return adUnit.getAdUnit();
                }
            }
        }
        return backupAdUnit;
    }

    public boolean isAdEnabled(String configName) {
        AdConfig config = configMap.get(configName);
        return config != null && config.isEnable();
    }

    public long getInterstitialInterval() {
        AdConfig config = configMap.get("inter_inapp_config");
        if (config != null) {
            return config.getInterval();
        }
        return 60000;
    }
}