package com.yscoco.kanha.util;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import com.yscoco.lib.util.LogUtil;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class PerformanceUtils {
    private static final int CORE_POOL_SIZE;
    private static final long KEEP_ALIVE_TIME = 60;
    private static final int MAX_POOL_SIZE;
    private static final String TAG = "PerformanceUtils";
    private static volatile ExecutorService backgroundExecutor;
    private static volatile Handler mainHandler;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        CORE_POOL_SIZE = iAvailableProcessors;
        MAX_POOL_SIZE = iAvailableProcessors * 2;
    }

    public static void cleanup() {
        if (backgroundExecutor != null && !backgroundExecutor.isShutdown()) {
            backgroundExecutor.shutdown();
            backgroundExecutor = null;
        }
        if (mainHandler != null) {
            mainHandler.removeCallbacksAndMessages(null);
            mainHandler = null;
        }
    }

    private static String formatBytes(long j2) {
        if (j2 < 1024) {
            return j2 + " B";
        }
        double d3 = j2;
        int iLog = (int) (Math.log(d3) / Math.log(1024.0d));
        return String.format("%.1f %sB", Double.valueOf(d3 / Math.pow(1024.0d, iLog)), "KMGTPE".charAt(iLog - 1) + "");
    }

    public static ExecutorService getBackgroundExecutor() {
        if (backgroundExecutor == null) {
            synchronized (PerformanceUtils.class) {
                try {
                    if (backgroundExecutor == null) {
                        backgroundExecutor = Executors.newFixedThreadPool(CORE_POOL_SIZE);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return backgroundExecutor;
    }

    public static long getCurrentMemoryUsage() {
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        return memoryInfo.getTotalPss() * 1024;
    }

    public static Handler getMainHandler() {
        if (mainHandler == null) {
            synchronized (PerformanceUtils.class) {
                try {
                    if (mainHandler == null) {
                        mainHandler = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mainHandler;
    }

    public static boolean isLowMemory(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.lowMemory;
    }

    public static void logMemoryUsage(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        long j2 = memoryInfo.totalMem;
        long j5 = memoryInfo.availMem;
        LogUtil.info(TAG, "Memory Usage - Total: " + formatBytes(j2) + ", Available: " + formatBytes(j5) + ", Used: " + formatBytes(j2 - j5));
    }

    public static void runOnBackground(Runnable runnable) {
        getBackgroundExecutor().execute(runnable);
    }

    public static void runOnMainThread(Runnable runnable) {
        getMainHandler().post(runnable);
    }

    public static void runOnMainThreadDelayed(Runnable runnable, long j2) {
        getMainHandler().postDelayed(runnable, j2);
    }
}
