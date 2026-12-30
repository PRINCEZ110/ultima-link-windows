package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f6846a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SimpleDateFormat f6847b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f6848c = 5120;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static StringBuilder f6849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static StringBuilder f6850e;
    private static a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f6851g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f6852h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Context f6853i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static String f6854j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static boolean f6855k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static int f6856l;
    private static Object m = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static Object f6857n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static Method f6858o;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f6860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private File f6861b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f6862c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f6863d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f6864e = 30720;

        public a(String str) {
            if (str == null || str.equals("")) {
                return;
            }
            this.f6862c = str;
            this.f6860a = a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized boolean a() {
            try {
                File file = new File(this.f6862c);
                this.f6861b = file;
                if (file.exists() && !this.f6861b.delete()) {
                    this.f6860a = false;
                    return false;
                }
                if (!this.f6861b.createNewFile()) {
                    this.f6860a = false;
                    return false;
                }
                return true;
            } catch (Throwable unused) {
                this.f6860a = false;
            }
        }

        public final synchronized boolean a(String str) {
            if (!this.f6860a) {
                return false;
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(this.f6861b, true);
                byte[] bytes = str.getBytes("UTF-8");
                fileOutputStream.write(bytes);
                fileOutputStream.flush();
                fileOutputStream.close();
                this.f6863d += (long) bytes.length;
                return true;
            } catch (Throwable unused) {
                this.f6860a = false;
                return false;
            }
        }
    }

    static {
        try {
            f6847b = new SimpleDateFormat("MM-dd HH:mm:ss");
            f6858o = NativeCrashHandler.class.getDeclaredMethod("appendLogToNative", String.class, String.class, String.class);
        } catch (Throwable unused) {
        }
    }

    private static boolean b(String str, String str2, String str3) {
        if (f6858o == null) {
            return false;
        }
        if (f6857n == null) {
            Object objA = com.tencent.bugly.proguard.a.a("com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler", "getInstance", null, null, null);
            f6857n = objA;
            if (objA == null) {
                return false;
            }
        }
        try {
            return ((Boolean) f6858o.invoke(f6857n, str, str2, str3)).booleanValue();
        } catch (Throwable th) {
            Log.w(w.f6843a, th.getMessage());
            return false;
        }
    }

    public static synchronized void a(Context context) {
        if (f6855k || context == null || !f6846a) {
            return;
        }
        try {
            f6850e = new StringBuilder(0);
            f6849d = new StringBuilder(0);
            f6853i = context;
            f6851g = com.tencent.bugly.crashreport.common.info.a.a(context).f6405d;
            f6852h = "";
            f6854j = f6853i.getFilesDir().getPath() + "/buglylog_" + f6851g + "_" + f6852h + ".txt";
            f6856l = Process.myPid();
        } catch (Throwable unused) {
        }
        f6855k = true;
    }

    public static void a(int i3) {
        synchronized (m) {
            try {
                f6848c = i3;
                if (i3 < 0) {
                    f6848c = 0;
                } else if (i3 > 10240) {
                    f6848c = 10240;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void a(String str, String str2, Throwable th) {
        if (th == null) {
            return;
        }
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(message);
        sb.append('\n');
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        sb.append(stringWriter.toString());
        a(str, str2, sb.toString());
    }

    public static synchronized void a(String str, String str2, String str3) {
        try {
            if (f6855k && f6846a) {
                b(str, str2, str3);
                int iMyTid = Process.myTid();
                f6849d.setLength(0);
                if (str3.length() > 30720) {
                    str3 = str3.substring(str3.length() - 30720, str3.length() - 1);
                }
                Date date = new Date();
                SimpleDateFormat simpleDateFormat = f6847b;
                String string = simpleDateFormat != null ? simpleDateFormat.format(date) : date.toString();
                StringBuilder sb = f6849d;
                sb.append(string);
                sb.append(" ");
                sb.append(f6856l);
                sb.append(" ");
                sb.append(iMyTid);
                sb.append(" ");
                sb.append(str);
                sb.append(" ");
                sb.append(str2);
                sb.append(": ");
                sb.append(str3);
                sb.append("\u0001\r\n");
                final String string2 = f6849d.toString();
                synchronized (m) {
                    f6850e.append(string2);
                }
                if (f6850e.length() <= f6848c) {
                    return;
                }
                v.a().a(new Runnable() { // from class: com.tencent.bugly.proguard.x.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        synchronized (x.m) {
                            try {
                                try {
                                    if (x.f6850e.length() <= x.f6848c) {
                                        return;
                                    }
                                    if (x.f == null) {
                                        a unused = x.f = new a(x.f6854j);
                                    } else if (x.f.f6861b.length() + ((long) x.f6850e.length()) > x.f.f6864e) {
                                        x.f.a();
                                    }
                                    if (x.f.f6860a) {
                                        x.f.a(x.f6850e.toString());
                                        x.f6850e.setLength(0);
                                    } else {
                                        x.f6850e.setLength(0);
                                        x.f6850e.append(string2);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            } catch (Throwable unused2) {
                            }
                        }
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001c  */
    public static byte[] a(boolean z4) {
        File file;
        if (!f6846a) {
            return null;
        }
        synchronized (m) {
            if (z4) {
                try {
                    a aVar = f;
                    if (aVar == null || !aVar.f6860a) {
                        file = null;
                    } else {
                        file = f.f6861b;
                    }
                } catch (Throwable unused) {
                    return null;
                }
            } else {
                file = null;
            }
            try {
                if (f6850e.length() == 0 && file == null) {
                    return null;
                }
                return com.tencent.bugly.proguard.a.a(file, f6850e.toString());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
