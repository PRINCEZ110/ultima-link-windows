package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import com.jieli.bluetooth.constant.BluetoothConstant;
import com.jieli.bluetooth.utils.JL_Log;
import com.tencent.bugly.crashreport.biz.UserInfoBean;
import com.tencent.bugly.crashreport.common.info.AppInfo;
import com.tencent.bugly.crashreport.common.info.PlugInBean;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.X509EncodedKeySpec;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected HashMap<String, HashMap<String, byte[]>> f6616a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f6617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    h f6618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashMap<String, Object> f6619d;

    public a() {
        new HashMap();
        this.f6619d = new HashMap<>();
        this.f6617b = "GBK";
        this.f6618c = new h();
    }

    public static aw a(UserInfoBean userInfoBean) {
        if (userInfoBean == null) {
            return null;
        }
        aw awVar = new aw();
        awVar.f6730a = userInfoBean.f6361e;
        awVar.f6734e = userInfoBean.f6365j;
        awVar.f6733d = userInfoBean.f6359c;
        awVar.f6732c = userInfoBean.f6360d;
        awVar.f6735g = com.tencent.bugly.crashreport.common.info.a.a().h();
        awVar.f6736h = userInfoBean.f6369o == 1;
        int i3 = userInfoBean.f6358b;
        if (i3 == 1) {
            awVar.f6731b = (byte) 1;
        } else if (i3 == 2) {
            awVar.f6731b = (byte) 4;
        } else if (i3 == 3) {
            awVar.f6731b = (byte) 2;
        } else if (i3 == 4) {
            awVar.f6731b = (byte) 3;
        } else {
            if (i3 < 10 || i3 >= 20) {
                w.e("unknown uinfo type %d ", Integer.valueOf(i3));
                return null;
            }
            awVar.f6731b = (byte) i3;
        }
        HashMap map = new HashMap();
        awVar.f = map;
        if (userInfoBean.f6370p >= 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(userInfoBean.f6370p);
            map.put("C01", sb.toString());
        }
        if (userInfoBean.f6371q >= 0) {
            Map<String, String> map2 = awVar.f;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(userInfoBean.f6371q);
            map2.put("C02", sb2.toString());
        }
        Map<String, String> map3 = userInfoBean.f6372r;
        if (map3 != null && map3.size() > 0) {
            for (Map.Entry<String, String> entry : userInfoBean.f6372r.entrySet()) {
                awVar.f.put("C03_" + entry.getKey(), entry.getValue());
            }
        }
        Map<String, String> map4 = userInfoBean.f6373s;
        if (map4 != null && map4.size() > 0) {
            for (Map.Entry<String, String> entry2 : userInfoBean.f6373s.entrySet()) {
                awVar.f.put("C04_" + entry2.getKey(), entry2.getValue());
            }
        }
        Map<String, String> map5 = awVar.f;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(true ^ userInfoBean.f6367l);
        map5.put("A36", sb3.toString());
        Map<String, String> map6 = awVar.f;
        StringBuilder sb4 = new StringBuilder();
        sb4.append(userInfoBean.f6362g);
        map6.put("F02", sb4.toString());
        Map<String, String> map7 = awVar.f;
        StringBuilder sb5 = new StringBuilder();
        sb5.append(userInfoBean.f6363h);
        map7.put("F03", sb5.toString());
        awVar.f.put("F04", userInfoBean.f6365j);
        Map<String, String> map8 = awVar.f;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(userInfoBean.f6364i);
        map8.put("F05", sb6.toString());
        awVar.f.put("F06", userInfoBean.m);
        Map<String, String> map9 = awVar.f;
        StringBuilder sb7 = new StringBuilder();
        sb7.append(userInfoBean.f6366k);
        map9.put("F10", sb7.toString());
        w.c("summary type %d vm:%d", Byte.valueOf(awVar.f6731b), Integer.valueOf(awVar.f.size()));
        return awVar;
    }

    public static String b() {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date());
        } catch (Exception unused) {
            return new Date().toString();
        }
    }

    public static long c() {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
            return simpleDateFormat.parse(simpleDateFormat.format(new Date())).getTime();
        } catch (Throwable th) {
            if (w.a(th)) {
                return -1L;
            }
            th.printStackTrace();
            return -1L;
        }
    }

    public static long d(byte[] bArr) {
        if (bArr == null) {
            return -1L;
        }
        try {
            return Long.parseLong(new String(bArr, "utf-8"));
        } catch (UnsupportedEncodingException e7) {
            e7.printStackTrace();
            return -1L;
        }
    }

    public static byte[] b(byte[] bArr, int i3) {
        if (bArr == null || i3 == -1) {
            return bArr;
        }
        w.c("rqdp{  unzp:} %s rqdp{  len:} %s", Integer.valueOf(i3), Integer.valueOf(bArr.length));
        try {
            ah ahVarA = ag.a(i3);
            if (ahVarA == null) {
                return null;
            }
            return ahVarA.b(bArr);
        } catch (Throwable th) {
            if (!w.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    public static String c(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                messageDigest.update(bArr);
                return b(messageDigest.digest());
            } catch (Throwable th) {
                if (w.a(th)) {
                    return null;
                }
                th.printStackTrace();
                return null;
            }
        }
        return "NULL";
    }

    public static String b(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b3 : bArr) {
            String hexString = Integer.toHexString(b3 & 255);
            if (hexString.length() == 1) {
                stringBuffer.append("0");
            }
            stringBuffer.append(hexString);
        }
        return stringBuffer.toString().toUpperCase();
    }

    public static void b(Parcel parcel, Map<String, String> map) {
        if (map != null && map.size() > 0) {
            int size = map.size();
            ArrayList<String> arrayList = new ArrayList<>(size);
            ArrayList<String> arrayList2 = new ArrayList<>(size);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                arrayList.add(entry.getKey());
                arrayList2.add(entry.getValue());
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("keys", arrayList);
            bundle.putStringArrayList("values", arrayList2);
            parcel.writeBundle(bundle);
            return;
        }
        parcel.writeBundle(null);
    }

    public static Map<String, String> b(Parcel parcel) {
        Bundle bundle = parcel.readBundle();
        if (bundle == null) {
            return null;
        }
        ArrayList<String> stringArrayList = bundle.getStringArrayList("keys");
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("values");
        if (stringArrayList != null && stringArrayList2 != null && stringArrayList.size() == stringArrayList2.size()) {
            HashMap map = new HashMap(stringArrayList.size());
            for (int i3 = 0; i3 < stringArrayList.size(); i3++) {
                map.put(stringArrayList.get(i3), stringArrayList2.get(i3));
            }
            return map;
        }
        w.e("map parcel error!", new Object[0]);
        return null;
    }

    public void a(String str) {
        this.f6617b = str;
    }

    public static String a(Throwable th) {
        if (th == null) {
            return "";
        }
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            return stringWriter.getBuffer().toString();
        } catch (Throwable th2) {
            if (!w.a(th2)) {
                th2.printStackTrace();
                return "fail";
            }
            return "fail";
        }
    }

    public static byte[] b(int i3, byte[] bArr, byte[] bArr2) {
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArr2));
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(1, publicKeyGeneratePublic);
            return cipher.doFinal(bArr);
        } catch (Exception e7) {
            if (w.b(e7)) {
                return null;
            }
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00c2 A[PHI: r7
  0x00c2: PHI (r7v2 java.lang.String) = 
  (r7v1 java.lang.String)
  (r7v1 java.lang.String)
  (r7v3 java.lang.String)
  (r7v3 java.lang.String)
  (r7v4 java.lang.String)
  (r7v4 java.lang.String)
 binds: [B:21:0x0055, B:23:0x005b, B:26:0x0067, B:28:0x006d, B:36:0x0089, B:38:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    public static String a(ArrayList<String> arrayList) {
        StringBuffer stringBuffer = new StringBuffer();
        int i3 = 0;
        int i6 = 0;
        while (true) {
            String str = "map";
            if (i6 < arrayList.size()) {
                String str2 = arrayList.get(i6);
                if (str2.equals("java.lang.Integer") || str2.equals("int")) {
                    str = "int32";
                } else if (str2.equals("java.lang.Boolean") || str2.equals("boolean")) {
                    str = "bool";
                } else if (str2.equals("java.lang.Byte") || str2.equals("byte")) {
                    str = "char";
                } else {
                    String str3 = "double";
                    if (str2.equals("java.lang.Double") || str2.equals("double")) {
                        str = str3;
                    } else {
                        str3 = "float";
                        if (str2.equals("java.lang.Float") || str2.equals("float")) {
                            str = str3;
                        } else if (str2.equals("java.lang.Long") || str2.equals("long")) {
                            str = "int64";
                        } else {
                            str3 = "short";
                            if (str2.equals("java.lang.Short") || str2.equals("short")) {
                                str = str3;
                            } else {
                                if (str2.equals("java.lang.Character")) {
                                    throw new IllegalArgumentException("can not support java.lang.Character");
                                }
                                if (str2.equals("java.lang.String")) {
                                    str = "string";
                                } else if (str2.equals("java.util.List")) {
                                    str = "list";
                                } else if (!str2.equals("java.util.Map")) {
                                    str = str2;
                                }
                            }
                        }
                    }
                }
                arrayList.set(i6, str);
                i6++;
            } else {
                Collections.reverse(arrayList);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    String str4 = arrayList.get(i7);
                    if (str4.equals("list")) {
                        int i8 = i7 - 1;
                        arrayList.set(i8, "<" + arrayList.get(i8));
                        arrayList.set(0, arrayList.get(0) + ">");
                    } else if (str4.equals("map")) {
                        int i9 = i7 - 1;
                        arrayList.set(i9, "<" + arrayList.get(i9) + ",");
                        arrayList.set(0, arrayList.get(0) + ">");
                    } else if (str4.equals("Array")) {
                        int i10 = i7 - 1;
                        arrayList.set(i10, "<" + arrayList.get(i10));
                        arrayList.set(0, arrayList.get(0) + ">");
                    }
                }
                Collections.reverse(arrayList);
                int size = arrayList.size();
                while (i3 < size) {
                    String str5 = arrayList.get(i3);
                    i3++;
                    stringBuffer.append(str5);
                }
                return stringBuffer.toString();
            }
        }
    }

    public static boolean b(Context context, String str) {
        w.c("[Util] try to unlock file:%s (pid=%d | tid=%d)", str, Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        try {
            File file = new File(context.getFilesDir() + File.separator + str);
            if (!file.exists()) {
                return true;
            }
            if (!file.delete()) {
                return false;
            }
            w.c("[Util] successfully unlocked file:%s (pid=%d | tid=%d)", str, Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
            return true;
        } catch (Throwable th) {
            w.a(th);
            return false;
        }
    }

    public <T> void a(String str, T t6) {
        if (str == null) {
            throw new IllegalArgumentException("put key can not is null");
        }
        if (t6 != null) {
            if (!(t6 instanceof Set)) {
                i iVar = new i();
                iVar.a(this.f6617b);
                iVar.a(t6, 0);
                byte[] bArrA = k.a(iVar.a());
                HashMap<String, byte[]> map = new HashMap<>(1);
                ArrayList<String> arrayList = new ArrayList<>(1);
                a(arrayList, t6);
                map.put(a(arrayList), bArrA);
                this.f6619d.remove(str);
                this.f6616a.put(str, map);
                return;
            }
            throw new IllegalArgumentException("can not support Set");
        }
        throw new IllegalArgumentException("put value can not is null");
    }

    public static String a(Date date) {
        if (date == null) {
            return null;
        }
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(date);
        } catch (Exception unused) {
            return new Date().toString();
        }
    }

    public static ax a(List<UserInfoBean> list, int i3) {
        com.tencent.bugly.crashreport.common.info.a aVarA;
        if (list == null || list.size() == 0 || (aVarA = com.tencent.bugly.crashreport.common.info.a.a()) == null) {
            return null;
        }
        aVarA.s();
        ax axVar = new ax();
        axVar.f6739b = aVarA.f6405d;
        axVar.f6740c = aVarA.g();
        ArrayList<aw> arrayList = new ArrayList<>();
        Iterator<UserInfoBean> it = list.iterator();
        while (it.hasNext()) {
            aw awVarA = a(it.next());
            if (awVarA != null) {
                arrayList.add(awVarA);
            }
        }
        axVar.f6741d = arrayList;
        HashMap map = new HashMap();
        axVar.f6742e = map;
        map.put("A7", aVarA.f6406e);
        axVar.f6742e.put("A6", aVarA.r());
        axVar.f6742e.put("A5", aVarA.q());
        Map<String, String> map2 = axVar.f6742e;
        StringBuilder sb = new StringBuilder();
        sb.append(aVarA.o());
        map2.put("A2", sb.toString());
        Map<String, String> map3 = axVar.f6742e;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(aVarA.o());
        map3.put("A1", sb2.toString());
        axVar.f6742e.put("A24", aVarA.f6407g);
        Map<String, String> map4 = axVar.f6742e;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(aVarA.p());
        map4.put("A17", sb3.toString());
        axVar.f6742e.put("A15", aVarA.v());
        Map<String, String> map5 = axVar.f6742e;
        StringBuilder sb4 = new StringBuilder();
        sb4.append(aVarA.w());
        map5.put("A13", sb4.toString());
        axVar.f6742e.put("F08", aVarA.f6420u);
        axVar.f6742e.put("F09", aVarA.f6421v);
        Map<String, String> mapC = aVarA.C();
        if (mapC != null && mapC.size() > 0) {
            for (Map.Entry<String, String> entry : mapC.entrySet()) {
                axVar.f6742e.put("C04_" + entry.getKey(), entry.getValue());
            }
        }
        if (i3 == 1) {
            axVar.f6738a = (byte) 1;
            return axVar;
        }
        if (i3 != 2) {
            w.e("unknown up type %d ", Integer.valueOf(i3));
            return null;
        }
        axVar.f6738a = (byte) 2;
        return axVar;
    }

    public static byte[] a(byte[] bArr, int i3, String str) {
        am akVar;
        if (bArr == null || i3 == -1) {
            return bArr;
        }
        try {
            if (i3 == 1) {
                akVar = new al();
            } else {
                akVar = i3 == 3 ? new ak() : null;
            }
            if (akVar == null) {
                return null;
            }
            akVar.a(str);
            return akVar.a(bArr);
        } catch (Throwable th) {
            if (!w.a(th)) {
                th.printStackTrace();
            }
            w.d("encrytype %d %s", Integer.valueOf(i3), str);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0056 A[Catch: all -> 0x0060, LOOP:0: B:20:0x0056->B:22:0x005c, LOOP_START, TryCatch #0 {all -> 0x0060, blocks: (B:18:0x0045, B:20:0x0056, B:22:0x005c, B:25:0x0062, B:27:0x0068, B:28:0x006c), top: B:70:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x005c A[Catch: all -> 0x0060, LOOP:0: B:20:0x0056->B:22:0x005c, LOOP_END, TryCatch #0 {all -> 0x0060, blocks: (B:18:0x0045, B:20:0x0056, B:22:0x005c, B:25:0x0062, B:27:0x0068, B:28:0x006c), top: B:70:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0068 A[Catch: all -> 0x0060, LOOP:1: B:25:0x0062->B:27:0x0068, LOOP_END, TryCatch #0 {all -> 0x0060, blocks: (B:18:0x0045, B:20:0x0056, B:22:0x005c, B:25:0x0062, B:27:0x0068, B:28:0x006c), top: B:70:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0062 A[EDGE_INSN: B:90:0x0062->B:92:? BREAK  A[LOOP:0: B:20:0x0056->B:22:0x005c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x006c A[EDGE_INSN: B:91:0x006c->B:28:0x006c BREAK  A[LOOP:1: B:25:0x0062->B:27:0x0068], SYNTHETIC] */
    public static byte[] a(File file, String str) {
        FileInputStream fileInputStream;
        ZipOutputStream zipOutputStream;
        String name;
        ByteArrayInputStream byteArrayInputStream;
        byte[] bArr;
        int i3;
        int i6;
        w.c("rqdp{  ZF start}", new Object[0]);
        if (file == null) {
            name = "buglyCacheLog.txt";
            fileInputStream = null;
            byteArrayInputStream = new ByteArrayInputStream(str.getBytes("UTF-8"));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            zipOutputStream = new ZipOutputStream(byteArrayOutputStream);
            zipOutputStream.setMethod(8);
            zipOutputStream.putNextEntry(new ZipEntry(name));
            bArr = new byte[1024];
            if (fileInputStream != null) {
                while (true) {
                    i6 = fileInputStream.read(bArr);
                    if (i6 > 0) {
                        break;
                        break;
                    }
                    zipOutputStream.write(bArr, 0, i6);
                }
            }
            while (true) {
                i3 = byteArrayInputStream.read(bArr);
                if (i3 > 0) {
                    break;
                    break;
                }
                zipOutputStream.write(bArr, 0, i3);
            }
            zipOutputStream.closeEntry();
            zipOutputStream.flush();
            zipOutputStream.finish();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            zipOutputStream.close();
            w.c("rqdp{  ZF end}", new Object[0]);
            return byteArray;
        }
        try {
            if (file.exists() && file.canRead()) {
                fileInputStream = new FileInputStream(file);
                try {
                    name = file.getName();
                } catch (Throwable th) {
                    th = th;
                    zipOutputStream = null;
                }
            } else {
                name = "buglyCacheLog.txt";
                fileInputStream = null;
            }
            byteArrayInputStream = new ByteArrayInputStream(str.getBytes("UTF-8"));
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            zipOutputStream = new ZipOutputStream(byteArrayOutputStream2);
            try {
                zipOutputStream.setMethod(8);
                zipOutputStream.putNextEntry(new ZipEntry(name));
                bArr = new byte[1024];
                if (fileInputStream != null) {
                    while (true) {
                        i6 = fileInputStream.read(bArr);
                        if (i6 > 0) {
                            break;
                        }
                        zipOutputStream.write(bArr, 0, i6);
                    }
                }
                while (true) {
                    i3 = byteArrayInputStream.read(bArr);
                    if (i3 > 0) {
                        break;
                    }
                    zipOutputStream.write(bArr, 0, i3);
                }
                zipOutputStream.closeEntry();
                zipOutputStream.flush();
                zipOutputStream.finish();
                byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e7) {
                        e7.printStackTrace();
                    }
                }
                try {
                    zipOutputStream.close();
                } catch (IOException e8) {
                    e8.printStackTrace();
                }
                w.c("rqdp{  ZF end}", new Object[0]);
                return byteArray2;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
            zipOutputStream = null;
        }
        try {
            if (!w.a(th)) {
                th.printStackTrace();
            }
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException e9) {
                    e9.printStackTrace();
                }
            }
            if (zipOutputStream != null) {
                try {
                    zipOutputStream.close();
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            }
            w.c("rqdp{  ZF end}", new Object[0]);
            return null;
        } catch (Throwable th4) {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            }
            if (zipOutputStream != null) {
                try {
                    zipOutputStream.close();
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
            }
            w.c("rqdp{  ZF end}", new Object[0]);
            throw th4;
        }
    }

    public static <T extends j> T a(byte[] bArr, Class<T> cls) {
        if (bArr != null && bArr.length > 0) {
            try {
                T tNewInstance = cls.newInstance();
                h hVar = new h(bArr);
                hVar.a("utf-8");
                tNewInstance.a(hVar);
                return tNewInstance;
            } catch (Throwable th) {
                if (!w.b(th)) {
                    th.printStackTrace();
                }
            }
        }
        return null;
    }

    public static as a(Context context, int i3, byte[] bArr) {
        com.tencent.bugly.crashreport.common.info.a aVarA = com.tencent.bugly.crashreport.common.info.a.a();
        StrategyBean strategyBeanC = com.tencent.bugly.crashreport.common.strategy.a.a().c();
        if (aVarA != null && strategyBeanC != null) {
            try {
                as asVar = new as();
                synchronized (aVarA) {
                    try {
                        asVar.f6683a = 1;
                        asVar.f6684b = aVarA.e();
                        asVar.f6685c = aVarA.f6404c;
                        asVar.f6686d = aVarA.f6409i;
                        asVar.f6687e = aVarA.f6410j;
                        asVar.f = "2.2.0";
                        asVar.f6688g = i3;
                        if (bArr == null) {
                            bArr = "".getBytes();
                        }
                        asVar.f6689h = bArr;
                        asVar.f6690i = aVarA.f;
                        asVar.f6691j = aVarA.f6407g;
                        asVar.f6692k = new HashMap();
                        asVar.f6693l = aVarA.d();
                        asVar.m = strategyBeanC.m;
                        asVar.f6695o = aVarA.g();
                        asVar.f6696p = com.tencent.bugly.crashreport.common.info.b.e(context);
                        asVar.f6697q = System.currentTimeMillis();
                        asVar.f6698r = aVarA.j();
                        asVar.f6699s = aVarA.i();
                        asVar.f6700t = aVarA.l();
                        asVar.f6701u = aVarA.k();
                        asVar.f6702v = aVarA.m();
                        asVar.f6703w = asVar.f6696p;
                        asVar.f6694n = "com.tencent.bugly";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Map<String, String> map = asVar.f6692k;
                StringBuilder sb = new StringBuilder();
                sb.append(aVarA.f6424y);
                map.put("F11", sb.toString());
                Map<String, String> map2 = asVar.f6692k;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(aVarA.f6423x);
                map2.put("F12", sb2.toString());
                asVar.f6692k.put("G1", aVarA.t());
                asVar.f6692k.put("G2", aVarA.I());
                asVar.f6692k.put("G3", aVarA.J());
                asVar.f6692k.put("G4", aVarA.K());
                asVar.f6692k.put("G5", aVarA.L());
                asVar.f6692k.put("G6", aVarA.M());
                asVar.f6692k.put("G7", Long.toString(aVarA.N()));
                return asVar;
            } catch (Throwable th2) {
                if (!w.b(th2)) {
                    th2.printStackTrace();
                }
                return null;
            }
        }
        w.e("illigle access to create req pkg!", new Object[0]);
        return null;
    }

    public static byte[] a(byte[] bArr, int i3) {
        if (bArr == null) {
            return bArr;
        }
        w.c("rqdp{  zp:} %s rqdp{  len:} %s", 2, Integer.valueOf(bArr.length));
        try {
            ah ahVarA = ag.a(2);
            if (ahVarA == null) {
                return null;
            }
            return ahVarA.a(bArr);
        } catch (Throwable th) {
            if (!w.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    private void a(ArrayList<String> arrayList, Object obj) {
        if (obj.getClass().isArray()) {
            if (obj.getClass().getComponentType().toString().equals("byte")) {
                if (Array.getLength(obj) > 0) {
                    arrayList.add("java.util.List");
                    a(arrayList, Array.get(obj, 0));
                    return;
                } else {
                    arrayList.add("Array");
                    arrayList.add("?");
                    return;
                }
            }
            throw new IllegalArgumentException("only byte[] is supported");
        }
        if (!(obj instanceof Array)) {
            if (obj instanceof List) {
                arrayList.add("java.util.List");
                List list = (List) obj;
                if (list.size() > 0) {
                    a(arrayList, list.get(0));
                    return;
                } else {
                    arrayList.add("?");
                    return;
                }
            }
            if (obj instanceof Map) {
                arrayList.add("java.util.Map");
                Map map = (Map) obj;
                if (map.size() > 0) {
                    Object next = map.keySet().iterator().next();
                    Object obj2 = map.get(next);
                    arrayList.add(next.getClass().getName());
                    a(arrayList, obj2);
                    return;
                }
                arrayList.add("?");
                arrayList.add("?");
                return;
            }
            arrayList.add(obj.getClass().getName());
            return;
        }
        throw new IllegalArgumentException("can not support Array, please use List");
    }

    public static byte[] a(byte[] bArr, int i3, int i6, String str) {
        try {
            return b(a(bArr, 1, str), 2);
        } catch (Exception e7) {
            if (w.a(e7)) {
                return null;
            }
            e7.printStackTrace();
            return null;
        }
    }

    public static byte[] a(as asVar) {
        try {
            d dVar = new d();
            dVar.d();
            dVar.a("utf-8");
            dVar.b(1);
            dVar.b("RqdServer");
            dVar.c("sync");
            dVar.a("detail", asVar);
            return dVar.a();
        } catch (Throwable th) {
            if (w.b(th)) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }

    public static at a(byte[] bArr, boolean z4) {
        byte[] bArr2;
        if (bArr != null) {
            try {
                d dVar = new d();
                dVar.d();
                dVar.a("utf-8");
                dVar.a(bArr);
                Object objB = dVar.b("detail", new at());
                at atVar = at.class.isInstance(objB) ? (at) at.class.cast(objB) : null;
                if (!z4 && atVar != null && (bArr2 = atVar.f6709c) != null && bArr2.length > 0) {
                    w.c("resp buf %d", Integer.valueOf(bArr2.length));
                    byte[] bArrA = a(atVar.f6709c, 2, 1, StrategyBean.f6428a);
                    atVar.f6709c = bArrA;
                    if (bArrA == null) {
                        w.e("resp sbuffer error!", new Object[0]);
                        return null;
                    }
                }
                return atVar;
            } catch (Throwable th) {
                if (!w.b(th)) {
                    th.printStackTrace();
                }
            }
        }
        return null;
    }

    public byte[] a() {
        i iVar = new i(0);
        iVar.a(this.f6617b);
        iVar.a((Map) this.f6616a, 0);
        return k.a(iVar.a());
    }

    public void a(byte[] bArr) {
        this.f6618c.a(bArr);
        this.f6618c.a(this.f6617b);
        HashMap map = new HashMap(1);
        HashMap map2 = new HashMap(1);
        map2.put("", new byte[0]);
        map.put("", map2);
        this.f6616a = this.f6618c.a((Map) map, 0, false);
    }

    public static byte[] a(j jVar) {
        try {
            i iVar = new i();
            iVar.a("utf-8");
            jVar.a(iVar);
            return iVar.b();
        } catch (Throwable th) {
            if (w.b(th)) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }

    public static boolean a(File file, File file2, int i3) {
        ZipOutputStream zipOutputStream;
        w.c("rqdp{  ZF start}", new Object[0]);
        if (file != null && file2 != null && !file.equals(file2)) {
            if (file.exists() && file.canRead()) {
                try {
                    if (file2.getParentFile() != null && !file2.getParentFile().exists()) {
                        file2.getParentFile().mkdirs();
                    }
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                } catch (Throwable th) {
                    if (!w.a(th)) {
                        th.printStackTrace();
                    }
                }
                if (!file2.exists() || !file2.canRead()) {
                    return false;
                }
                FileInputStream fileInputStream = null;
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(file);
                    try {
                        zipOutputStream = new ZipOutputStream(new FileOutputStream(file2));
                        try {
                            zipOutputStream.setMethod(8);
                            zipOutputStream.putNextEntry(new ZipEntry(file.getName()));
                            byte[] bArr = new byte[BluetoothConstant.FAST_BOND_LIMIT_TIME];
                            while (true) {
                                int i6 = fileInputStream2.read(bArr);
                                if (i6 <= 0) {
                                    break;
                                }
                                zipOutputStream.write(bArr, 0, i6);
                            }
                            zipOutputStream.flush();
                            zipOutputStream.closeEntry();
                            try {
                                fileInputStream2.close();
                            } catch (IOException e7) {
                                e7.printStackTrace();
                            }
                            try {
                                zipOutputStream.close();
                            } catch (IOException e8) {
                                e8.printStackTrace();
                            }
                            w.c("rqdp{  ZF end}", new Object[0]);
                            return true;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = fileInputStream2;
                            try {
                                if (!w.a(th)) {
                                    th.printStackTrace();
                                }
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException e9) {
                                        e9.printStackTrace();
                                    }
                                }
                                if (zipOutputStream != null) {
                                    try {
                                        zipOutputStream.close();
                                    } catch (IOException e10) {
                                        e10.printStackTrace();
                                    }
                                }
                                w.c("rqdp{  ZF end}", new Object[0]);
                                return false;
                            } catch (Throwable th3) {
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException e11) {
                                        e11.printStackTrace();
                                    }
                                }
                                if (zipOutputStream != null) {
                                    try {
                                        zipOutputStream.close();
                                    } catch (IOException e12) {
                                        e12.printStackTrace();
                                    }
                                }
                                w.c("rqdp{  ZF end}", new Object[0]);
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        zipOutputStream = null;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    zipOutputStream = null;
                }
            } else {
                w.d("rqdp{  !sFile.exists() || !sFile.canRead(),pls check ,return!}", new Object[0]);
                return false;
            }
        } else {
            w.d("rqdp{  err ZF 1R!}", new Object[0]);
            return false;
        }
    }

    public static ArrayList<String> a(Context context, String[] strArr) {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        ArrayList<String> arrayList = new ArrayList<>();
        if (com.tencent.bugly.crashreport.common.info.a.a(context).F()) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            arrayList2.add(new String("unknown(low memory)"));
            return arrayList2;
        }
        try {
            Process processExec = Runtime.getRuntime().exec(strArr);
            bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    arrayList.add(line);
                } catch (Throwable th) {
                    th = th;
                    bufferedReader2 = null;
                }
                try {
                    if (!w.a(th)) {
                        th.printStackTrace();
                    }
                    return null;
                } finally {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e7) {
                            e7.printStackTrace();
                        }
                    }
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (IOException e8) {
                            e8.printStackTrace();
                        }
                    }
                }
            }
            bufferedReader2 = new BufferedReader(new InputStreamReader(processExec.getErrorStream()));
            while (true) {
                try {
                    String line2 = bufferedReader2.readLine();
                    if (line2 != null) {
                        arrayList.add(line2);
                    } else {
                        try {
                            break;
                        } catch (IOException e9) {
                            e9.printStackTrace();
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            bufferedReader.close();
            try {
                bufferedReader2.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
            bufferedReader2 = null;
        }
    }

    public static String a(Context context, String str) {
        if (str == null || str.trim().equals("")) {
            return "";
        }
        ArrayList<String> arrayListA = a(context, new String[]{"/system/bin/sh", "-c", "getprop ".concat(str)});
        if (arrayListA != null && arrayListA.size() > 0) {
            return arrayListA.get(0);
        }
        return "fail";
    }

    public static byte[] a(long j2) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(j2);
            return sb.toString().getBytes("utf-8");
        } catch (UnsupportedEncodingException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public static Object a(String str, String str2, Object obj, Class<?>[] clsArr, Object[] objArr) {
        try {
            Method declaredMethod = Class.forName(str).getDeclaredMethod(str2, clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(null, objArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void a(Parcel parcel, Map<String, PlugInBean> map) {
        if (map != null && map.size() > 0) {
            int size = map.size();
            ArrayList arrayList = new ArrayList(size);
            ArrayList arrayList2 = new ArrayList(size);
            for (Map.Entry<String, PlugInBean> entry : map.entrySet()) {
                arrayList.add(entry.getKey());
                arrayList2.add(entry.getValue());
            }
            Bundle bundle = new Bundle();
            bundle.putInt("pluginNum", arrayList.size());
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                bundle.putString(a3.n.e(i3, "pluginKey"), (String) arrayList.get(i3));
            }
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                bundle.putString(a3.n.f(i6, "pluginVal", "plugInId"), ((PlugInBean) arrayList2.get(i6)).f6399a);
                bundle.putString("pluginVal" + i6 + "plugInUUID", ((PlugInBean) arrayList2.get(i6)).f6401c);
                bundle.putString("pluginVal" + i6 + "plugInVersion", ((PlugInBean) arrayList2.get(i6)).f6400b);
            }
            parcel.writeBundle(bundle);
            return;
        }
        parcel.writeBundle(null);
    }

    public static Map<String, PlugInBean> a(Parcel parcel) {
        Bundle bundle = parcel.readBundle();
        if (bundle == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int iIntValue = ((Integer) bundle.get("pluginNum")).intValue();
        for (int i3 = 0; i3 < iIntValue; i3++) {
            arrayList.add(bundle.getString("pluginKey" + i3));
        }
        for (int i6 = 0; i6 < iIntValue; i6++) {
            arrayList2.add(new PlugInBean(bundle.getString("pluginVal" + i6 + "plugInId"), bundle.getString("pluginVal" + i6 + "plugInVersion"), bundle.getString("pluginVal" + i6 + "plugInUUID")));
        }
        if (arrayList.size() == arrayList2.size()) {
            HashMap map = new HashMap(arrayList.size());
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                map.put(arrayList.get(i7), PlugInBean.class.cast(arrayList2.get(i7)));
            }
            return map;
        }
        w.e("map plugin parcel error!", new Object[0]);
        return null;
    }

    public static <T> T a(byte[] bArr, Parcelable.Creator<T> creator) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        try {
            T tCreateFromParcel = creator.createFromParcel(parcelObtain);
            parcelObtain.recycle();
            return tCreateFromParcel;
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                return null;
            } finally {
                parcelObtain.recycle();
            }
        }
    }

    public static String a(Context context, int i3, String str) {
        String[] strArr;
        Process processExec = null;
        if (!AppInfo.a(context, "android.permission.READ_LOGS")) {
            w.d("no read_log permission!", new Object[0]);
            return null;
        }
        if (str == null) {
            strArr = new String[]{JL_Log.f6017a, "-d", "-v", "threadtime"};
        } else {
            strArr = new String[]{JL_Log.f6017a, "-d", "-v", "threadtime", "-s", str};
        }
        StringBuilder sb = new StringBuilder();
        try {
            processExec = Runtime.getRuntime().exec(strArr);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
                sb.append("\n");
                if (i3 > 0 && sb.length() > i3) {
                    sb.delete(0, sb.length() - i3);
                }
            }
            String string = sb.toString();
            try {
                processExec.getOutputStream().close();
            } catch (IOException e7) {
                e7.printStackTrace();
            }
            try {
                processExec.getInputStream().close();
            } catch (IOException e8) {
                e8.printStackTrace();
            }
            try {
                processExec.getErrorStream().close();
            } catch (IOException e9) {
                e9.printStackTrace();
            }
            return string;
        } catch (Throwable th) {
            try {
                if (!w.a(th)) {
                    th.printStackTrace();
                }
                sb.append("\n[error:" + th.toString() + "]");
                return sb.toString();
            } finally {
                if (processExec != null) {
                    try {
                        processExec.getOutputStream().close();
                    } catch (IOException e10) {
                        e10.printStackTrace();
                    }
                    try {
                        processExec.getInputStream().close();
                    } catch (IOException e11) {
                        e11.printStackTrace();
                    }
                    try {
                        processExec.getErrorStream().close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                }
            }
        }
    }

    public static Map<String, String> a(int i3, boolean z4) {
        HashMap map = new HashMap(12);
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        if (allStackTraces == null) {
            return null;
        }
        Thread.currentThread().getId();
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<Thread, StackTraceElement[]> entry : allStackTraces.entrySet()) {
            sb.setLength(0);
            if (entry.getValue() != null && entry.getValue().length != 0) {
                for (StackTraceElement stackTraceElement : entry.getValue()) {
                    if (i3 > 0 && sb.length() >= i3) {
                        sb.append("\n[Stack over limit size :" + i3 + " , has been cutted !]");
                        break;
                    }
                    sb.append(stackTraceElement.toString());
                    sb.append("\n");
                }
                map.put(entry.getKey().getName() + "(" + entry.getKey().getId() + ")", sb.toString());
            }
        }
        return map;
    }

    public static synchronized byte[] a(int i3) {
        DataInputStream dataInputStream;
        InputStream inputStream = null;
        try {
            try {
                try {
                    byte[] bArr = new byte[16];
                    dataInputStream = new DataInputStream(new FileInputStream(new File("/dev/urandom")));
                    try {
                        dataInputStream.readFully(bArr);
                        dataInputStream.close();
                        return bArr;
                    } catch (Exception e7) {
                        e = e7;
                        w.e("Failed to read from /dev/urandom : %s", e);
                        if (dataInputStream != null) {
                            dataInputStream.close();
                        }
                        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
                        keyGenerator.init(128, new SecureRandom());
                        return keyGenerator.generateKey().getEncoded();
                    }
                } catch (Exception e8) {
                    if (!w.b(e8)) {
                        e8.printStackTrace();
                    }
                    return null;
                }
            } catch (Exception e9) {
                e = e9;
                dataInputStream = null;
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    inputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static byte[] a(int i3, byte[] bArr, byte[] bArr2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(i3, secretKeySpec, new IvParameterSpec(bArr2));
            return cipher.doFinal(bArr);
        } catch (Exception e7) {
            if (w.b(e7)) {
                return null;
            }
            e7.printStackTrace();
            return null;
        }
    }

    public static boolean a(Context context, String str, long j2) {
        w.c("[Util] try to lock file:%s (pid=%d | tid=%d)", str, Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        try {
            File file = new File(context.getFilesDir() + File.separator + str);
            if (file.exists()) {
                if (System.currentTimeMillis() - file.lastModified() < j2) {
                    return false;
                }
                w.c("[Util] lock file(%s) is expired, unlock it", str);
                b(context, str);
            }
            if (!file.createNewFile()) {
                return false;
            }
            w.c("[Util] successfully locked file:%s (pid=%d | tid=%d)", str, Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
            return true;
        } catch (Throwable th) {
            w.a(th);
            return false;
        }
    }

    public static BufferedReader a(File file) {
        if (file != null && file.exists() && file.canRead()) {
            try {
                return new BufferedReader(new InputStreamReader(new FileInputStream(file), "utf-8"));
            } catch (Throwable th) {
                w.a(th);
            }
        }
        return null;
    }

    public static BufferedReader a(String str, String str2) {
        if (str == null) {
            return null;
        }
        try {
            File file = new File(str, str2);
            if (file.exists() && file.canRead()) {
                return a(file);
            }
            return null;
        } catch (NullPointerException e7) {
            w.a(e7);
            return null;
        }
    }
}
