package com.tencent.bugly.crashreport.crash.jni;

import android.content.Context;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.proguard.j;
import com.tencent.bugly.proguard.w;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private StringBuilder f6614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6615b;

    public b(StringBuilder sb, int i3) {
        this.f6614a = sb;
        this.f6615b = i3;
    }

    private static Map<String, Integer> c(String str) {
        if (str == null) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            for (String str2 : str.split(",")) {
                String[] strArrSplit = str2.split(":");
                if (strArrSplit.length != 2) {
                    w.e("error format at %s", str2);
                    return null;
                }
                map.put(strArrSplit[0], Integer.valueOf(Integer.parseInt(strArrSplit[1])));
            }
            return map;
        } catch (Exception e7) {
            w.e("error format intStateStr %s", str);
            e7.printStackTrace();
            return null;
        }
    }

    private void d(String str) {
        for (int i3 = 0; i3 < this.f6615b; i3++) {
            this.f6614a.append('\t');
        }
        if (str != null) {
            StringBuilder sb = this.f6614a;
            sb.append(str);
            sb.append(": ");
        }
    }

    public b a(boolean z4, String str) {
        d(str);
        StringBuilder sb = this.f6614a;
        sb.append(z4 ? 'T' : 'F');
        sb.append('\n');
        return this;
    }

    public b b(String str, String str2) {
        d(str2);
        if (str == null) {
            this.f6614a.append("null\n");
            return this;
        }
        StringBuilder sb = this.f6614a;
        sb.append(str);
        sb.append('\n');
        return this;
    }

    public b a(byte b3, String str) {
        d(str);
        StringBuilder sb = this.f6614a;
        sb.append((int) b3);
        sb.append('\n');
        return this;
    }

    public static void b(String str) {
        File file = new File(str, "rqd_record.eup");
        if (file.exists() && file.canWrite()) {
            file.delete();
            w.c("delete record file %s", file.getAbsoluteFile());
        }
        File file2 = new File(str, "reg_record.txt");
        if (file2.exists() && file2.canWrite()) {
            file2.delete();
            w.c("delete record file %s", file2.getAbsoluteFile());
        }
        File file3 = new File(str, "map_record.txt");
        if (file3.exists() && file3.canWrite()) {
            file3.delete();
            w.c("delete record file %s", file3.getAbsoluteFile());
        }
        File file4 = new File(str, "backup_record.txt");
        if (file4.exists() && file4.canWrite()) {
            file4.delete();
            w.c("delete record file %s", file4.getAbsoluteFile());
        }
    }

    private static String d(String str, String str2) {
        BufferedReader bufferedReaderA = com.tencent.bugly.proguard.a.a(str, "map_record.txt");
        if (bufferedReaderA == null) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            if (!bufferedReaderA.readLine().startsWith(str2)) {
                try {
                    bufferedReaderA.close();
                } catch (Exception e7) {
                    w.a(e7);
                }
                return null;
            }
            while (true) {
                String line = bufferedReaderA.readLine();
                if (line != null) {
                    sb.append("  ");
                    sb.append(line);
                    sb.append("\n");
                } else {
                    String string = sb.toString();
                    try {
                        bufferedReaderA.close();
                        return string;
                    } catch (Exception e8) {
                        w.a(e8);
                        return string;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                w.a(th);
                return null;
            } finally {
                try {
                    bufferedReaderA.close();
                } catch (Exception e9) {
                    w.a(e9);
                }
            }
        }
    }

    public b a(char c2, String str) {
        d(str);
        StringBuilder sb = this.f6614a;
        sb.append(c2);
        sb.append('\n');
        return this;
    }

    public b a(short s4, String str) {
        d(str);
        StringBuilder sb = this.f6614a;
        sb.append((int) s4);
        sb.append('\n');
        return this;
    }

    public b a(int i3, String str) {
        d(str);
        StringBuilder sb = this.f6614a;
        sb.append(i3);
        sb.append('\n');
        return this;
    }

    public static String a(String str) {
        if (str == null) {
            return "";
        }
        String[] strArrSplit = str.split("\n");
        if (strArrSplit == null || strArrSplit.length == 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : strArrSplit) {
            if (!str2.contains("java.lang.Thread.getStackTrace(")) {
                sb.append(str2);
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    private static String c(String str, String str2) {
        BufferedReader bufferedReaderA = com.tencent.bugly.proguard.a.a(str, "reg_record.txt");
        if (bufferedReaderA == null) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            if (!bufferedReaderA.readLine().startsWith(str2)) {
                try {
                    bufferedReaderA.close();
                } catch (Exception e7) {
                    w.a(e7);
                }
                return null;
            }
            int i3 = 18;
            int i6 = 0;
            int length = 0;
            while (true) {
                String line = bufferedReaderA.readLine();
                if (line != null) {
                    if (i6 % 4 == 0) {
                        if (i6 > 0) {
                            sb.append("\n");
                        }
                        sb.append("  ");
                    } else {
                        if (line.length() > 16) {
                            i3 = 28;
                        }
                        sb.append("                ".substring(0, i3 - length));
                    }
                    length = line.length();
                    sb.append(line);
                    i6++;
                } else {
                    sb.append("\n");
                    String string = sb.toString();
                    try {
                        bufferedReaderA.close();
                        return string;
                    } catch (Exception e8) {
                        w.a(e8);
                        return string;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                w.a(th);
                return null;
            } finally {
                try {
                    bufferedReaderA.close();
                } catch (Exception e9) {
                    w.a(e9);
                }
            }
        }
    }

    public b a(long j2, String str) {
        d(str);
        StringBuilder sb = this.f6614a;
        sb.append(j2);
        sb.append('\n');
        return this;
    }

    public b a(float f, String str) {
        d(str);
        StringBuilder sb = this.f6614a;
        sb.append(f);
        sb.append('\n');
        return this;
    }

    private static CrashDetailBean a(Context context, Map<String, String> map, NativeExceptionHandler nativeExceptionHandler) {
        int i3;
        Map<String, String> map2;
        if (map == null) {
            return null;
        }
        if (com.tencent.bugly.crashreport.common.info.a.a(context) == null) {
            w.e("abnormal com info not created", new Object[0]);
            return null;
        }
        String str = map.get("intStateStr");
        if (str != null && str.trim().length() > 0) {
            Map<String, Integer> mapC = c(str);
            if (mapC == null) {
                w.e("parse intSateMap fail", Integer.valueOf(map.size()));
                return null;
            }
            try {
                int iIntValue = mapC.get("ep").intValue();
                int iIntValue2 = mapC.get("et").intValue();
                mapC.get("sino").getClass();
                int iIntValue3 = mapC.get("sico").intValue();
                int iIntValue4 = mapC.get("spd").intValue();
                mapC.get("sud").getClass();
                long jIntValue = mapC.get("ets").intValue();
                long jIntValue2 = mapC.get("etms").intValue();
                String str2 = map.get("soVersion");
                if (str2 == null) {
                    w.e("error format at version", new Object[0]);
                    return null;
                }
                String str3 = map.get("errorAddr");
                String str4 = "unknown2";
                String str5 = str3 == null ? "unknown2" : str3;
                String str6 = map.get("codeMsg");
                if (str6 == null) {
                    str6 = "unknown2";
                }
                String str7 = map.get("tombPath");
                String str8 = str7 == null ? "unknown2" : str7;
                String str9 = map.get("signalName");
                if (str9 == null) {
                    str9 = "unknown2";
                }
                i3 = 0;
                try {
                    map.get("errnoMsg");
                    String str10 = map.get("stack");
                    if (str10 != null) {
                        str4 = str10;
                    }
                    String str11 = map.get("jstack");
                    if (str11 != null) {
                        str4 = str4 + "java:\n" + str11;
                    }
                    long j2 = (jIntValue * 1000) + (jIntValue2 / 1000);
                    String strA = a(str4);
                    String str12 = map.get("sendingProcess");
                    if (str12 == null) {
                        str12 = "UNKNOWN";
                    }
                    String str13 = str12 + "(" + iIntValue4 + ")";
                    if (iIntValue3 > 0) {
                        str9 = str9 + "(" + str6 + ")";
                        str6 = "KERNEL";
                    }
                    String str14 = str6;
                    String str15 = str9;
                    String str16 = map.get("nativeLog");
                    byte[] bArrA = (str16 == null || str16.isEmpty()) ? null : com.tencent.bugly.proguard.a.a((File) null, str16);
                    String str17 = map.get("processName");
                    if (str17 == null) {
                        str17 = "unknown(" + iIntValue + ")";
                    }
                    String str18 = str17;
                    String str19 = map.get("threadName");
                    if (str19 == null) {
                        str19 = "unknown";
                    }
                    String str20 = str19 + "(" + iIntValue2 + ")";
                    String str21 = map.get("key-value");
                    if (str21 != null) {
                        HashMap map3 = new HashMap();
                        for (String str22 : str21.split("\n")) {
                            String[] strArrSplit = str22.split("=");
                            if (strArrSplit.length == 2) {
                                map3.put(strArrSplit[0], strArrSplit[1]);
                            }
                        }
                        map2 = map3;
                    } else {
                        map2 = null;
                    }
                    CrashDetailBean crashDetailBeanPackageCrashDatas = nativeExceptionHandler.packageCrashDatas(str18, str20, j2, str15, str5, strA, str14, str13, str8, str2, bArrA, map2, false);
                    if (crashDetailBeanPackageCrashDatas != null) {
                        String str23 = map.get("userId");
                        if (str23 != null) {
                            crashDetailBeanPackageCrashDatas.m = str23;
                        }
                        String str24 = map.get("sysLog");
                        if (str24 != null) {
                            crashDetailBeanPackageCrashDatas.f6482w = str24;
                        }
                        String str25 = map.get("appVersion");
                        if (str25 != null) {
                            crashDetailBeanPackageCrashDatas.f = str25;
                        }
                        crashDetailBeanPackageCrashDatas.f6484y = null;
                        crashDetailBeanPackageCrashDatas.f6471k = true;
                    }
                    return crashDetailBeanPackageCrashDatas;
                } catch (Throwable th) {
                    th = th;
                    w.e("error format", new Object[i3]);
                    th.printStackTrace();
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                i3 = 0;
            }
        } else {
            w.e("no intStateStr", new Object[0]);
            return null;
        }
    }

    public b a(double d3, String str) {
        d(str);
        StringBuilder sb = this.f6614a;
        sb.append(d3);
        sb.append('\n');
        return this;
    }

    public b a(byte[] bArr, String str) {
        d(str);
        if (bArr == null) {
            this.f6614a.append("null\n");
            return this;
        }
        if (bArr.length == 0) {
            StringBuilder sb = this.f6614a;
            sb.append(bArr.length);
            sb.append(", []\n");
            return this;
        }
        StringBuilder sb2 = this.f6614a;
        sb2.append(bArr.length);
        sb2.append(", [\n");
        b bVar = new b(this.f6614a, this.f6615b + 1);
        for (byte b3 : bArr) {
            bVar.a(b3, (String) null);
        }
        a(']', (String) null);
        return this;
    }

    public b a(short[] sArr, String str) {
        d(str);
        if (sArr == null) {
            this.f6614a.append("null\n");
            return this;
        }
        if (sArr.length == 0) {
            StringBuilder sb = this.f6614a;
            sb.append(sArr.length);
            sb.append(", []\n");
            return this;
        }
        StringBuilder sb2 = this.f6614a;
        sb2.append(sArr.length);
        sb2.append(", [\n");
        b bVar = new b(this.f6614a, this.f6615b + 1);
        for (short s4 : sArr) {
            bVar.a(s4, (String) null);
        }
        a(']', (String) null);
        return this;
    }

    public b a(int[] iArr, String str) {
        d(str);
        if (iArr == null) {
            this.f6614a.append("null\n");
            return this;
        }
        if (iArr.length == 0) {
            StringBuilder sb = this.f6614a;
            sb.append(iArr.length);
            sb.append(", []\n");
            return this;
        }
        StringBuilder sb2 = this.f6614a;
        sb2.append(iArr.length);
        sb2.append(", [\n");
        b bVar = new b(this.f6614a, this.f6615b + 1);
        for (int i3 : iArr) {
            bVar.a(i3, (String) null);
        }
        a(']', (String) null);
        return this;
    }

    public b a(long[] jArr, String str) {
        d(str);
        if (jArr == null) {
            this.f6614a.append("null\n");
            return this;
        }
        if (jArr.length == 0) {
            StringBuilder sb = this.f6614a;
            sb.append(jArr.length);
            sb.append(", []\n");
            return this;
        }
        StringBuilder sb2 = this.f6614a;
        sb2.append(jArr.length);
        sb2.append(", [\n");
        b bVar = new b(this.f6614a, this.f6615b + 1);
        for (long j2 : jArr) {
            bVar.a(j2, (String) null);
        }
        a(']', (String) null);
        return this;
    }

    public b a(float[] fArr, String str) {
        d(str);
        if (fArr == null) {
            this.f6614a.append("null\n");
            return this;
        }
        if (fArr.length == 0) {
            StringBuilder sb = this.f6614a;
            sb.append(fArr.length);
            sb.append(", []\n");
            return this;
        }
        StringBuilder sb2 = this.f6614a;
        sb2.append(fArr.length);
        sb2.append(", [\n");
        b bVar = new b(this.f6614a, this.f6615b + 1);
        for (float f : fArr) {
            bVar.a(f, (String) null);
        }
        a(']', (String) null);
        return this;
    }

    public b a(double[] dArr, String str) {
        d(str);
        if (dArr == null) {
            this.f6614a.append("null\n");
            return this;
        }
        if (dArr.length == 0) {
            StringBuilder sb = this.f6614a;
            sb.append(dArr.length);
            sb.append(", []\n");
            return this;
        }
        StringBuilder sb2 = this.f6614a;
        sb2.append(dArr.length);
        sb2.append(", [\n");
        b bVar = new b(this.f6614a, this.f6615b + 1);
        for (double d3 : dArr) {
            bVar.a(d3, (String) null);
        }
        a(']', (String) null);
        return this;
    }

    private static String a(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i3 = inputStream.read();
            if (i3 == -1) {
                return null;
            }
            if (i3 == 0) {
                return sb.toString();
            }
            sb.append((char) i3);
        }
    }

    public <K, V> b a(Map<K, V> map, String str) {
        d(str);
        if (map == null) {
            this.f6614a.append("null\n");
            return this;
        }
        if (map.isEmpty()) {
            StringBuilder sb = this.f6614a;
            sb.append(map.size());
            sb.append(", {}\n");
            return this;
        }
        StringBuilder sb2 = this.f6614a;
        sb2.append(map.size());
        sb2.append(", {\n");
        b bVar = new b(this.f6614a, this.f6615b + 1);
        b bVar2 = new b(this.f6614a, this.f6615b + 2);
        for (Map.Entry<K, V> entry : map.entrySet()) {
            bVar.a('(', (String) null);
            bVar2.a(entry.getKey(), (String) null);
            bVar2.a(entry.getValue(), (String) null);
            bVar.a(')', (String) null);
        }
        a('}', (String) null);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean] */
    public static CrashDetailBean a(Context context, String str, NativeExceptionHandler nativeExceptionHandler) {
        FileInputStream fileInputStream;
        String str2;
        String strA;
        ?? r3 = 0;
        if (context != null && str != null && nativeExceptionHandler != null) {
            File file = new File(str, "rqd_record.eup");
            if (file.exists()) {
                ?? CanRead = file.canRead();
                try {
                    if (CanRead != 0) {
                        try {
                            fileInputStream = new FileInputStream(file);
                            try {
                                String strA2 = a(fileInputStream);
                                if (strA2 != null && strA2.equals("NATIVE_RQD_REPORT")) {
                                    HashMap map = new HashMap();
                                    loop0: while (true) {
                                        str2 = null;
                                        while (true) {
                                            strA = a(fileInputStream);
                                            if (strA == null) {
                                                break loop0;
                                            }
                                            if (str2 == null) {
                                                str2 = strA;
                                            }
                                        }
                                        map.put(str2, strA);
                                    }
                                    if (str2 != null) {
                                        w.e("record not pair! drop! %s", str2);
                                        try {
                                            fileInputStream.close();
                                        } catch (IOException e7) {
                                            e7.printStackTrace();
                                        }
                                        return null;
                                    }
                                    CrashDetailBean crashDetailBeanA = a(context, map, nativeExceptionHandler);
                                    try {
                                        fileInputStream.close();
                                        return crashDetailBeanA;
                                    } catch (IOException e8) {
                                        e8.printStackTrace();
                                        return crashDetailBeanA;
                                    }
                                }
                                w.e("record read fail! %s", strA2);
                                try {
                                    fileInputStream.close();
                                } catch (IOException e9) {
                                    e9.printStackTrace();
                                }
                                return null;
                            } catch (IOException e10) {
                                e = e10;
                                e.printStackTrace();
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException e11) {
                                        e11.printStackTrace();
                                    }
                                }
                                return null;
                            }
                        } catch (IOException e12) {
                            e = e12;
                            fileInputStream = null;
                        } catch (Throwable th) {
                            th = th;
                            if (r3 != 0) {
                                try {
                                    r3.close();
                                } catch (IOException e13) {
                                    e13.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r3 = CanRead;
                }
            }
            return null;
        }
        w.e("get eup record file args error", new Object[0]);
        return null;
    }

    public <T> b a(T[] tArr, String str) {
        d(str);
        if (tArr == null) {
            this.f6614a.append("null\n");
            return this;
        }
        if (tArr.length == 0) {
            StringBuilder sb = this.f6614a;
            sb.append(tArr.length);
            sb.append(", []\n");
            return this;
        }
        StringBuilder sb2 = this.f6614a;
        sb2.append(tArr.length);
        sb2.append(", [\n");
        b bVar = new b(this.f6614a, this.f6615b + 1);
        for (T t6 : tArr) {
            bVar.a(t6, (String) null);
        }
        a(']', (String) null);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> b a(Collection<T> collection, String str) {
        if (collection == null) {
            d(str);
            this.f6614a.append("null\t");
            return this;
        }
        return a(collection.toArray(), str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> b a(T t6, String str) {
        if (t6 == 0) {
            this.f6614a.append("null\n");
            return this;
        }
        if (t6 instanceof Byte) {
            a(((Byte) t6).byteValue(), str);
            return this;
        }
        if (t6 instanceof Boolean) {
            a(((Boolean) t6).booleanValue(), str);
            return this;
        }
        if (t6 instanceof Short) {
            a(((Short) t6).shortValue(), str);
            return this;
        }
        if (t6 instanceof Integer) {
            a(((Integer) t6).intValue(), str);
            return this;
        }
        if (t6 instanceof Long) {
            a(((Long) t6).longValue(), str);
            return this;
        }
        if (t6 instanceof Float) {
            a(((Float) t6).floatValue(), str);
            return this;
        }
        if (t6 instanceof Double) {
            a(((Double) t6).doubleValue(), str);
            return this;
        }
        if (t6 instanceof String) {
            b((String) t6, str);
            return this;
        }
        if (t6 instanceof Map) {
            a((Map) t6, str);
            return this;
        }
        if (t6 instanceof List) {
            a((Collection) t6, str);
            return this;
        }
        if (t6 instanceof j) {
            a((j) t6, str);
            return this;
        }
        if (t6 instanceof byte[]) {
            a((byte[]) t6, str);
            return this;
        }
        if (t6 instanceof boolean[]) {
            a((boolean[]) t6, str);
            return this;
        }
        if (t6 instanceof short[]) {
            a((short[]) t6, str);
            return this;
        }
        if (t6 instanceof int[]) {
            a((int[]) t6, str);
            return this;
        }
        if (t6 instanceof long[]) {
            a((long[]) t6, str);
            return this;
        }
        if (t6 instanceof float[]) {
            a((float[]) t6, str);
            return this;
        }
        if (t6 instanceof double[]) {
            a((double[]) t6, str);
            return this;
        }
        if (t6.getClass().isArray()) {
            a((Object[]) t6, str);
            return this;
        }
        throw new com.tencent.bugly.proguard.b("write object error: unsupport type.");
    }

    public b a(j jVar, String str) {
        a('{', str);
        if (jVar == null) {
            StringBuilder sb = this.f6614a;
            sb.append('\t');
            sb.append("null");
        } else {
            jVar.a(this.f6614a, this.f6615b + 1);
        }
        a('}', (String) null);
        return this;
    }

    public static String a(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        String strC = c(str, str2);
        if (strC != null && !strC.isEmpty()) {
            sb.append("Register infos:\n");
            sb.append(strC);
        }
        String strD = d(str, str2);
        if (strD != null && !strD.isEmpty()) {
            if (sb.length() > 0) {
                sb.append("\n");
            }
            sb.append("System SO infos:\n");
            sb.append(strD);
        }
        return sb.toString();
    }
}
