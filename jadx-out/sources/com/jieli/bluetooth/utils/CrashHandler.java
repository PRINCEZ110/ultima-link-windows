package com.jieli.bluetooth.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CrashHandler implements Thread.UncaughtExceptionHandler {
    public static final String TAG = "CrashHandler";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile CrashHandler f6013d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Thread.UncaughtExceptionHandler f6014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f6015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<String, String> f6016c = new HashMap();

    public static CrashHandler getInstance() {
        if (f6013d == null) {
            synchronized (CrashHandler.class) {
                try {
                    if (f6013d == null) {
                        f6013d = new CrashHandler();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f6013d;
    }

    public final boolean a(Throwable th) {
        if (th == null) {
            return false;
        }
        a(this.f6015b);
        b(th);
        return true;
    }

    public final String b(Throwable th) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : this.f6016c.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            sb.append(key);
            sb.append("=");
            sb.append(value);
            sb.append("\n");
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        for (Throwable cause = th.getCause(); cause != null; cause = cause.getCause()) {
            cause.printStackTrace(printWriter);
        }
        printWriter.close();
        sb.append(stringWriter.toString());
        JL_Log.e(TAG, "saveCrashInfo2File", sb.toString());
        return null;
    }

    public void init(Context context) {
        this.f6015b = context;
        if (this.f6014a == null) {
            this.f6014a = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        if (!a(th) && (uncaughtExceptionHandler = this.f6014a) != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
            return;
        }
        this.f6015b = null;
        Process.killProcess(Process.myPid());
        System.exit(0);
    }

    public final void a(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return;
            }
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 1);
            if (packageInfo != null) {
                String str = packageInfo.versionName;
                if (str == null) {
                    str = "null";
                }
                String str2 = packageInfo.versionCode + "";
                this.f6016c.put("versionName", str);
                this.f6016c.put("versionCode", str2);
            }
        } catch (PackageManager.NameNotFoundException e7) {
            JL_Log.e(TAG, "collectDeviceInfo", "an error occured when collect package info : " + a((Exception) e7));
        }
        for (Field field : Build.class.getDeclaredFields()) {
            try {
                field.setAccessible(true);
                if (field.get(null) != null) {
                    this.f6016c.put(field.getName(), field.get(null).toString());
                    JL_Log.d(TAG, field.getName(), "" + field.get(null));
                }
            } catch (Exception e8) {
                JL_Log.e(TAG, "collectDeviceInfo", "an error occured when collect crash info : " + a(e8));
            }
        }
    }

    public final String a(Exception exc) {
        if (exc == null) {
            return null;
        }
        return exc.toString();
    }
}
