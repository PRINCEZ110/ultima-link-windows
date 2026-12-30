package com.yscoco.lib.util;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class LogUtil {
    private static final String APP_TAG = "kankaLog";

    public static void debug(String str, String str2) {
        Log.d("kankaLog " + str, str2);
    }

    public static void error(String str, String str2) {
        Log.e("kankaLog " + str, str2);
    }

    public static void info(String str, String str2) {
        Log.i("kankaLog " + str, str2);
    }
}
