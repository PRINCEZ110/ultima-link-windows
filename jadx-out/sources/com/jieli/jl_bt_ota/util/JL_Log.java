package com.jieli.jl_bt_ota.util;

import a3.n;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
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
    public static long FILE_SIZE_LIMIT = 314572800;
    public static final int LEVEL_DEBUG = 2;
    public static final int LEVEL_ERROR = 5;
    public static final int LEVEL_INFO = 3;
    public static final int LEVEL_VERBOSE = 1;
    public static final int LEVEL_WARN = 4;
    public static int SAVE_LOG_LEVEL = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f6312a = "ota:";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f6313b = "logcat";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f6314c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f6315d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f6316e = null;

    @SuppressLint({"ConstantLocale"})
    private static final SimpleDateFormat f = new SimpleDateFormat("yyyyMMddHHmmss.SSS", Locale.getDefault());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static SaveLogFileThread f6317g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static Context f6318h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static ILogOutput f6319i = null;
    public static boolean isTest = false;

    public interface ILogOutput {
        void output(String str);
    }

    public static class SaveLogFileThread extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LinkedBlockingQueue<byte[]> f6320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Context f6321b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile boolean f6322c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private volatile boolean f6323d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f6324e;
        private FileOutputStream f;

        public SaveLogFileThread(Context context) {
            super("SaveLogFileThread");
            this.f6320a = new LinkedBlockingQueue<>();
            this.f6321b = context;
        }

        public void addLog(byte[] bArr) {
            if (bArr != null) {
                try {
                    this.f6320a.put(bArr);
                    a();
                } catch (InterruptedException e7) {
                    e7.printStackTrace();
                }
            }
        }

        public synchronized void closeSaveFile() {
            this.f6323d = false;
            a();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            FileOutputStream fileOutputStream;
            this.f6323d = a(this.f6321b);
            synchronized (this.f6320a) {
                while (this.f6323d) {
                    try {
                        if (this.f6320a.isEmpty()) {
                            this.f6322c = true;
                            try {
                                this.f6320a.wait();
                            } catch (InterruptedException e7) {
                                e7.printStackTrace();
                            }
                        } else {
                            this.f6322c = false;
                            byte[] bArrPoll = this.f6320a.poll();
                            if (bArrPoll != null && (fileOutputStream = this.f) != null) {
                                try {
                                    fileOutputStream.write(bArrPoll);
                                    this.f6324e += (long) bArrPoll.length;
                                } catch (IOException e8) {
                                    e8.printStackTrace();
                                }
                                if (this.f6324e >= JL_Log.FILE_SIZE_LIMIT) {
                                    try {
                                        this.f.close();
                                    } catch (IOException e9) {
                                        e9.printStackTrace();
                                    }
                                    this.f6323d = a(this.f6321b);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f6323d = false;
            this.f6322c = false;
            this.f6320a.clear();
            FileOutputStream fileOutputStream2 = this.f;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            }
            SaveLogFileThread unused = JL_Log.f6317g = null;
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            this.f6324e = 0L;
            this.f6323d = this.f6321b != null;
            super.start();
        }

        private void a() {
            if (this.f6322c) {
                synchronized (this.f6320a) {
                    this.f6320a.notify();
                }
            }
        }

        private boolean a(Context context) {
            if (context == null) {
                return false;
            }
            if (TextUtils.isEmpty(JL_Log.f6316e)) {
                String unused = JL_Log.f6316e = JL_Log.b(context, "logcat");
            }
            try {
                this.f = new FileOutputStream(JL_Log.f6316e + "/ota_log_app_" + JL_Log.d() + ".txt", true);
                this.f6324e = 0L;
                return true;
            } catch (FileNotFoundException e7) {
                e7.printStackTrace();
                return false;
            }
        }
    }

    public static void addLogOutput(String str) {
        if (f6315d) {
            if (f6317g == null) {
                a(f6318h);
                SystemClock.sleep(20L);
            }
            SaveLogFileThread saveLogFileThread = f6317g;
            if (saveLogFileThread != null) {
                saveLogFileThread.addLog(str.getBytes());
            }
        }
    }

    private static void c(int i3, String str, String str2) {
        String strA = a(a(i3), str, str2);
        ILogOutput iLogOutput = f6319i;
        if (iLogOutput != null) {
            iLogOutput.output(strA);
        } else {
            if (i3 < SAVE_LOG_LEVEL) {
                return;
            }
            addLogOutput(strA);
        }
    }

    public static void d(String str, String str2) {
        a(2, str, str2);
    }

    public static void e(String str, String str2) {
        a(5, str, str2);
    }

    public static boolean getSaveLogFile() {
        return f6315d;
    }

    public static String getSaveLogPath(Context context) {
        return b(context, "logcat");
    }

    public static void i(String str, String str2) {
        a(3, str, str2);
    }

    public static boolean isIsLog() {
        return f6314c;
    }

    public static void setIsSaveLogFile(Context context, boolean z4) {
        f6315d = z4;
        if (z4) {
            a(context);
        } else {
            c();
        }
    }

    public static void setIsTest(boolean z4) {
        isTest = z4;
    }

    public static void setLog(boolean z4) {
        f6314c = z4;
    }

    public static void setLogOutput(ILogOutput iLogOutput) {
        f6319i = iLogOutput;
    }

    public static void v(String str, String str2) {
        a(1, str, str2);
    }

    public static void w(String str, String str2) {
        a(4, str, str2);
    }

    private static String b(String str) {
        return n.h(f6312a, str);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static String d() {
        return f.format(Calendar.getInstance().getTime());
    }

    private static String a(String str, String str2, String str3) {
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

    private static void c() {
        SaveLogFileThread saveLogFileThread = f6317g;
        if (saveLogFileThread != null) {
            saveLogFileThread.closeSaveFile();
            f6317g = null;
        }
        f6318h = null;
    }

    private static void b(int i3, String str, String str2) {
        System.out.printf(Locale.ENGLISH, "%s\t%s\t%s%n", a(i3), str, str2);
    }

    private static String a(String str, String str2) {
        Locale locale = Locale.ENGLISH;
        return "[" + str + "] >>> " + str2;
    }

    private static String a(int i3) {
        if (i3 == 1) {
            return bc.aK;
        }
        if (i3 == 2) {
            return "d";
        }
        if (i3 == 3) {
            return bc.aI;
        }
        if (i3 == 4) {
            return "w";
        }
        if (i3 != 5) {
            return "";
        }
        return "e";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(Context context, String... strArr) {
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
                w("jieli", "create dir failed. filePath = " + ((Object) sb));
                break;
            }
        }
        return sb.toString();
    }

    private static void a(int i3, String str, String str2) {
        String strB = b(str);
        if (f6314c) {
            if (isTest) {
                b(i3, strB, str2);
            } else if (i3 == 1) {
                Log.v(strB, str2);
            } else if (i3 == 2) {
                Log.d(strB, str2);
            } else if (i3 == 3) {
                Log.i(strB, str2);
            } else if (i3 == 4) {
                Log.w(strB, str2);
            } else if (i3 != 5) {
                return;
            } else {
                Log.e(strB, str2);
            }
        }
        c(i3, strB, str2);
    }

    private static void a(Context context) {
        SaveLogFileThread saveLogFileThread = f6317g;
        if (saveLogFileThread == null || !saveLogFileThread.f6323d) {
            if (f6318h == null) {
                if (context == null) {
                    context = CommonUtil.getMainContext();
                }
                f6318h = context;
            }
            SaveLogFileThread saveLogFileThread2 = new SaveLogFileThread(f6318h);
            f6317g = saveLogFileThread2;
            saveLogFileThread2.start();
        }
    }
}
