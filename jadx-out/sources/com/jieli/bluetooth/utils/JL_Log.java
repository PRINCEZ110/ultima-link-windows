package com.jieli.bluetooth.utils;

import a3.n;
import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.analytics.pro.bc;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public class JL_Log {
    public static final int LEVEL_DEBUG = 3;
    public static final int LEVEL_ERROR = 6;
    public static final int LEVEL_INFO = 4;
    public static final int LEVEL_VERBOSE = 2;
    public static final int LEVEL_WARN = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f6017a = "logcat";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f6018b = "home";
    public static String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    public static SaveLogFileThread f6022g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static ILogOutput f6023h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SuppressLint({"ConstantLocale"})
    public static final SimpleDateFormat f6019c = new SimpleDateFormat("yyyyMMddHHmmss.SSS", Locale.ENGLISH);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f6020d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f6021e = false;
    public static int LOG_FILE_SIZE_LIMIT = 62914560;
    public static int LOG_FILE_LEVEL = 3;

    public interface ILogOutput {
        void output(String str);
    }

    public static class SaveLogFileThread extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LinkedBlockingQueue<byte[]> f6024a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Context f6025b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f6026c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile boolean f6027d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f6028e;
        public FileOutputStream f;

        public SaveLogFileThread(Context context) {
            super("SaveLogFileThread");
            this.f6024a = new LinkedBlockingQueue<>();
            this.f6025b = context;
        }

        public void addLog(byte[] bArr) {
            if (!this.f6027d || bArr == null || bArr.length == 0) {
                return;
            }
            try {
                this.f6024a.put(bArr);
                if (this.f6026c) {
                    c();
                }
            } catch (InterruptedException e7) {
                e7.printStackTrace();
            }
        }

        public final void b() {
            if (this.f6026c) {
                return;
            }
            synchronized (this.f6024a) {
                try {
                    this.f6026c = true;
                    this.f6024a.wait();
                } catch (InterruptedException e7) {
                    e7.printStackTrace();
                }
                this.f6026c = false;
            }
        }

        public final void c() {
            if (this.f6026c) {
                synchronized (this.f6024a) {
                    try {
                        this.f6024a.notifyAll();
                    } catch (Exception e7) {
                        e7.printStackTrace();
                        this.f6026c = false;
                        JL_Log.w("SaveLogFileThread", "unlock", "occurred exception : " + e7.getMessage());
                    }
                }
            }
        }

        public synchronized void closeSaveFile() {
            this.f6027d = false;
            c();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.f6028e = 0L;
            this.f6027d = a(this.f6025b);
            synchronized (this.f6024a) {
                while (this.f6027d) {
                    try {
                        if (this.f6024a.isEmpty()) {
                            b();
                        } else if (a(this.f6024a.poll()) && this.f6028e >= JL_Log.LOG_FILE_SIZE_LIMIT) {
                            a();
                            this.f6027d = a(this.f6025b);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f6027d = false;
            this.f6026c = false;
            this.f6028e = 0L;
            this.f6024a.clear();
            a();
        }

        public final boolean a(Context context) {
            if (context == null) {
                return false;
            }
            if (TextUtils.isEmpty(JL_Log.f)) {
                String unused = JL_Log.f = JL_Log.getSaveLogPath(context);
            }
            try {
                this.f = new FileOutputStream(JL_Log.f + "/log_app_" + JL_Log.d() + ".txt", true);
                this.f6028e = 0L;
                return true;
            } catch (FileNotFoundException e7) {
                e7.printStackTrace();
                return false;
            }
        }

        public final void a() {
            FileOutputStream fileOutputStream = this.f;
            if (fileOutputStream == null) {
                return;
            }
            try {
                fileOutputStream.close();
            } catch (IOException e7) {
                e7.printStackTrace();
            } finally {
                this.f = null;
            }
        }

        public final boolean a(byte[] bArr) {
            FileOutputStream fileOutputStream;
            if (bArr != null && (fileOutputStream = this.f) != null) {
                try {
                    fileOutputStream.write(bArr);
                    this.f6028e += (long) bArr.length;
                    return true;
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            return false;
        }
    }

    public static void addLogOutput(String str) {
        SaveLogFileThread saveLogFileThread;
        if (!f6021e || str == null || (saveLogFileThread = f6022g) == null) {
            return;
        }
        saveLogFileThread.addLog(str.getBytes());
    }

    public static void c() {
        SaveLogFileThread saveLogFileThread = f6022g;
        if (saveLogFileThread != null) {
            saveLogFileThread.closeSaveFile();
            f6022g = null;
        }
    }

    public static void configureLog(Context context, boolean z4, boolean z6) {
        f6020d = z4;
        f6021e = z6;
        if (!z6) {
            c();
        } else {
            CrashHandler.getInstance().init(context);
            a(context);
        }
    }

    public static void d(String str, String str2) {
        a(3, str, str2);
    }

    public static void e(String str, String str2) {
        a(6, str, str2);
    }

    public static boolean getSaveLogFile() {
        return f6021e;
    }

    public static String getSaveLogPath(Context context) {
        return a(context, f6017a);
    }

    public static void i(String str, String str2) {
        a(4, str, str2);
    }

    public static boolean isLog() {
        return f6020d;
    }

    public static void setLogOutput(ILogOutput iLogOutput) {
        f6023h = iLogOutput;
    }

    public static void setTagPrefix(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        f6018b = str;
    }

    public static void v(String str, String str2) {
        a(2, str, str2);
    }

    public static void w(String str, String str2) {
        a(5, str, str2);
    }

    public static String b(String str) {
        return f6018b + ":" + str;
    }

    public static void d(String str, String str2, String str3) {
        d(str, a(str2, str3));
    }

    public static void e(String str, String str2, String str3) {
        e(str, a(str2, str3));
    }

    public static void i(String str, String str2, String str3) {
        i(str, a(str2, str3));
    }

    public static void v(String str, String str2, String str3) {
        v(str, a(str2, str3));
    }

    public static void w(String str, String str2, String str3) {
        w(str, a(str2, str3));
    }

    public static void a(Context context) {
        SaveLogFileThread saveLogFileThread = f6022g;
        if (saveLogFileThread == null || !saveLogFileThread.f6027d) {
            SaveLogFileThread saveLogFileThread2 = new SaveLogFileThread(context);
            f6022g = saveLogFileThread2;
            saveLogFileThread2.start();
        }
    }

    public static void b(int i3, String str, String str2) {
        String strA = a(a(i3), str, str2);
        ILogOutput iLogOutput = f6023h;
        if (iLogOutput != null) {
            iLogOutput.output(strA);
        } else {
            if (!f6021e || i3 < LOG_FILE_LEVEL) {
                return;
            }
            addLogOutput(strA);
        }
    }

    public static String d() {
        return f6019c.format(Calendar.getInstance().getTime());
    }

    public static String a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append(d());
        sb.append("   ");
        sb.append(str);
        sb.append("   ");
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        sb.append(" :  ");
        if (str3 == null) {
            str3 = "null";
        }
        return n.m(sb, str3, "\n");
    }

    public static String a(String str, String str2) {
        Locale locale = Locale.ENGLISH;
        return "[" + str + "]\t" + str2;
    }

    public static String a(int i3) {
        if (i3 == 2) {
            return bc.aK;
        }
        if (i3 == 3) {
            return "d";
        }
        if (i3 == 4) {
            return bc.aI;
        }
        if (i3 == 5) {
            return "w";
        }
        if (i3 != 6) {
            return "";
        }
        return "e";
    }

    public static void a(int i3, String str, String str2) {
        String strB = b(str);
        if (f6020d) {
            if (i3 == 2) {
                Log.v(strB, str2);
            } else if (i3 == 3) {
                Log.d(strB, str2);
            } else if (i3 == 4) {
                Log.i(strB, str2);
            } else if (i3 == 5) {
                Log.w(strB, str2);
            } else if (i3 == 6) {
                Log.e(strB, str2);
            }
        }
        b(i3, strB, str2);
    }

    public static String a(Context context, String... strArr) {
        File externalFilesDir;
        if (context == null || strArr == null || strArr.length == 0 || (externalFilesDir = context.getExternalFilesDir(null)) == null || !externalFilesDir.exists()) {
            return null;
        }
        StringBuilder sb = new StringBuilder(externalFilesDir.getPath());
        if (sb.toString().endsWith("/")) {
            sb = new StringBuilder(sb.substring(0, sb.lastIndexOf("/")));
        }
        for (String str : strArr) {
            sb.append("/");
            sb.append(str);
            File file = new File(sb.toString());
            if ((!file.exists() || file.isFile()) && !file.mkdir()) {
                w("JL_Log", "createFilePath", "create dir failed. filePath = " + ((Object) sb));
                break;
            }
        }
        return sb.toString();
    }
}
