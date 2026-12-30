package com.yscoco.kanha.util;

import android.os.SystemClock;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class AnrDebugLog {
    public static final String TAG = "AnrDebug";

    public static void log(String str, String str2) {
        Log.i(TAG, "[" + str + "] " + str2 + " (thread=" + Thread.currentThread().getName() + ")");
    }

    public static void logWithDuration(String str, String str2, long j2) {
        Log.i(TAG, "[" + str + "] " + str2 + " cost=" + (SystemClock.elapsedRealtime() - j2) + "ms (thread=" + Thread.currentThread().getName() + ")");
    }

    public static long start() {
        return SystemClock.elapsedRealtime();
    }
}
