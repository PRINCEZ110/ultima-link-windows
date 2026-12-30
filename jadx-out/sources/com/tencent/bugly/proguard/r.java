package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import com.jieli.bluetooth.impl.JL_BluetoothManager;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static r f6801b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<String, String> f6802a = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f6803c;

    private r(Context context) {
        this.f6803c = context;
    }

    public static r a(Context context) {
        if (f6801b == null) {
            f6801b = new r(context);
        }
        return f6801b;
    }

    private static byte[] b(HttpURLConnection httpURLConnection) {
        BufferedInputStream bufferedInputStream;
        if (httpURLConnection == null) {
            return null;
        }
        try {
            bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i3 = bufferedInputStream.read(bArr);
                    if (i3 <= 0) {
                        byteArrayOutputStream.flush();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        try {
                            bufferedInputStream.close();
                            return byteArray;
                        } catch (Throwable th) {
                            th.printStackTrace();
                            return byteArray;
                        }
                    }
                    byteArrayOutputStream.write(bArr, 0, i3);
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    if (!w.a(th)) {
                        th.printStackTrace();
                    }
                    return null;
                } finally {
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedInputStream = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0147 A[PHI: r0 r10 r11 r12 r13 r16 r17
  0x0147: PHI (r0v18 'th' java.lang.Throwable) = (r0v17 'th' java.lang.Throwable), (r0v35 'th' java.lang.Throwable) binds: [B:90:0x0169, B:76:0x0145] A[DONT_GENERATE, DONT_INLINE]
  0x0147: PHI (r10v6 java.lang.String) = (r10v5 java.lang.String), (r10v12 java.lang.String) binds: [B:90:0x0169, B:76:0x0145] A[DONT_GENERATE, DONT_INLINE]
  0x0147: PHI (r11v7 int) = (r11v6 int), (r11v12 int) binds: [B:90:0x0169, B:76:0x0145] A[DONT_GENERATE, DONT_INLINE]
  0x0147: PHI (r12v7 boolean) = (r12v6 boolean), (r12v12 boolean) binds: [B:90:0x0169, B:76:0x0145] A[DONT_GENERATE, DONT_INLINE]
  0x0147: PHI (r13v2 int) = (r13v1 int), (r13v8 int) binds: [B:90:0x0169, B:76:0x0145] A[DONT_GENERATE, DONT_INLINE]
  0x0147: PHI (r16v5 byte[]) = (r16v4 byte[]), (r16v7 byte[]) binds: [B:90:0x0169, B:76:0x0145] A[DONT_GENERATE, DONT_INLINE]
  0x0147: PHI (r17v2 long) = (r17v1 long), (r17v8 long) binds: [B:90:0x0169, B:76:0x0145] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x015d A[Catch: all -> 0x00b9, TRY_LEAVE, TryCatch #5 {all -> 0x00b9, blocks: (B:23:0x0088, B:26:0x0092, B:31:0x00a7, B:83:0x0157, B:85:0x015d, B:29:0x00a3, B:68:0x011b, B:71:0x0139, B:53:0x00d7, B:55:0x00df, B:66:0x010b), top: B:111:0x0088 }] */
    public final byte[] a(String str, byte[] bArr, u uVar, Map<String, String> map) {
        byte[] bArr2;
        long j2;
        long length;
        byte[] bArr3 = null;
        if (str == null) {
            w.e("rqdp{  no destUrl!}", new Object[0]);
            return null;
        }
        long length2 = bArr == null ? 0L : bArr.length;
        w.c("req %s sz:%d (pid=%d | tid=%d)", str, Long.valueOf(length2), Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        String str2 = str;
        int i3 = 0;
        int i6 = 0;
        boolean z4 = false;
        while (true) {
            int i7 = i3 + 1;
            if (i3 >= 2 || i6 > 0) {
                break;
            }
            if (z4) {
                z4 = false;
            } else if (i7 > 1) {
                w.c(a3.n.e(i7, "try time "), new Object[0]);
                SystemClock.sleep(((long) new Random(System.currentTimeMillis()).nextInt(10000)) + JL_BluetoothManager.f5191i);
            }
            String strE = com.tencent.bugly.crashreport.common.info.b.e(this.f6803c);
            if (strE == null) {
                w.d("req but network not avail,so drop!", new Object[0]);
                i3 = i7;
            } else {
                uVar.a(length2);
                HttpURLConnection httpURLConnectionA = a(str2, bArr, strE, map);
                if (httpURLConnectionA != null) {
                    try {
                        try {
                            try {
                                int responseCode = httpURLConnectionA.getResponseCode();
                                bArr2 = bArr3;
                                if (responseCode == 200) {
                                    try {
                                        this.f6802a = a(httpURLConnectionA);
                                        byte[] bArrB = b(httpURLConnectionA);
                                        if (bArrB == null) {
                                            length = 0;
                                            j2 = 0;
                                        } else {
                                            j2 = 0;
                                            length = bArrB.length;
                                        }
                                        uVar.b(length);
                                        try {
                                            httpURLConnectionA.disconnect();
                                        } catch (Throwable th) {
                                            if (!w.a(th)) {
                                                th.printStackTrace();
                                            }
                                        }
                                        return bArrB;
                                    } catch (IOException e7) {
                                        e = e7;
                                        j2 = 0;
                                        if (!w.a(e)) {
                                            e.printStackTrace();
                                        }
                                        httpURLConnectionA.disconnect();
                                        i3 = i7;
                                        bArr3 = bArr2;
                                    }
                                } else {
                                    j2 = 0;
                                    try {
                                        try {
                                            if (responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307) {
                                                try {
                                                    String headerField = httpURLConnectionA.getHeaderField("Location");
                                                    if (headerField == null) {
                                                        w.e("rqdp{  redirect code:}" + responseCode + "rqdp{   Location is null! return}", new Object[0]);
                                                        try {
                                                            httpURLConnectionA.disconnect();
                                                        } catch (Throwable th2) {
                                                            if (!w.a(th2)) {
                                                                th2.printStackTrace();
                                                            }
                                                        }
                                                        return bArr2;
                                                    }
                                                    i6++;
                                                    try {
                                                        w.c("redirect code: %d ,to:%s", Integer.valueOf(responseCode), headerField);
                                                        str2 = headerField;
                                                        i7 = 0;
                                                        z4 = true;
                                                    } catch (IOException e8) {
                                                        e = e8;
                                                        str2 = headerField;
                                                        i7 = 0;
                                                        z4 = true;
                                                        if (!w.a(e)) {
                                                            e.printStackTrace();
                                                        }
                                                        httpURLConnectionA.disconnect();
                                                    }
                                                } catch (IOException e9) {
                                                    e = e9;
                                                }
                                                z4 = true;
                                                if (!w.a(e)) {
                                                    e.printStackTrace();
                                                }
                                                httpURLConnectionA.disconnect();
                                                i3 = i7;
                                            }
                                            httpURLConnectionA.disconnect();
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (!w.a(th)) {
                                                th.printStackTrace();
                                            }
                                        }
                                        w.d("response code " + responseCode, new Object[0]);
                                        long contentLength = (long) httpURLConnectionA.getContentLength();
                                        if (contentLength < 0) {
                                            contentLength = 0;
                                        }
                                        uVar.b(contentLength);
                                    } catch (IOException e10) {
                                        e = e10;
                                        if (!w.a(e)) {
                                            e.printStackTrace();
                                        }
                                        httpURLConnectionA.disconnect();
                                    }
                                    i3 = i7;
                                }
                                e = e10;
                            } catch (IOException e11) {
                                e = e11;
                                bArr2 = bArr3;
                            }
                            i3 = i7;
                        } catch (Throwable th4) {
                            try {
                                httpURLConnectionA.disconnect();
                                throw th4;
                            } catch (Throwable th5) {
                                if (!w.a(th5)) {
                                    th5.printStackTrace();
                                    throw th4;
                                }
                                throw th4;
                            }
                        }
                        httpURLConnectionA.disconnect();
                    } catch (Throwable th6) {
                        th = th6;
                        if (!w.a(th)) {
                            th.printStackTrace();
                        }
                    }
                    if (!w.a(e)) {
                        e.printStackTrace();
                    }
                } else {
                    bArr2 = bArr3;
                    w.c("Failed to execute post.", new Object[0]);
                    uVar.b(0L);
                    i3 = i7;
                }
                bArr3 = bArr2;
            }
        }
        return bArr3;
    }

    private static Map<String, String> a(HttpURLConnection httpURLConnection) {
        HashMap map = new HashMap();
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        if (headerFields == null || headerFields.size() == 0) {
            return null;
        }
        for (String str : headerFields.keySet()) {
            List<String> list = headerFields.get(str);
            if (list.size() > 0) {
                map.put(str, list.get(0));
            }
        }
        return map;
    }

    private HttpURLConnection a(String str, byte[] bArr, String str2, Map<String, String> map) {
        if (str == null) {
            w.e("destUrl is null.", new Object[0]);
            return null;
        }
        HttpURLConnection httpURLConnectionA = a(str2, str);
        if (httpURLConnectionA == null) {
            w.e("Failed to get HttpURLConnection object.", new Object[0]);
            return null;
        }
        try {
            httpURLConnectionA.setRequestProperty("wup_version", "3.0");
            if (map != null && map.size() > 0) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    httpURLConnectionA.setRequestProperty(entry.getKey(), URLEncoder.encode(entry.getValue(), "utf-8"));
                }
            }
            httpURLConnectionA.setRequestProperty("A37", URLEncoder.encode(str2, "utf-8"));
            httpURLConnectionA.setRequestProperty("A38", URLEncoder.encode(com.tencent.bugly.crashreport.common.info.b.e(this.f6803c), "utf-8"));
            httpURLConnectionA.connect();
            OutputStream outputStream = httpURLConnectionA.getOutputStream();
            if (bArr == null) {
                outputStream.write(0);
                return httpURLConnectionA;
            }
            outputStream.write(bArr);
            return httpURLConnectionA;
        } catch (Throwable th) {
            if (!w.a(th)) {
                th.printStackTrace();
            }
            w.e("Failed to upload crash, please check your network.", new Object[0]);
            return null;
        }
    }

    private static HttpURLConnection a(String str, String str2) {
        HttpURLConnection httpURLConnection;
        try {
            URL url = new URL(str2);
            if (str != null && str.toLowerCase(Locale.US).contains("wap")) {
                httpURLConnection = (HttpURLConnection) url.openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(System.getProperty("http.proxyHost"), Integer.parseInt(System.getProperty("http.proxyPort")))));
            } else {
                httpURLConnection = (HttpURLConnection) url.openConnection();
            }
            httpURLConnection.setConnectTimeout(30000);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setInstanceFollowRedirects(false);
            return httpURLConnection;
        } catch (Throwable th) {
            if (w.a(th)) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }
}
