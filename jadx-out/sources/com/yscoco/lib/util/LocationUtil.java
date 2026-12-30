package com.yscoco.lib.util;

import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;

/* JADX INFO: loaded from: classes.dex */
public class LocationUtil {
    public static boolean isLocationOpen(Context context) {
        return ((LocationManager) context.getSystemService("location")).isProviderEnabled("gps");
    }

    public static void jumpLocationSetting(Context context) {
        context.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
    }
}
