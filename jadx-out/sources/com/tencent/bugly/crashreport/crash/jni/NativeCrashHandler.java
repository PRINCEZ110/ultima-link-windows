package com.tencent.bugly.crashreport.crash.jni;

import a3.n;
import android.annotation.SuppressLint;
import android.content.Context;
import com.jieli.bluetooth.impl.JL_BluetoothManager;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.crashreport.crash.c;
import com.tencent.bugly.proguard.v;
import com.tencent.bugly.proguard.w;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class NativeCrashHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static NativeCrashHandler f6595a = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static boolean f6596l = false;
    private static boolean m = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f6597o = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f6598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.tencent.bugly.crashreport.common.info.a f6599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v f6600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private NativeExceptionHandler f6601e;
    private String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f6602g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6603h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f6604i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f6605j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f6606k = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.tencent.bugly.crashreport.crash.b f6607n;

    /* JADX WARN: Code duplicated, block: B:13:0x0025 A[Catch: all -> 0x0030, TRY_LEAVE, TryCatch #0 {all -> 0x0030, blocks: (B:10:0x001a, B:13:0x0025), top: B:18:0x001a }] */
    @SuppressLint({"SdCardPath"})
    private NativeCrashHandler(Context context, com.tencent.bugly.crashreport.common.info.a aVar, com.tencent.bugly.crashreport.crash.b bVar, v vVar, boolean z4, String str) {
        Context applicationContext;
        this.f6598b = (context == null || (applicationContext = context.getApplicationContext()) == null) ? context : applicationContext;
        if (str != null) {
            try {
                if (str.trim().length() <= 0) {
                    str = context.getDir("bugly", 0).getAbsolutePath();
                }
            } catch (Throwable unused) {
                str = n.i("/data/data/", com.tencent.bugly.crashreport.common.info.a.a(context).f6404c, "/app_bugly");
            }
        } else {
            str = context.getDir("bugly", 0).getAbsolutePath();
        }
        this.f6607n = bVar;
        this.f = str;
        this.f6599c = aVar;
        this.f6600d = vVar;
        this.f6602g = z4;
    }

    public static synchronized NativeCrashHandler getInstance(Context context, com.tencent.bugly.crashreport.common.info.a aVar, com.tencent.bugly.crashreport.crash.b bVar, com.tencent.bugly.crashreport.common.strategy.a aVar2, v vVar, boolean z4, String str) {
        try {
            if (f6595a == null) {
                f6595a = new NativeCrashHandler(context, aVar, bVar, vVar, z4, str);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f6595a;
    }

    public boolean appendLogToNative(String str, String str2, String str3) {
        if (this.f6604i && f6596l && str != null && str2 != null && str3 != null) {
            try {
                return appendNativeLog(str, str2, str3);
            } catch (UnsatisfiedLinkError unused) {
                f6596l = false;
            } catch (Throwable th) {
                if (!w.a(th)) {
                    th.printStackTrace();
                }
                return false;
            }
        }
        return false;
    }

    public native boolean appendNativeLog(String str, String str2, String str3);

    public native boolean appendWholeNativeLog(String str);

    public synchronized String getDumpFilePath() {
        return this.f;
    }

    public NativeExceptionHandler getNativeExceptionHandler() {
        return this.f6601e;
    }

    public native String getNativeKeyValueList();

    public native String getNativeLog();

    public synchronized boolean isUserOpened() {
        return this.f6606k;
    }

    public synchronized void onStrategyChanged(StrategyBean strategyBean) {
        if (strategyBean != null) {
            try {
                boolean z4 = strategyBean.f6434d;
                if (z4 != this.f6605j) {
                    w.d("server native changed to %b", Boolean.valueOf(z4));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        boolean z6 = com.tencent.bugly.crashreport.common.strategy.a.a().c().f6434d && this.f6606k;
        if (z6 != this.f6605j) {
            w.a("native changed to %b", Boolean.valueOf(z6));
            b(z6);
        }
    }

    public boolean putKeyValueToNative(String str, String str2) {
        if (this.f6604i && f6596l && str != null && str2 != null) {
            try {
                return putNativeKeyValue(str, str2);
            } catch (UnsatisfiedLinkError unused) {
                f6596l = false;
            } catch (Throwable th) {
                if (!w.a(th)) {
                    th.printStackTrace();
                }
                return false;
            }
        }
        return false;
    }

    public native boolean putNativeKeyValue(String str, String str2);

    public native String regist(String str, boolean z4, int i3);

    public native String removeNativeKeyValue(String str);

    public synchronized void setDumpFilePath(String str) {
        this.f = str;
    }

    public boolean setNativeAppVersion(String str) {
        return a(10, str);
    }

    public native void setNativeInfo(int i3, String str);

    public boolean setNativeUserId(String str) {
        return a(11, str);
    }

    public void setUserOpened(boolean z4) {
        c(z4);
        boolean z6 = com.tencent.bugly.crashreport.common.strategy.a.a().c().f6434d && isUserOpened();
        if (z6 != this.f6605j) {
            w.a("native changed to %b", Boolean.valueOf(z6));
            b(z6);
        }
    }

    public synchronized void startNativeMonitor() {
        try {
            if (!this.f6604i && !this.f6603h) {
                String str = this.f6599c.f6411k;
                if (str != null && str.trim().length() > 0) {
                    String str2 = this.f6599c.f6411k;
                }
                String str3 = this.f6599c.f6411k;
                String str4 = (str3 == null || str3.trim().length() <= 0) ? "Bugly" : this.f6599c.f6411k;
                String str5 = this.f6599c.f6411k;
                boolean zA = a(str4, !(str5 == null || str5.trim().length() <= 0));
                this.f6604i = zA;
                if (zA || this.f6603h) {
                    a(this.f6602g);
                    this.f6600d.b(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (!com.tencent.bugly.proguard.a.a(NativeCrashHandler.this.f6598b, "native_record_lock", JL_BluetoothManager.f5191i)) {
                                w.a("Failed to lock file for handling native crash record.", new Object[0]);
                                return;
                            }
                            NativeCrashHandler nativeCrashHandler = NativeCrashHandler.this;
                            nativeCrashHandler.setNativeAppVersion(nativeCrashHandler.f6599c.f6409i);
                            NativeCrashHandler nativeCrashHandler2 = NativeCrashHandler.this;
                            nativeCrashHandler2.setNativeUserId(nativeCrashHandler2.f6599c.f());
                            CrashDetailBean crashDetailBeanA = b.a(NativeCrashHandler.this.f6598b, NativeCrashHandler.this.f, NativeCrashHandler.this.f6601e);
                            if (crashDetailBeanA != null) {
                                if (!NativeCrashHandler.this.f6607n.a(crashDetailBeanA)) {
                                    NativeCrashHandler.this.f6607n.a(crashDetailBeanA, 3000L, false);
                                }
                                b.b(NativeCrashHandler.this.f);
                                w.a("get crash from native record!", new Object[0]);
                            }
                            NativeCrashHandler.this.a();
                            com.tencent.bugly.proguard.a.b(NativeCrashHandler.this.f6598b, "native_record_lock");
                        }
                    });
                    return;
                }
                return;
            }
            a(this.f6602g);
        } catch (Throwable th) {
            throw th;
        }
    }

    public native void testCrash();

    public void testNativeCrash() {
        if (this.f6604i) {
            testCrash();
        } else {
            w.d("libBugly.so has not been load! so fail!", new Object[0]);
        }
    }

    public native String unregist();

    private synchronized void a(boolean z4) {
        if (this.f6605j) {
            w.d("native already registed!", new Object[0]);
            return;
        }
        this.f6601e = new a(this.f6598b, this.f6599c, this.f6607n, com.tencent.bugly.crashreport.common.strategy.a.a(), this.f);
        if (this.f6604i) {
            try {
                String strRegist = regist(this.f, z4, 1);
                if (strRegist != null) {
                    w.a("Native Crash Report enable!", new Object[0]);
                    w.c("Check extra jni for Bugly NDK v%s", strRegist);
                    String strReplace = "2.1.1".replace(".", "");
                    String strReplace2 = "2.3.0".replace(".", "");
                    String strReplace3 = strRegist.replace(".", "");
                    if (strReplace3.length() == 2) {
                        strReplace3 = strReplace3.concat("0");
                    } else if (strReplace3.length() == 1) {
                        strReplace3 = strReplace3.concat("00");
                    }
                    try {
                        if (Integer.parseInt(strReplace3) >= Integer.parseInt(strReplace)) {
                            f6596l = true;
                        }
                        if (Integer.parseInt(strReplace3) >= Integer.parseInt(strReplace2)) {
                            m = true;
                        }
                    } catch (Throwable unused) {
                    }
                    if (m) {
                        w.a("Info setting jni can be accessed.", new Object[0]);
                    } else {
                        w.d("Info setting jni can not be accessed.", new Object[0]);
                    }
                    if (f6596l) {
                        w.a("Extra jni can be accessed.", new Object[0]);
                    } else {
                        w.d("Extra jni can not be accessed.", new Object[0]);
                    }
                    this.f6599c.f6412l = strRegist;
                    this.f6605j = true;
                    return;
                }
            } catch (Throwable unused2) {
                w.c("load bugly so fail", new Object[0]);
            }
        } else if (this.f6603h) {
            try {
                Class cls = Integer.TYPE;
                String str = (String) com.tencent.bugly.proguard.a.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "registNativeExceptionHandler2", null, new Class[]{String.class, String.class, cls, cls}, new Object[]{this.f, com.tencent.bugly.crashreport.common.info.a.a().q(), Integer.valueOf(com.tencent.bugly.crashreport.common.info.a.a().H()), 1});
                if (str == null) {
                    str = (String) com.tencent.bugly.proguard.a.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "registNativeExceptionHandler", null, new Class[]{String.class, String.class, cls}, new Object[]{this.f, com.tencent.bugly.crashreport.common.info.a.a().q(), Integer.valueOf(com.tencent.bugly.crashreport.common.info.a.a().H())});
                }
                if (str != null) {
                    this.f6605j = true;
                    com.tencent.bugly.crashreport.common.info.a.a().f6412l = str;
                    com.tencent.bugly.proguard.a.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "enableHandler", null, new Class[]{Boolean.TYPE}, new Object[]{Boolean.TRUE});
                    com.tencent.bugly.proguard.a.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "setLogMode", null, new Class[]{cls}, new Object[]{Integer.valueOf(com.tencent.bugly.b.f6351b ? 3 : 5)});
                    return;
                }
            } catch (Throwable unused3) {
            }
        }
        this.f6604i = false;
        this.f6603h = false;
    }

    private synchronized void b() {
        if (!this.f6605j) {
            w.d("native already unregisted!", new Object[0]);
            return;
        }
        try {
            if (unregist() != null) {
                w.a("Native Crash Report close!", new Object[0]);
                this.f6605j = false;
                return;
            }
            w.c("unregist bugly so success", new Object[0]);
            try {
                com.tencent.bugly.proguard.a.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "enableHandler", null, new Class[]{Boolean.TYPE}, new Object[]{Boolean.FALSE});
                this.f6605j = false;
                w.c("unregist rqd so success", new Object[0]);
            } catch (Throwable unused) {
                w.c("unregist rqd so fail", new Object[0]);
                this.f6604i = false;
                this.f6603h = false;
            }
        } catch (Throwable unused2) {
            w.c("unregist bugly so fail", new Object[0]);
        }
    }

    private synchronized void c(boolean z4) {
        if (this.f6606k != z4) {
            w.a("user change native %b", Boolean.valueOf(z4));
            this.f6606k = z4;
        }
    }

    public static synchronized NativeCrashHandler getInstance() {
        return f6595a;
    }

    private synchronized void b(boolean z4) {
        try {
            if (z4) {
                startNativeMonitor();
            } else {
                b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static boolean a(String str, boolean z4) {
        boolean z6;
        try {
            w.a("[native] trying to load so: %s", str);
            if (z4) {
                System.load(str);
            } else {
                System.loadLibrary(str);
            }
            try {
                w.a("[native] load so success: %s", str);
                return true;
            } catch (Throwable th) {
                z6 = true;
                th = th;
                w.d(th.getMessage(), new Object[0]);
                w.d("[native] Failed to load so, please check.", str);
                return z6;
            }
        } catch (Throwable th2) {
            th = th2;
            z6 = false;
        }
    }

    public final void a() {
        File[] fileArrListFiles;
        long jC = com.tencent.bugly.proguard.a.c() - c.f;
        File file = new File(this.f);
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
            return;
        }
        int i3 = 0;
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            if (name.startsWith("tomb_")) {
                try {
                    int iIndexOf = name.indexOf(".txt");
                    if (iIndexOf <= 0 || Long.parseLong(name.substring(5, iIndexOf)) < jC) {
                        if (file2.delete()) {
                            i3++;
                        }
                    }
                } catch (Throwable unused) {
                    w.e("tomb format error delete %s", name);
                }
            }
        }
        w.c("clean tombs %d", Integer.valueOf(i3));
    }

    private boolean a(int i3, String str) {
        if (this.f6604i && m) {
            try {
                setNativeInfo(i3, str);
                return true;
            } catch (UnsatisfiedLinkError unused) {
                m = false;
            } catch (Throwable th) {
                if (!w.a(th)) {
                    th.printStackTrace();
                }
                return false;
            }
        }
        return false;
    }
}
