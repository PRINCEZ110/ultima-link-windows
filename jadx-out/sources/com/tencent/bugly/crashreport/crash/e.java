package com.tencent.bugly.crashreport.crash;

import android.content.Context;
import android.os.Process;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.proguard.w;
import com.tencent.bugly.proguard.x;
import com.yscoco.lib.util.LicenseUtil;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Thread.UncaughtExceptionHandler {
    private static Thread.UncaughtExceptionHandler f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f6565h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Object f6566i = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static int f6567j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f6568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f6569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.tencent.bugly.crashreport.common.strategy.a f6570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.tencent.bugly.crashreport.common.info.a f6571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f6572e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f6573g = false;

    public e(Context context, b bVar, com.tencent.bugly.crashreport.common.strategy.a aVar, com.tencent.bugly.crashreport.common.info.a aVar2) {
        this.f6568a = context;
        this.f6569b = bVar;
        this.f6570c = aVar;
        this.f6571d = aVar2;
    }

    private static boolean c() {
        boolean z4;
        synchronized (f6566i) {
            z4 = f6565h;
            f6565h = true;
        }
        return z4;
    }

    public final synchronized void a() {
        if (f6567j >= 10) {
            w.a("java crash handler over %d, no need set.", 10);
            return;
        }
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler == null) {
            return;
        }
        if (e.class.getName().equals(defaultUncaughtExceptionHandler.getClass().getName())) {
            return;
        }
        if ("com.android.internal.os.RuntimeInit$UncaughtHandler".equals(defaultUncaughtExceptionHandler.getClass().getName())) {
            w.a("backup system java handler: %s", defaultUncaughtExceptionHandler.toString());
            f = defaultUncaughtExceptionHandler;
            this.f6572e = defaultUncaughtExceptionHandler;
        } else {
            w.a("backup java handler: %s", defaultUncaughtExceptionHandler.toString());
            this.f6572e = defaultUncaughtExceptionHandler;
        }
        a(defaultUncaughtExceptionHandler);
        Thread.setDefaultUncaughtExceptionHandler(this);
        this.f6573g = true;
        f6567j++;
        w.a("registered java monitor: %s", toString());
    }

    public final synchronized void b() {
        this.f6573g = false;
        w.a("close java monitor!", new Object[0]);
        if (Thread.getDefaultUncaughtExceptionHandler().getClass().getName().contains("bugly")) {
            w.a("Java monitor to unregister: %s", toString());
            Thread.setDefaultUncaughtExceptionHandler(this.f6572e);
            f6567j--;
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        a(thread, th, true, null, null);
    }

    private CrashDetailBean b(Thread thread, Throwable th, boolean z4, String str, byte[] bArr) {
        String string;
        String strA;
        boolean zN = c.a().n();
        String str2 = (zN && z4) ? " This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful![Bugly]" : "";
        boolean z6 = false;
        if (zN && z4) {
            w.e("This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful!", new Object[0]);
        }
        CrashDetailBean crashDetailBean = new CrashDetailBean();
        w.e(ExifInterface.GPS_MEASUREMENT_3D, new Object[0]);
        crashDetailBean.B = com.tencent.bugly.crashreport.common.info.b.h();
        crashDetailBean.C = com.tencent.bugly.crashreport.common.info.b.f();
        crashDetailBean.D = com.tencent.bugly.crashreport.common.info.b.j();
        crashDetailBean.E = this.f6571d.o();
        crashDetailBean.F = this.f6571d.n();
        crashDetailBean.G = this.f6571d.p();
        crashDetailBean.f6482w = com.tencent.bugly.proguard.a.a(this.f6568a, c.f6526d, (String) null);
        byte[] bArrA = x.a(z4);
        crashDetailBean.f6483x = bArrA;
        w.a("user log size:%d", Integer.valueOf(bArrA == null ? 0 : bArrA.length));
        crashDetailBean.f6463b = z4 ? 0 : 2;
        crashDetailBean.f6466e = this.f6571d.g();
        com.tencent.bugly.crashreport.common.info.a aVar = this.f6571d;
        crashDetailBean.f = aVar.f6409i;
        crashDetailBean.f6467g = aVar.v();
        crashDetailBean.m = this.f6571d.f();
        if (th == null) {
            return null;
        }
        Throwable cause = th;
        while (cause.getCause() != null) {
            cause = cause.getCause();
        }
        String name = th.getClass().getName();
        String strB = b(th, LicenseUtil.VALIDATE_LINE);
        if (strB == null) {
            strB = "";
        }
        w.e("stack frame :%d, has cause %b", Integer.valueOf(th.getStackTrace().length), Boolean.valueOf(th.getCause() != null));
        if (th.getStackTrace().length <= 0) {
            string = "";
        } else {
            string = th.getStackTrace()[0].toString();
        }
        if (cause != th) {
            crashDetailBean.f6473n = cause.getClass().getName();
            String strB2 = b(cause, LicenseUtil.VALIDATE_LINE);
            crashDetailBean.f6474o = strB2;
            if (strB2 == null) {
                crashDetailBean.f6474o = "";
            }
            crashDetailBean.f6475p = cause.getStackTrace()[0].toString();
            StringBuilder sb = new StringBuilder();
            sb.append(name);
            sb.append(":");
            sb.append(strB);
            sb.append("\n");
            sb.append(string);
            sb.append("\n......\nCaused by:\n");
            sb.append(crashDetailBean.f6473n);
            sb.append(":");
            sb.append(crashDetailBean.f6474o);
            sb.append("\n");
            strA = a(cause, c.f6527e);
            sb.append(strA);
            crashDetailBean.f6476q = sb.toString();
        } else {
            crashDetailBean.f6473n = name;
            String strConcat = strB.concat(str2);
            crashDetailBean.f6474o = strConcat;
            if (strConcat == null) {
                crashDetailBean.f6474o = "";
            }
            crashDetailBean.f6475p = string;
            strA = a(th, c.f6527e);
            crashDetailBean.f6476q = strA;
        }
        crashDetailBean.f6477r = System.currentTimeMillis();
        crashDetailBean.f6480u = com.tencent.bugly.proguard.a.c(crashDetailBean.f6476q.getBytes());
        try {
            crashDetailBean.f6484y = com.tencent.bugly.proguard.a.a(c.f6527e, false);
            crashDetailBean.f6485z = this.f6571d.f6405d;
            String str3 = thread.getName() + "(" + thread.getId() + ")";
            crashDetailBean.A = str3;
            crashDetailBean.f6484y.put(str3, strA);
            crashDetailBean.H = this.f6571d.x();
            crashDetailBean.f6468h = this.f6571d.u();
            crashDetailBean.f6469i = this.f6571d.G();
            com.tencent.bugly.crashreport.common.info.a aVar2 = this.f6571d;
            crashDetailBean.L = aVar2.f6402a;
            crashDetailBean.M = aVar2.f6413n;
            crashDetailBean.O = aVar2.D();
            crashDetailBean.P = this.f6571d.E();
            crashDetailBean.Q = this.f6571d.y();
            crashDetailBean.R = this.f6571d.C();
        } catch (Throwable th2) {
            w.e("handle crash error %s", th2.toString());
        }
        if (z4) {
            this.f6569b.b(crashDetailBean);
        } else {
            boolean z7 = str != null && str.length() > 0;
            if (bArr != null && bArr.length > 0) {
                z6 = true;
            }
            if (z7) {
                HashMap map = new HashMap(1);
                crashDetailBean.N = map;
                map.put("UserData", str);
            }
            if (z6) {
                crashDetailBean.S = bArr;
            }
        }
        return crashDetailBean;
    }

    private synchronized void a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f6572e = uncaughtExceptionHandler;
    }

    /* JADX WARN: Code duplicated, block: B:149:0x02ac A[Catch: all -> 0x02b0, TRY_LEAVE, TryCatch #0 {all -> 0x02b0, blocks: (B:147:0x02a6, B:149:0x02ac), top: B:182:0x02a6 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:156:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:158:0x02be  */
    /* JADX WARN: Code duplicated, block: B:164:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:166:0x02e8  */
    public final void a(Thread thread, Throwable th, boolean z4, String str, byte[] bArr) {
        String str2;
        String str3;
        int i3;
        boolean z6;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        String str4 = "crashreport last handle end!";
        if (z4) {
            w.e("Java Crash Happen cause by %s(%d)", thread.getName(), Long.valueOf(thread.getId()));
            if (c()) {
                w.a("this class has handled this exception", new Object[0]);
                if (f != null) {
                    w.a("call system handler", new Object[0]);
                    f.uncaughtException(thread, th);
                } else {
                    w.e("current process die", new Object[0]);
                    Process.killProcess(Process.myPid());
                    System.exit(1);
                }
            }
        } else {
            w.e("Java Catch Happen", new Object[0]);
        }
        try {
            try {
                if (!this.f6573g) {
                    w.c("Java crash handler is disable. Just return.", new Object[0]);
                    if (!z4) {
                        w.e("not to shut down return", new Object[0]);
                        return;
                    }
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f6572e;
                    if (uncaughtExceptionHandler2 != null && b(uncaughtExceptionHandler2)) {
                        w.e("sys default last handle start!", new Object[0]);
                        this.f6572e.uncaughtException(thread, th);
                        w.e("sys default last handle end!", new Object[0]);
                        return;
                    } else if (f != null) {
                        w.e("system handle start!", new Object[0]);
                        f.uncaughtException(thread, th);
                        w.e("system handle end!", new Object[0]);
                        return;
                    } else {
                        w.e("crashreport last handle start!", new Object[0]);
                        w.e("current process die", new Object[0]);
                        Process.killProcess(Process.myPid());
                        System.exit(1);
                        w.e("crashreport last handle end!", new Object[0]);
                        return;
                    }
                }
                if (!this.f6570c.b()) {
                    w.e("waiting for remote sync", new Object[0]);
                    int i6 = 0;
                    while (!this.f6570c.b()) {
                        try {
                            Thread.sleep(500L);
                        } catch (InterruptedException e7) {
                            e7.printStackTrace();
                        }
                        i6 += 500;
                        if (i6 >= 3000) {
                            break;
                        }
                    }
                }
                if (!this.f6570c.b()) {
                    w.d("no remote but still store!", new Object[0]);
                }
                if (this.f6570c.c().f6434d || !this.f6570c.b()) {
                    str2 = "not to shut down return";
                    str3 = "current process die";
                    str4 = "crashreport last handle end!";
                    i3 = 0;
                    try {
                        CrashDetailBean crashDetailBeanB = b(thread, th, z4, str, bArr);
                        if (crashDetailBeanB == null) {
                            w.e("pkg crash datas fail!", new Object[0]);
                            if (!z4) {
                                w.e(str2, new Object[0]);
                                return;
                            }
                            Thread.UncaughtExceptionHandler uncaughtExceptionHandler3 = this.f6572e;
                            if (uncaughtExceptionHandler3 != null && b(uncaughtExceptionHandler3)) {
                                w.e("sys default last handle start!", new Object[0]);
                                this.f6572e.uncaughtException(thread, th);
                                w.e("sys default last handle end!", new Object[0]);
                                return;
                            } else if (f != null) {
                                w.e("system handle start!", new Object[0]);
                                f.uncaughtException(thread, th);
                                w.e("system handle end!", new Object[0]);
                                return;
                            } else {
                                w.e("crashreport last handle start!", new Object[0]);
                                w.e(str3, new Object[0]);
                                Process.killProcess(Process.myPid());
                                System.exit(1);
                                w.e(str4, new Object[0]);
                                return;
                            }
                        }
                        try {
                            try {
                                try {
                                    b.a(z4 ? "JAVA_CRASH" : "JAVA_CATCH", com.tencent.bugly.proguard.a.b(), this.f6571d.f6405d, thread, com.tencent.bugly.proguard.a.a(th), crashDetailBeanB);
                                    if (this.f6569b.a(crashDetailBeanB)) {
                                        z6 = z4;
                                    } else {
                                        z6 = z4;
                                        try {
                                            this.f6569b.a(crashDetailBeanB, 3000L, z6);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            str4 = str4;
                                            str3 = str3;
                                            if (!w.a(th)) {
                                                th.printStackTrace();
                                            }
                                            if (!z6) {
                                                w.e(str2, new Object[i3]);
                                                return;
                                            }
                                            uncaughtExceptionHandler = this.f6572e;
                                            if (uncaughtExceptionHandler == null) {
                                            }
                                            if (f != null) {
                                                w.e("system handle start!", new Object[i3]);
                                                f.uncaughtException(thread, th);
                                                w.e("system handle end!", new Object[i3]);
                                                return;
                                            } else {
                                                w.e("crashreport last handle start!", new Object[i3]);
                                                w.e(str3, new Object[i3]);
                                                Process.killProcess(Process.myPid());
                                                System.exit(1);
                                                w.e(str4, new Object[i3]);
                                                return;
                                            }
                                        }
                                    }
                                    if (!z6) {
                                        w.e(str2, new Object[0]);
                                        return;
                                    }
                                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler4 = this.f6572e;
                                    if (uncaughtExceptionHandler4 != null && b(uncaughtExceptionHandler4)) {
                                        w.e("sys default last handle start!", new Object[0]);
                                        this.f6572e.uncaughtException(thread, th);
                                        w.e("sys default last handle end!", new Object[0]);
                                        return;
                                    } else if (f != null) {
                                        w.e("system handle start!", new Object[0]);
                                        f.uncaughtException(thread, th);
                                        w.e("system handle end!", new Object[0]);
                                        return;
                                    } else {
                                        w.e("crashreport last handle start!", new Object[0]);
                                        w.e(str3, new Object[0]);
                                        Process.killProcess(Process.myPid());
                                        System.exit(1);
                                        w.e(str4, new Object[0]);
                                        return;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    z6 = z4;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                z6 = z4;
                                str4 = str4;
                                str3 = str3;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            z6 = z4;
                            str4 = str4;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        z6 = z4;
                    }
                } else {
                    try {
                        w.e("crash report was closed by remote , will not upload to Bugly , print local for helpful!", new Object[0]);
                        try {
                            try {
                                str2 = "not to shut down return";
                                i3 = 0;
                                try {
                                    b.a(z4 ? "JAVA_CRASH" : "JAVA_CATCH", com.tencent.bugly.proguard.a.b(), this.f6571d.f6405d, thread, com.tencent.bugly.proguard.a.a(th), null);
                                    if (!z4) {
                                        w.e(str2, new Object[0]);
                                        return;
                                    }
                                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler5 = this.f6572e;
                                    if (uncaughtExceptionHandler5 != null && b(uncaughtExceptionHandler5)) {
                                        w.e("sys default last handle start!", new Object[0]);
                                        this.f6572e.uncaughtException(thread, th);
                                        w.e("sys default last handle end!", new Object[0]);
                                        return;
                                    } else if (f != null) {
                                        w.e("system handle start!", new Object[0]);
                                        f.uncaughtException(thread, th);
                                        w.e("system handle end!", new Object[0]);
                                        return;
                                    } else {
                                        w.e("crashreport last handle start!", new Object[0]);
                                        w.e("current process die", new Object[0]);
                                        Process.killProcess(Process.myPid());
                                        System.exit(1);
                                        w.e("crashreport last handle end!", new Object[0]);
                                        return;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    str4 = "crashreport last handle end!";
                                    str3 = "current process die";
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                str3 = "current process die";
                                str2 = "not to shut down return";
                                i3 = 0;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            str3 = "current process die";
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        str3 = "current process die";
                    }
                }
                z6 = z4;
                if (!w.a(th)) {
                    th.printStackTrace();
                }
                if (!z6) {
                    w.e(str2, new Object[i3]);
                    return;
                }
                uncaughtExceptionHandler = this.f6572e;
                if (uncaughtExceptionHandler == null && b(uncaughtExceptionHandler)) {
                    w.e("sys default last handle start!", new Object[i3]);
                    this.f6572e.uncaughtException(thread, th);
                    w.e("sys default last handle end!", new Object[i3]);
                    return;
                } else if (f != null) {
                    w.e("system handle start!", new Object[i3]);
                    f.uncaughtException(thread, th);
                    w.e("system handle end!", new Object[i3]);
                    return;
                } else {
                    w.e("crashreport last handle start!", new Object[i3]);
                    w.e(str3, new Object[i3]);
                    Process.killProcess(Process.myPid());
                    System.exit(1);
                    w.e(str4, new Object[i3]);
                    return;
                }
            } catch (Throwable th11) {
                th = th11;
                str2 = "not to shut down return";
                str3 = "current process die";
            }
            if (!w.a(th)) {
                th.printStackTrace();
            }
            if (!z6) {
                w.e(str2, new Object[i3]);
                return;
            }
            uncaughtExceptionHandler = this.f6572e;
            if (uncaughtExceptionHandler == null) {
            }
            if (f != null) {
                w.e("system handle start!", new Object[i3]);
                f.uncaughtException(thread, th);
                w.e("system handle end!", new Object[i3]);
                return;
            } else {
                w.e("crashreport last handle start!", new Object[i3]);
                w.e(str3, new Object[i3]);
                Process.killProcess(Process.myPid());
                System.exit(1);
                w.e(str4, new Object[i3]);
                return;
            }
        } catch (Throwable th12) {
            if (!z6) {
                w.e(str2, new Object[i3]);
                return;
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler6 = this.f6572e;
            if (uncaughtExceptionHandler6 != null && b(uncaughtExceptionHandler6)) {
                w.e("sys default last handle start!", new Object[i3]);
                this.f6572e.uncaughtException(thread, th);
                w.e("sys default last handle end!", new Object[i3]);
            } else if (f != null) {
                w.e("system handle start!", new Object[i3]);
                f.uncaughtException(thread, th);
                w.e("system handle end!", new Object[i3]);
            } else {
                w.e("crashreport last handle start!", new Object[i3]);
                w.e(str3, new Object[i3]);
                Process.killProcess(Process.myPid());
                System.exit(1);
                w.e(str4, new Object[i3]);
            }
            throw th12;
        }
        i3 = 0;
        z6 = z4;
    }

    private static boolean b(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        if (uncaughtExceptionHandler == null) {
            return true;
        }
        String name = uncaughtExceptionHandler.getClass().getName();
        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            String className = stackTraceElement.getClassName();
            String methodName = stackTraceElement.getMethodName();
            if (name.equals(className) && "uncaughtException".equals(methodName)) {
                return false;
            }
        }
        return true;
    }

    private static String b(Throwable th, int i3) {
        if (th.getMessage() == null) {
            return "";
        }
        if (th.getMessage().length() <= 1000) {
            return th.getMessage();
        }
        return th.getMessage().substring(0, LicenseUtil.VALIDATE_LINE) + "\n[Message over limit size:1000, has been cutted!]";
    }

    public final synchronized void a(StrategyBean strategyBean) {
        if (strategyBean != null) {
            boolean z4 = strategyBean.f6434d;
            if (z4 != this.f6573g) {
                w.a("java changed to %b", Boolean.valueOf(z4));
                if (strategyBean.f6434d) {
                    a();
                    return;
                }
                b();
            }
        }
    }

    private static String a(Throwable th, int i3) {
        if (th == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            if (th.getStackTrace() != null) {
                for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                    if (i3 > 0 && sb.length() >= i3) {
                        sb.append("\n[Stack over limit size :" + i3 + " , has been cutted !]");
                        return sb.toString();
                    }
                    sb.append(stackTraceElement.toString());
                    sb.append("\n");
                }
            }
        } catch (Throwable th2) {
            w.e("gen stack error %s", th2.toString());
        }
        return sb.toString();
    }
}
