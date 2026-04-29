package com.qrcode.monetization.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class AdConfig {
    @SerializedName("enable")
    private boolean enable;

    @SerializedName("list_ads")
    private List<AdUnit> listAds;

    @SerializedName("type_layout")
    private String typeLayout;

    @SerializedName("interval")
    private long interval;

    @SerializedName("collapsible")
    private String collapsible;

    @SerializedName("ads_onboard1")
    private boolean adsOnboard1;

    @SerializedName("ads_onboard2")
    private boolean adsOnboard2;

    @SerializedName("ads_onboard3")
    private boolean adsOnboard3;

    @SerializedName("ads_onboard4")
    private boolean adsOnboard4;

    public boolean isEnable() {
        return enable;
    }

    public List<AdUnit> getListAds() {
        return listAds;
    }

    public String getTypeLayout() {
        return typeLayout;
    }

    public long getInterval() {
        return interval;
    }

    public String getCollapsible() {
        return collapsible;
    }

    public boolean isAdsOnboard1() {
        return adsOnboard1;
    }

    public boolean isAdsOnboard2() {
        return adsOnboard2;
    }

    public boolean isAdsOnboard3() {
        return adsOnboard3;
    }

    public boolean isAdsOnboard4() {
        return adsOnboard4;
    }

    public static class AdUnit {
        @SerializedName("enable_ad")
        private boolean enableAd;

        @SerializedName("adunit")
        private String adUnit;

        @SerializedName("type")
        private String type;

        public boolean isEnableAd() {
            return enableAd;
        }

        public String getAdUnit() {
            return adUnit;
        }

        public String getType() {
            return type;
        }
    }
}