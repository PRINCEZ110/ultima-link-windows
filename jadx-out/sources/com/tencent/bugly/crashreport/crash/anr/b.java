package com.tencent.bugly.crashreport.crash.anr;

import android.app.ActivityManager;
import android.content.Context;
import android.os.FileObserver;
import android.os.Process;
import com.jieli.bluetooth.impl.JL_BluetoothManager;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.crashreport.crash.c;
import com.tencent.bugly.proguard.v;
import com.tencent.bugly.proguard.w;
import com.tencent.bugly.proguard.x;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f6507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.tencent.bugly.crashreport.common.info.a f6508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v f6509e;
    private final com.tencent.bugly.crashreport.common.strategy.a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f6510g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.tencent.bugly.crashreport.crash.b f6511h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private FileObserver f6512i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AtomicInteger f6505a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f6506b = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f6513j = true;

    public b(Context context, com.tencent.bugly.crashreport.common.strategy.a aVar, com.tencent.bugly.crashreport.common.info.a aVar2, v vVar, com.tencent.bugly.crashreport.crash.b bVar) {
        Context applicationContext;
        this.f6507c = (context == null || (applicationContext = context.getApplicationContext()) == null) ? context : applicationContext;
        this.f6510g = context.getDir("bugly", 0).getAbsolutePath();
        this.f6508d = aVar2;
        this.f6509e = vVar;
        this.f = aVar;
        this.f6511h = bVar;
    }

    private static ActivityManager.ProcessErrorStateInfo a(Context context, long j2) {
        w.c("to find!", new Object[0]);
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        int i3 = 0;
        while (true) {
            w.c("waiting!", new Object[0]);
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
            if (processesInErrorState != null) {
                for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                    if (processErrorStateInfo.condition == 2) {
                        w.c("found!", new Object[0]);
                        return processErrorStateInfo;
                    }
                }
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException e7) {
                e7.printStackTrace();
            }
            int i6 = i3 + 1;
            if (i3 >= 20) {
                w.c("end!", new Object[0]);
                return null;
            }
            i3 = i6;
        }
    }

    private synchronized void b(boolean z4) {
        try {
            if (z4) {
                c();
            } else {
                d();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void c() {
        if (e()) {
            w.d("start when started!", new Object[0]);
            return;
        }
        FileObserver fileObserver = new FileObserver("/data/anr/", 8) { // from class: com.tencent.bugly.crashreport.crash.anr.b.1
            @Override // android.os.FileObserver
            public final void onEvent(int i3, String str) throws Throwable {
                if (str == null) {
                    return;
                }
                String strConcat = "/data/anr/".concat(str);
                if (strConcat.contains("trace")) {
                    b.this.a(strConcat);
                } else {
                    w.d("not anr file %s", strConcat);
                }
            }
        };
        this.f6512i = fileObserver;
        try {
            fileObserver.startWatching();
            w.a("start anr monitor!", new Object[0]);
            this.f6509e.b(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.anr.b.2
                @Override // java.lang.Runnable
                public final void run() {
                    b.this.b();
                }
            });
        } catch (Throwable th) {
            this.f6512i = null;
            w.d("start anr monitor failed!", new Object[0]);
            if (w.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    private synchronized void d() {
        if (!e()) {
            w.d("close when closed!", new Object[0]);
            return;
        }
        try {
            this.f6512i.stopWatching();
            this.f6512i = null;
            w.d("close anr monitor!", new Object[0]);
        } catch (Throwable th) {
            w.d("stop anr monitor failed!", new Object[0]);
            if (w.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    private synchronized boolean e() {
        return this.f6512i != null;
    }

    private synchronized boolean f() {
        return this.f6513j;
    }

    public final void b() {
        File[] fileArrListFiles;
        long jC = com.tencent.bugly.proguard.a.c() - c.f;
        File file = new File(this.f6510g);
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
            return;
        }
        int i3 = 0;
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            if (name.startsWith("bugly_trace_")) {
                try {
                    int iIndexOf = name.indexOf(".txt");
                    if (iIndexOf <= 0 || Long.parseLong(name.substring(12, iIndexOf)) < jC) {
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

    private CrashDetailBean a(a aVar) {
        CrashDetailBean crashDetailBean = new CrashDetailBean();
        try {
            crashDetailBean.B = com.tencent.bugly.crashreport.common.info.b.h();
            crashDetailBean.C = com.tencent.bugly.crashreport.common.info.b.f();
            crashDetailBean.D = com.tencent.bugly.crashreport.common.info.b.j();
            crashDetailBean.E = this.f6508d.o();
            crashDetailBean.F = this.f6508d.n();
            crashDetailBean.G = this.f6508d.p();
            crashDetailBean.f6482w = com.tencent.bugly.proguard.a.a(this.f6507c, c.f6526d, (String) null);
            crashDetailBean.f6483x = x.a(true);
            crashDetailBean.f6463b = 3;
            crashDetailBean.f6466e = this.f6508d.g();
            com.tencent.bugly.crashreport.common.info.a aVar2 = this.f6508d;
            crashDetailBean.f = aVar2.f6409i;
            crashDetailBean.f6467g = aVar2.v();
            crashDetailBean.m = this.f6508d.f();
            crashDetailBean.f6473n = "ANR_EXCEPTION";
            crashDetailBean.f6474o = aVar.f;
            crashDetailBean.f6476q = aVar.f6504g;
            HashMap map = new HashMap();
            crashDetailBean.N = map;
            map.put("BUGLY_CR_01", aVar.f6503e);
            int iIndexOf = crashDetailBean.f6476q.indexOf("\n");
            crashDetailBean.f6475p = iIndexOf > 0 ? crashDetailBean.f6476q.substring(0, iIndexOf) : "GET_FAIL";
            crashDetailBean.f6477r = aVar.f6501c;
            crashDetailBean.f6480u = com.tencent.bugly.proguard.a.c(crashDetailBean.f6476q.getBytes());
            crashDetailBean.f6484y = aVar.f6500b;
            com.tencent.bugly.crashreport.common.info.a aVar3 = this.f6508d;
            crashDetailBean.f6485z = aVar3.f6405d;
            crashDetailBean.A = "main(1)";
            crashDetailBean.H = aVar3.x();
            crashDetailBean.f6468h = this.f6508d.u();
            crashDetailBean.f6469i = this.f6508d.G();
            crashDetailBean.f6481v = aVar.f6502d;
            com.tencent.bugly.crashreport.common.info.a aVar4 = this.f6508d;
            crashDetailBean.K = aVar4.f6412l;
            crashDetailBean.L = aVar4.f6402a;
            crashDetailBean.M = aVar4.f6413n;
            crashDetailBean.O = aVar4.D();
            crashDetailBean.P = this.f6508d.E();
            crashDetailBean.Q = this.f6508d.y();
            crashDetailBean.R = this.f6508d.C();
            return crashDetailBean;
        } catch (Throwable th) {
            if (!w.a(th)) {
                th.printStackTrace();
            }
            return crashDetailBean;
        }
    }

    private synchronized void c(boolean z4) {
        if (this.f6513j != z4) {
            w.a("user change anr %b", Boolean.valueOf(z4));
            this.f6513j = z4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean a(String str, String str2, String str3) throws Throwable {
        Map<String, String[]> map;
        BufferedWriter bufferedWriter;
        char c2 = 1;
        TraceFileHelper.a targetDumpInfo = TraceFileHelper.readTargetDumpInfo(str3, str, true);
        if (targetDumpInfo != null && (map = targetDumpInfo.f6498d) != null && map.size() > 0) {
            File file = new File(str2);
            try {
                if (!file.exists()) {
                    if (!file.getParentFile().exists()) {
                        file.getParentFile().mkdirs();
                    }
                    file.createNewFile();
                }
                if (file.exists() && file.canWrite()) {
                    BufferedWriter bufferedWriter2 = null;
                    try {
                        try {
                            bufferedWriter = new BufferedWriter(new FileWriter(file, false));
                            try {
                                String[] strArr = targetDumpInfo.f6498d.get("main");
                                if (strArr != null && strArr.length >= 3) {
                                    String str4 = strArr[0];
                                    String str5 = strArr[1];
                                    bufferedWriter.write("\"main\" tid=" + strArr[2] + " :\n" + str4 + "\n" + str5 + "\n\n");
                                    bufferedWriter.flush();
                                }
                                for (Map.Entry<String, String[]> entry : targetDumpInfo.f6498d.entrySet()) {
                                    if (!entry.getKey().equals("main")) {
                                        if (entry.getValue() != null && entry.getValue().length >= 3) {
                                            String str6 = entry.getValue()[0];
                                            String str7 = entry.getValue()[c2];
                                            bufferedWriter.write("\"" + entry.getKey() + "\" tid=" + entry.getValue()[2] + " :\n" + str6 + "\n" + str7 + "\n\n");
                                            bufferedWriter.flush();
                                        }
                                        c2 = c2;
                                    }
                                }
                                boolean z4 = c2;
                                try {
                                    bufferedWriter.close();
                                } catch (IOException e7) {
                                    if (!w.a(e7)) {
                                        e7.printStackTrace();
                                    }
                                }
                                return z4;
                            } catch (IOException e8) {
                                e = e8;
                                bufferedWriter2 = bufferedWriter;
                                if (!w.a(e)) {
                                    e.printStackTrace();
                                }
                                w.e("dump trace fail %s", e.getClass().getName() + ":" + e.getMessage());
                                if (bufferedWriter2 != null) {
                                    try {
                                        bufferedWriter2.close();
                                    } catch (IOException e9) {
                                        if (!w.a(e9)) {
                                            e9.printStackTrace();
                                        }
                                    }
                                }
                                return false;
                            } catch (Throwable th) {
                                th = th;
                                Throwable th2 = th;
                                if (bufferedWriter != null) {
                                    try {
                                        bufferedWriter.close();
                                        throw th2;
                                    } catch (IOException e10) {
                                        if (!w.a(e10)) {
                                            e10.printStackTrace();
                                            throw th2;
                                        }
                                        throw th2;
                                    }
                                }
                                throw th2;
                            }
                        } catch (IOException e11) {
                            e = e11;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedWriter = bufferedWriter2;
                    }
                } else {
                    w.e("backup file create fail %s", str2);
                    return false;
                }
            } catch (Exception e12) {
                if (!w.a(e12)) {
                    e12.printStackTrace();
                }
                w.e("backup file create error! %s  %s", e12.getClass().getName() + ":" + e12.getMessage(), str2);
                return false;
            }
        } else {
            w.e("not found trace dump for %s", str3);
            return false;
        }
    }

    public final boolean a() {
        return this.f6505a.get() != 0;
    }

    private boolean a(Context context, String str, ActivityManager.ProcessErrorStateInfo processErrorStateInfo, long j2, Map<String, String> map) {
        this.f.c();
        if (!this.f.b()) {
            w.e("waiting for remote sync", new Object[0]);
            int i3 = 0;
            while (!this.f.b()) {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException e7) {
                    e7.printStackTrace();
                }
                i3 += 500;
                if (i3 >= 3000) {
                    break;
                }
            }
        }
        File file = new File(context.getFilesDir(), "bugly/bugly_trace_" + j2 + ".txt");
        a aVar = new a();
        aVar.f6501c = j2;
        aVar.f6502d = file.getAbsolutePath();
        aVar.f6499a = processErrorStateInfo.processName;
        aVar.f = processErrorStateInfo.shortMsg;
        aVar.f6503e = processErrorStateInfo.longMsg;
        aVar.f6500b = map;
        if (map != null) {
            for (String str2 : map.keySet()) {
                if (str2.startsWith("main(")) {
                    aVar.f6504g = map.get(str2);
                }
            }
        }
        Long lValueOf = Long.valueOf(aVar.f6501c);
        String str3 = aVar.f6502d;
        String str4 = aVar.f6499a;
        String str5 = aVar.f;
        String str6 = aVar.f6503e;
        Map<String, String> map2 = aVar.f6500b;
        w.c("anr tm:%d\ntr:%s\nproc:%s\nsMsg:%s\n lMsg:%s\n threads:%d", lValueOf, str3, str4, str5, str6, Integer.valueOf(map2 == null ? 0 : map2.size()));
        if (!this.f.b()) {
            w.e("crash report sync remote fail, will not upload to Bugly , print local for helpful!", new Object[0]);
            com.tencent.bugly.crashreport.crash.b.a("ANR", com.tencent.bugly.proguard.a.b(), aVar.f6499a, null, aVar.f6503e, null);
            return false;
        }
        if (!this.f.c().f6436g) {
            w.d("ANR Report is closed!", new Object[0]);
            return false;
        }
        w.a("found visiable anr , start to upload!", new Object[0]);
        CrashDetailBean crashDetailBeanA = a(aVar);
        if (crashDetailBeanA == null) {
            w.e("pack anr fail!", new Object[0]);
            return false;
        }
        c.a().a(crashDetailBeanA);
        if (crashDetailBeanA.f6462a >= 0) {
            w.a("backup anr record success!", new Object[0]);
        } else {
            w.d("backup anr record fail!", new Object[0]);
        }
        if (str != null && new File(str).exists()) {
            this.f6505a.set(3);
            if (a(str, aVar.f6502d, aVar.f6499a)) {
                w.a("backup trace success", new Object[0]);
            }
        }
        com.tencent.bugly.crashreport.crash.b.a("ANR", com.tencent.bugly.proguard.a.b(), aVar.f6499a, null, aVar.f6503e, crashDetailBeanA);
        if (!this.f6511h.a(crashDetailBeanA)) {
            this.f6511h.a(crashDetailBeanA, 3000L, true);
        }
        this.f6511h.b(crashDetailBeanA);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00d9 A[Catch: all -> 0x00dd, TryCatch #6 {all -> 0x00dd, blocks: (B:57:0x00d3, B:59:0x00d9, B:62:0x00e0), top: B:81:0x00d3 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.tencent.bugly.crashreport.crash.anr.b] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.tencent.bugly.crashreport.crash.anr.b] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public final void a(String str) throws Throwable {
        Throwable th;
        Throwable th2;
        AtomicInteger atomicInteger;
        long jCurrentTimeMillis;
        synchronized (this) {
            try {
                if (this.f6505a.get() != 0) {
                    try {
                        w.c("trace started return ", new Object[0]);
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } else {
                    ?? r3 = 1;
                    r3 = 1;
                    this.f6505a.set(1);
                    try {
                        w.c("read trace first dump for create time!", new Object[0]);
                        TraceFileHelper.a firstDumpInfo = TraceFileHelper.readFirstDumpInfo(str, false);
                        if (firstDumpInfo != null) {
                            try {
                                jCurrentTimeMillis = firstDumpInfo.f6497c;
                            } catch (Throwable th4) {
                                th2 = th4;
                                r3 = this;
                                try {
                                    if (!w.a(th2)) {
                                        th2.printStackTrace();
                                    }
                                    w.e("handle anr error %s", th2.getClass().toString());
                                } catch (Throwable th5) {
                                    r3.f6505a.set(0);
                                    throw th5;
                                }
                            }
                        } else {
                            jCurrentTimeMillis = -1;
                        }
                        if (jCurrentTimeMillis == -1) {
                            w.d("trace dump fail could not get time!", new Object[0]);
                            jCurrentTimeMillis = System.currentTimeMillis();
                        }
                        long j2 = jCurrentTimeMillis;
                        if (Math.abs(j2 - this.f6506b) < JL_BluetoothManager.f5191i) {
                            w.d("should not process ANR too Fre in %d", 10000);
                        } else {
                            this.f6506b = j2;
                            this.f6505a.set(1);
                            try {
                                try {
                                    Map<String, String> mapA = com.tencent.bugly.proguard.a.a(c.f6527e, false);
                                    if (mapA != null && mapA.size() > 0) {
                                        ActivityManager.ProcessErrorStateInfo processErrorStateInfoA = a(this.f6507c, JL_BluetoothManager.f5191i);
                                        if (processErrorStateInfoA == null) {
                                            w.c("proc state is unvisiable!", new Object[0]);
                                        } else {
                                            if (processErrorStateInfoA.pid != Process.myPid()) {
                                                w.c("not mind proc!", processErrorStateInfoA.processName);
                                            } else {
                                                w.a("found visiable anr , start to process!", new Object[0]);
                                                b bVar = this;
                                                bVar.a(this.f6507c, str, processErrorStateInfoA, j2, mapA);
                                                r3 = bVar;
                                            }
                                            th2 = th;
                                            r3 = r3;
                                            if (!w.a(th2)) {
                                                th2.printStackTrace();
                                            }
                                            w.e("handle anr error %s", th2.getClass().toString());
                                            atomicInteger = r3.f6505a;
                                            atomicInteger.set(0);
                                            return;
                                        }
                                    } else {
                                        r3 = this;
                                        w.d("can't get all thread skip this anr", new Object[0]);
                                    }
                                } catch (Throwable th6) {
                                    r3 = this;
                                    w.a(th6);
                                    w.e("get all thread stack fail!", new Object[0]);
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                th2 = th;
                                r3 = r3;
                                if (!w.a(th2)) {
                                    th2.printStackTrace();
                                }
                                w.e("handle anr error %s", th2.getClass().toString());
                            }
                            atomicInteger = r3.f6505a;
                            atomicInteger.set(0);
                            return;
                        }
                        atomicInteger = this.f6505a;
                    } catch (Throwable th8) {
                        th = th8;
                        r3 = this;
                    }
                    atomicInteger.set(0);
                    return;
                }
            } catch (Throwable th9) {
                th = th9;
            }
            throw th;
        }
    }

    public final void a(boolean z4) {
        c(z4);
        boolean z6 = com.tencent.bugly.crashreport.common.strategy.a.a().c().f6436g && f();
        if (z6 != e()) {
            w.a("anr changed to %b", Boolean.valueOf(z6));
            b(z6);
        }
    }

    public final synchronized void a(StrategyBean strategyBean) {
        if (strategyBean != null) {
            try {
                if (strategyBean.f6436g != e()) {
                    w.d("server anr changed to %b", Boolean.valueOf(strategyBean.f6436g));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        boolean z4 = strategyBean.f6436g && f();
        if (z4 != e()) {
            w.a("anr changed to %b", Boolean.valueOf(z4));
            b(z4);
        }
    }
}
