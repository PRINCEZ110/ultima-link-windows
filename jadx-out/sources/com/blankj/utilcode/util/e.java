package com.blankj.utilcode.util;

import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.app.u0;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.Formatter;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f3179a = {'V', 'D', 'I', 'W', 'E', 'A'};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f3180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.room.g f3181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static SimpleDateFormat f3182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ExecutorService f3183e;
    public static final p.k f;

    static {
        String property = System.getProperty("file.separator");
        f3180b = System.getProperty("line.separator");
        androidx.room.g gVar = new androidx.room.g();
        gVar.f2371b = false;
        gVar.f2373d = b.e();
        u0 u0Var = new u0(8, false);
        u0Var.f423c = new LinkedHashMap();
        u0Var.f424d = new LinkedHashMap();
        u0Var.f422b = "Log";
        gVar.f2374e = u0Var;
        if (!"mounted".equals(Environment.getExternalStorageState()) || b.c().getExternalFilesDir(null) == null) {
            gVar.f2372c = b.c().getFilesDir() + property + "log" + property;
        } else {
            gVar.f2372c = b.c().getExternalFilesDir(null) + property + "log" + property;
        }
        f3181c = gVar;
        f3183e = Executors.newSingleThreadExecutor();
        f = new p.k();
    }

    public static void a(Object... objArr) {
        f3181c.a();
        g(3, "", objArr);
    }

    public static void b(Object... objArr) {
        f3181c.a();
        g(6, "", objArr);
    }

    public static String c(Object obj) {
        String string;
        if (obj == null) {
            return "null";
        }
        p.k kVar = f;
        if (!kVar.isEmpty()) {
            Class<?> cls = obj.getClass();
            if (cls.isAnonymousClass() || cls.isSynthetic()) {
                Type[] genericInterfaces = cls.getGenericInterfaces();
                if (genericInterfaces.length == 1) {
                    Type rawType = genericInterfaces[0];
                    while (rawType instanceof ParameterizedType) {
                        rawType = ((ParameterizedType) rawType).getRawType();
                    }
                    string = rawType.toString();
                } else {
                    Type genericSuperclass = cls.getGenericSuperclass();
                    while (genericSuperclass instanceof ParameterizedType) {
                        genericSuperclass = ((ParameterizedType) genericSuperclass).getRawType();
                    }
                    string = genericSuperclass.toString();
                }
                if (string.startsWith("class ")) {
                    string = string.substring(6);
                } else if (string.startsWith("interface ")) {
                    string = string.substring(10);
                }
                try {
                    cls = Class.forName(string);
                } catch (ClassNotFoundException e7) {
                    e7.printStackTrace();
                }
            }
            if (kVar.getOrDefault(cls, null) != null) {
                throw new ClassCastException();
            }
        }
        return b.k(-1, obj);
    }

    public static String d(StackTraceElement stackTraceElement) {
        String fileName = stackTraceElement.getFileName();
        if (fileName != null) {
            return fileName;
        }
        String className = stackTraceElement.getClassName();
        String[] strArrSplit = className.split("\\.");
        if (strArrSplit.length > 0) {
            className = strArrSplit[strArrSplit.length - 1];
        }
        int iIndexOf = className.indexOf(36);
        if (iIndexOf != -1) {
            className = className.substring(0, iIndexOf);
        }
        return a3.n.y(className, ".java");
    }

    public static void e(Object... objArr) {
        f3181c.a();
        g(4, "", objArr);
    }

    public static void f(String str, String str2) throws Throwable {
        boolean zCreateNewFile;
        f3181c.getClass();
        int i3 = c.f3177a;
        BufferedWriter bufferedWriter = null;
        File file = b.j(str) ? null : new File(str);
        if (file == null || str2 == null) {
            return;
        }
        if (file.exists()) {
            zCreateNewFile = file.isFile();
        } else {
            File parentFile = file.getParentFile();
            if (parentFile == null || (!parentFile.exists() ? parentFile.mkdirs() : parentFile.isDirectory())) {
                zCreateNewFile = false;
            } else {
                try {
                    zCreateNewFile = file.createNewFile();
                } catch (IOException e7) {
                    e7.printStackTrace();
                    zCreateNewFile = false;
                }
            }
        }
        try {
            try {
                if (!zCreateNewFile) {
                    Log.e("FileIOUtils", "create file <" + file + "> failed.");
                    return;
                }
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(file, true));
                    try {
                        bufferedWriter2.write(str2);
                        bufferedWriter2.close();
                    } catch (IOException e8) {
                        e = e8;
                        bufferedWriter = bufferedWriter2;
                        e.printStackTrace();
                        if (bufferedWriter != null) {
                            bufferedWriter.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedWriter = bufferedWriter2;
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (IOException e9) {
                                e9.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e10) {
                    e = e10;
                }
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void g(int i3, String str, Object... objArr) {
        String strSubstring;
        u0 u0Var;
        String string;
        androidx.room.g gVar = f3181c;
        gVar.getClass();
        int i6 = i3 & 15;
        if (i6 >= 2 || i6 >= 2) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            if (3 >= stackTrace.length) {
                String strD = d(stackTrace[3]);
                if (b.j(str)) {
                    int iIndexOf = strD.indexOf(46);
                    if (iIndexOf != -1) {
                        strD = strD.substring(0, iIndexOf);
                    }
                } else {
                    strD = str;
                }
                u0Var = new u0((Comparable) strD, (Object) null, (Comparable) ": ", 7);
            } else {
                StackTraceElement stackTraceElement = stackTrace[3];
                String strD2 = d(stackTraceElement);
                if (b.j(str)) {
                    int iIndexOf2 = strD2.indexOf(46);
                    strSubstring = iIndexOf2 == -1 ? strD2 : strD2.substring(0, iIndexOf2);
                } else {
                    strSubstring = str;
                }
                String string2 = new Formatter().format("%s, %s.%s(%s:%d)", Thread.currentThread().getName(), stackTraceElement.getClassName(), stackTraceElement.getMethodName(), strD2, Integer.valueOf(stackTraceElement.getLineNumber())).toString();
                u0Var = new u0((Comparable) strSubstring, (Object) new String[]{string2}, (Comparable) a3.n.i(" [", string2, "]: "), 7);
            }
            int length = objArr.length;
            String str2 = f3180b;
            if (length == 1) {
                Object obj = objArr[0];
                string = obj == null ? "null" : c(obj);
            } else {
                StringBuilder sb = new StringBuilder();
                int length2 = objArr.length;
                for (int i7 = 0; i7 < length2; i7++) {
                    Object obj2 = objArr[i7];
                    sb.append("args[");
                    sb.append(i7);
                    sb.append("] = ");
                    sb.append(c(obj2));
                    sb.append(str2);
                }
                string = sb.toString();
            }
            if (string.length() == 0) {
                string = "log nothing";
            }
            if (i6 >= 2) {
                String str3 = (String) u0Var.f422b;
                String[] strArr = (String[]) u0Var.f423c;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(" ");
                sb2.append(str2);
                sb2.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                sb2.append(str2);
                if (strArr != null) {
                    for (String str4 : strArr) {
                        sb2.append("│ ");
                        sb2.append(str4);
                        sb2.append(str2);
                    }
                    sb2.append("├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
                    sb2.append(str2);
                }
                for (String str5 : string.split(str2)) {
                    sb2.append("│ ");
                    sb2.append(str5);
                    sb2.append(str2);
                }
                sb2.append("└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                String string3 = sb2.toString();
                int length3 = string3.length();
                int i8 = 1100;
                int i9 = (length3 - 113) / 1100;
                if (i9 > 0) {
                    h(i6, str3, string3.substring(0, 1100) + str2 + "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                    int i10 = 1;
                    while (i10 < i9) {
                        StringBuilder sb3 = new StringBuilder(" ");
                        sb3.append(str2);
                        sb3.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                        sb3.append(str2);
                        sb3.append("│ ");
                        int i11 = i10;
                        int i12 = i8 + 1100;
                        sb3.append(string3.substring(i8, i12));
                        sb3.append(str2);
                        sb3.append("└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                        h(i6, str3, sb3.toString());
                        i8 = i12;
                        i10 = i11 + 1;
                    }
                    if (i8 != length3 - 113) {
                        h(i6, str3, " " + str2 + "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────" + str2 + "│ " + string3.substring(i8, length3));
                    }
                } else {
                    h(i6, str3, string3);
                }
            }
            if (gVar.f2371b && i6 >= 2) {
                f3183e.execute(new androidx.activity.d(i6, u0Var, string));
            }
        }
    }

    public static void h(int i3, String str, String str2) {
        Log.println(i3, str, str2);
        f3181c.getClass();
    }

    public static void i(String str, String str2) throws Throwable {
        androidx.room.g gVar = f3181c;
        LinkedHashMap linkedHashMap = (LinkedHashMap) ((u0) gVar.f2374e).f423c;
        if (!TextUtils.isEmpty("Date of Log") && !TextUtils.isEmpty(str2)) {
            linkedHashMap.put("Date of Log" + "                   ".substring(0, 8), str2);
        }
        f(str, ((u0) gVar.f2374e).toString());
    }
}
