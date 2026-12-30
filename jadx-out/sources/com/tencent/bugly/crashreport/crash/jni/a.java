package com.tencent.bugly.crashreport.crash.jni;

import a3.n;
import android.content.Context;
import com.tencent.bugly.crashreport.common.info.AppInfo;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.crashreport.crash.c;
import com.tencent.bugly.proguard.w;
import com.tencent.bugly.proguard.x;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a implements NativeExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.tencent.bugly.crashreport.crash.b f6610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.tencent.bugly.crashreport.common.info.a f6611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.tencent.bugly.crashreport.common.strategy.a f6612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f6613e;

    public a(Context context, com.tencent.bugly.crashreport.common.info.a aVar, com.tencent.bugly.crashreport.crash.b bVar, com.tencent.bugly.crashreport.common.strategy.a aVar2, String str) {
        this.f6609a = context;
        this.f6610b = bVar;
        this.f6611c = aVar;
        this.f6612d = aVar2;
        this.f6613e = str;
    }

    @Override // com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler
    public final void handleNativeException(int i3, int i6, long j2, long j5, String str, String str2, String str3, String str4, int i7, String str5, int i8, int i9, int i10, String str6, String str7) {
        w.a("Native Crash Happen v1", new Object[0]);
        handleNativeException2(i3, i6, j2, j5, str, str2, str3, str4, i7, str5, i8, i9, i10, str6, str7, null);
    }

    @Override // com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler
    public final void handleNativeException2(int i3, int i6, long j2, long j5, String str, String str2, String str3, String str4, int i7, String str5, int i8, int i9, int i10, String str6, String str7, String[] strArr) {
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        int i11 = 0;
        w.a("Native Crash Happen v2", new Object[0]);
        try {
            this.f6612d.c();
            if (!this.f6612d.b()) {
                w.e("waiting for remote sync", new Object[0]);
                int i12 = 0;
                while (!this.f6612d.b()) {
                    try {
                        Thread.sleep(500L);
                    } catch (InterruptedException e7) {
                        e7.printStackTrace();
                    }
                    i12 += 500;
                    if (i12 >= 3000) {
                        break;
                    }
                }
            }
            long j6 = (j2 * 1000) + (j5 / 1000);
            String strA = b.a(str3);
            String strA2 = "UNKNOWN(" + i8 + ")";
            if (i7 > 0) {
                str9 = "KERNEL";
                str8 = str + "(" + str5 + ")";
            } else {
                str8 = str;
                str9 = str5;
                if (i8 > 0) {
                    strA2 = AppInfo.a(i8);
                }
            }
            if (!this.f6612d.b()) {
                w.d("no remote but still store!", new Object[0]);
            }
            if (!this.f6612d.c().f6434d && this.f6612d.b()) {
                w.e("crash report was closed by remote , will not upload to Bugly , print local for helpful!", new Object[0]);
                com.tencent.bugly.crashreport.crash.b.a("NATIVE_CRASH", com.tencent.bugly.proguard.a.b(), this.f6611c.f6405d, Thread.currentThread(), str8 + "\n" + str2 + "\n" + strA, null);
                if (str4 != null) {
                    File file = new File(str4);
                    if (file.isFile() && file.exists() && file.canWrite()) {
                        file.delete();
                        return;
                    }
                    return;
                }
                return;
            }
            if (strArr != null) {
                HashMap map = new HashMap();
                int length = strArr.length;
                while (i11 < length) {
                    String str13 = strA2;
                    String str14 = strArr[i11];
                    int i13 = length;
                    String[] strArrSplit = str14.split("=");
                    if (strArrSplit.length == 2) {
                        map.put(strArrSplit[0], strArrSplit[1]);
                    } else {
                        w.d("bad extraMsg %s", str14);
                    }
                    i11++;
                    strA2 = str13;
                    length = i13;
                }
                str10 = strA2;
                str11 = (String) map.get("ExceptionProcessName");
                str12 = (String) map.get("ExceptionThreadName");
            } else {
                str10 = strA2;
                w.c("not found extraMsg", new Object[0]);
                str11 = null;
                str12 = null;
            }
            if (str11 == null || str11.length() == 0) {
                str11 = this.f6611c.f6405d;
            } else {
                w.c("crash process name change to %s", str11);
            }
            if (str12 != null && str12.length() != 0) {
                w.c("crash thread name change to %s", str12);
                for (Thread thread : Thread.getAllStackTraces().keySet()) {
                    if (thread.getName().equals(str12)) {
                        str12 = str12 + "(" + thread.getId() + ")";
                        break;
                    }
                }
            } else {
                Thread threadCurrentThread = Thread.currentThread();
                str12 = threadCurrentThread.getName() + "(" + threadCurrentThread.getId() + ")";
            }
            String str15 = str8;
            CrashDetailBean crashDetailBeanPackageCrashDatas = packageCrashDatas(str11, str12, j6, str15, str2, strA, str9, str10, str4, str7, null, null, true);
            if (crashDetailBeanPackageCrashDatas == null) {
                w.e("pkg crash datas fail!", new Object[0]);
                return;
            }
            com.tencent.bugly.crashreport.crash.b.a("NATIVE_CRASH", com.tencent.bugly.proguard.a.b(), this.f6611c.f6405d, Thread.currentThread(), str15 + "\n" + str2 + "\n" + strA, crashDetailBeanPackageCrashDatas);
            if (!this.f6610b.a(crashDetailBeanPackageCrashDatas, i7)) {
                this.f6610b.a(crashDetailBeanPackageCrashDatas, 3000L, true);
            }
            b.b(this.f6613e);
        } catch (Throwable th) {
            if (w.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    @Override // com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler
    public final CrashDetailBean packageCrashDatas(String str, String str2, long j2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, byte[] bArr, Map<String, String> map, boolean z4) {
        int iIndexOf;
        String str10;
        int iIndexOf2;
        boolean zN = c.a().n();
        String str11 = zN ? " This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful![Bugly]" : "";
        if (zN) {
            w.e("This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful!", new Object[0]);
        }
        CrashDetailBean crashDetailBean = new CrashDetailBean();
        crashDetailBean.f6463b = 1;
        crashDetailBean.f6466e = this.f6611c.g();
        com.tencent.bugly.crashreport.common.info.a aVar = this.f6611c;
        crashDetailBean.f = aVar.f6409i;
        crashDetailBean.f6467g = aVar.v();
        crashDetailBean.m = this.f6611c.f();
        crashDetailBean.f6473n = str3;
        crashDetailBean.f6474o = str11;
        crashDetailBean.f6475p = str4;
        crashDetailBean.f6476q = str5;
        crashDetailBean.f6477r = j2;
        crashDetailBean.f6480u = com.tencent.bugly.proguard.a.c(str5.getBytes());
        crashDetailBean.f6485z = str;
        crashDetailBean.A = str2;
        crashDetailBean.H = this.f6611c.x();
        crashDetailBean.f6468h = this.f6611c.u();
        crashDetailBean.f6469i = this.f6611c.G();
        crashDetailBean.f6481v = str8;
        String strA = b.a(this.f6613e, str8);
        if (strA != null) {
            crashDetailBean.T = strA;
        }
        File file = new File(this.f6613e, "backup_record.txt");
        crashDetailBean.U = file.exists() ? file.getAbsolutePath() : null;
        crashDetailBean.I = str7;
        crashDetailBean.J = str6;
        crashDetailBean.K = str9;
        crashDetailBean.E = this.f6611c.o();
        crashDetailBean.F = this.f6611c.n();
        crashDetailBean.G = this.f6611c.p();
        if (!z4) {
            crashDetailBean.B = -1L;
            crashDetailBean.C = -1L;
            crashDetailBean.D = -1L;
            crashDetailBean.f6482w = "this crash is occurred at last process! Log is miss, when get an terrible ABRT Native Exception etc.";
            crashDetailBean.L = -1L;
            crashDetailBean.O = -1;
            crashDetailBean.P = -1;
            crashDetailBean.Q = map;
            crashDetailBean.R = null;
            crashDetailBean.f6484y = null;
            if (str == null) {
                crashDetailBean.f6485z = "unknown(record)";
            }
            if (bArr == null) {
                crashDetailBean.f6483x = "this crash is occurred at last process! Log is miss, when get an terrible ABRT Native Exception etc.".getBytes();
                return crashDetailBean;
            }
            crashDetailBean.f6483x = bArr;
            return crashDetailBean;
        }
        crashDetailBean.B = com.tencent.bugly.crashreport.common.info.b.h();
        crashDetailBean.C = com.tencent.bugly.crashreport.common.info.b.f();
        crashDetailBean.D = com.tencent.bugly.crashreport.common.info.b.j();
        crashDetailBean.f6482w = com.tencent.bugly.proguard.a.a(this.f6609a, c.f6526d, (String) null);
        crashDetailBean.f6483x = x.a(true);
        com.tencent.bugly.crashreport.common.info.a aVar2 = this.f6611c;
        crashDetailBean.L = aVar2.f6402a;
        crashDetailBean.M = aVar2.f6413n;
        crashDetailBean.O = aVar2.D();
        crashDetailBean.P = this.f6611c.E();
        crashDetailBean.Q = this.f6611c.y();
        crashDetailBean.R = this.f6611c.C();
        crashDetailBean.f6484y = com.tencent.bugly.proguard.a.a(c.f6527e, false);
        String str12 = crashDetailBean.f6476q;
        if (str12 != null && (iIndexOf = str12.indexOf("java:\n")) > 0) {
            int i3 = iIndexOf + 6;
            String str13 = crashDetailBean.f6476q;
            String strSubstring = str13.substring(i3, str13.length() - 1);
            if (strSubstring.length() > 0 && crashDetailBean.f6484y.containsKey(crashDetailBean.A) && (iIndexOf2 = (str10 = crashDetailBean.f6484y.get(crashDetailBean.A)).indexOf(strSubstring)) > 0) {
                String strSubstring2 = str10.substring(iIndexOf2);
                crashDetailBean.f6484y.put(crashDetailBean.A, strSubstring2);
                crashDetailBean.f6476q = crashDetailBean.f6476q.substring(0, i3);
                crashDetailBean.f6476q = n.m(new StringBuilder(), crashDetailBean.f6476q, strSubstring2);
            }
        }
        if (str == null) {
            crashDetailBean.f6485z = this.f6611c.f6405d;
        }
        this.f6610b.b(crashDetailBean);
        return crashDetailBean;
    }
}
