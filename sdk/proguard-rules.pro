# Add project specific ProGuard rules here.
-keep class com.google.android.gms.ads.** { *; }
-keep class com.google.android.gms.ads.nativead.** { *; }
-keep class com.google.android.gms.ads.interstitial.** { *; }
-keep class com.google.android.gms.ads.appopen.** { *; }
-keep class com.qrcode.monetization.** { *; }

-dontwarn com.google.android.gms.**
-dontwarn com.google.ads.**
