package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Process;
import android.util.Base64;
import com.jieli.bluetooth.constant.BluetoothConstant;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static t f6804a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f6806c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f6809g;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f6818q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<Integer, Long> f6807d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LinkedBlockingQueue<Runnable> f6808e = new LinkedBlockingQueue<>();
    private final Object f = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f6810h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f6811i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte[] f6812j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f6813k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f6814l = null;
    private long m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Object f6815n = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f6816o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Object f6817p = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f6805b = o.a();

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f6819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Runnable f6820b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f6821c;

        public a(t tVar, Context context) {
            this(context, null, 0L);
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!com.tencent.bugly.proguard.a.a(this.f6819a, "security_info", 30000L)) {
                v vVarA = v.a();
                if (vVarA == null) {
                    w.e("[UploadManager] async task handler has not been initialized", new Object[0]);
                    return;
                }
                w.c("[UploadManager] sleep %d try to lock security file again", Integer.valueOf(BluetoothConstant.FAST_BOND_LIMIT_TIME));
                try {
                    Thread.sleep(5000L);
                } catch (InterruptedException e7) {
                    e7.printStackTrace();
                }
                t tVar = t.this;
                vVarA.c(new a(tVar, tVar.f6806c));
                return;
            }
            if (!t.this.e()) {
                w.d("[UploadManager] failed to load security info from database", new Object[0]);
                t.this.b(false);
            }
            if (t.this.f6814l != null) {
                if (t.this.b()) {
                    w.c("[UploadManager] sucessfully got session ID, try to execute upload tasks now (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                    Runnable runnable = this.f6820b;
                    if (runnable != null) {
                        t.this.a(runnable, this.f6821c);
                    }
                    t.this.b(0);
                    com.tencent.bugly.proguard.a.b(this.f6819a, "security_info");
                    synchronized (t.this.f6817p) {
                        t.a(t.this, false);
                    }
                    return;
                }
                w.a("[UploadManager] session ID is expired, drop it", new Object[0]);
                t.this.b(true);
            }
            byte[] bArrA = com.tencent.bugly.proguard.a.a(128);
            if (bArrA == null || (bArrA.length << 3) != 128) {
                w.d("[UploadManager] failed to create AES key (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
            } else {
                t.this.f6812j = bArrA;
                w.c("[UploadManager] execute one upload task for requesting session ID (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                Runnable runnable2 = this.f6820b;
                if (runnable2 != null) {
                    t.this.a(runnable2, this.f6821c);
                    return;
                } else if (t.this.b(1)) {
                    return;
                } else {
                    w.d("[UploadManager] failed to execute one upload task (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                }
            }
            t.this.b(false);
            com.tencent.bugly.proguard.a.b(this.f6819a, "security_info");
            synchronized (t.this.f6817p) {
                t.a(t.this, false);
            }
        }

        public a(Context context, Runnable runnable, long j2) {
            this.f6819a = context;
            this.f6820b = runnable;
            this.f6821c = j2;
        }
    }

    private t(Context context) {
        this.f6809g = null;
        this.f6818q = true;
        this.f6806c = context;
        try {
            Class.forName("android.util.Base64");
        } catch (ClassNotFoundException unused) {
            w.a("[UploadManager] can not find Base64 class, will not use stronger security way to upload", new Object[0]);
            this.f6818q = false;
        }
        if (this.f6818q) {
            this.f6809g = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDP9x32s5pPtZBXzJBz2GWM/sbTvVO2+RvW0PH01IdaBxc/fB6fbHZocC9T3nl1+J5eAFjIRVuV8vHDky7Qo82Mnh0PVvcZIEQvMMVKU8dsMQopxgsOs2gkSHJwgWdinKNS8CmWobo6pFwPUW11lMv714jAUZRq2GBOqiO2vQI6iwIDAQAB";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:52:0x00de A[Catch: all -> 0x002a, TRY_LEAVE, TryCatch #1 {all -> 0x002a, blocks: (B:3:0x001c, B:5:0x0022, B:9:0x002d, B:11:0x0037, B:13:0x003d, B:15:0x0052, B:18:0x005c, B:23:0x006e, B:26:0x0076, B:28:0x007e, B:33:0x0090, B:35:0x0096, B:37:0x009f, B:39:0x00a7, B:41:0x00ad, B:43:0x00b6, B:48:0x00c8, B:52:0x00de, B:50:0x00cd, B:45:0x00be, B:20:0x0064, B:30:0x0086), top: B:58:0x001c, inners: #0, #2, #3 }] */
    public boolean e() {
        boolean z4;
        w.c("[UploadManager] load security info from dataBase (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        try {
            o oVarA = o.a();
            if (oVarA == null) {
                w.d("[UploadManager] failed to get Database", new Object[0]);
                return false;
            }
            Map<String, byte[]> mapA = oVarA.a(555, (n) null, true);
            if (mapA != null && mapA.containsKey("security_info")) {
                String str = new String(mapA.get("security_info"));
                String[] strArrSplit = str.split("#");
                if (strArrSplit.length != 4) {
                    w.a("securityInfo = %s, strings.length = %d", str, Integer.valueOf(strArrSplit.length));
                } else if (strArrSplit[0].isEmpty() || strArrSplit[0].equals("null")) {
                    z4 = false;
                    if (!z4 && !strArrSplit[1].isEmpty() && !strArrSplit[1].equals("null")) {
                        try {
                            this.f6813k = Long.parseLong(strArrSplit[1]);
                        } catch (Throwable th) {
                            w.a(th);
                            z4 = true;
                        }
                    }
                    if (!z4 && !strArrSplit[2].isEmpty() && !strArrSplit[2].equals("null")) {
                        this.f6814l = strArrSplit[2];
                    }
                    if (!z4 && !strArrSplit[3].isEmpty() && !strArrSplit[3].equals("null")) {
                        try {
                            this.m = Long.parseLong(strArrSplit[3]);
                        } catch (Throwable th2) {
                            w.a(th2);
                            z4 = true;
                        }
                    }
                    if (z4) {
                        c();
                    }
                } else {
                    try {
                        this.f6812j = Base64.decode(strArrSplit[0], 0);
                        z4 = false;
                    } catch (Throwable th3) {
                        w.a(th3);
                        z4 = true;
                    }
                    if (!z4) {
                        this.f6813k = Long.parseLong(strArrSplit[1]);
                    }
                    if (!z4) {
                        this.f6814l = strArrSplit[2];
                    }
                    if (!z4) {
                        this.m = Long.parseLong(strArrSplit[3]);
                    }
                    if (z4) {
                        c();
                    }
                }
                z4 = true;
                if (z4) {
                    c();
                }
            }
            return true;
        } catch (Throwable th4) {
            w.a(th4);
            return false;
        }
    }

    private static boolean c() {
        w.c("[UploadManager] drop security info of database (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        try {
            o oVarA = o.a();
            if (oVarA != null) {
                return oVarA.a(555, "security_info", (n) null, true);
            }
            w.d("[UploadManager] failed to get Database", new Object[0]);
            return false;
        } catch (Throwable th) {
            w.a(th);
            return false;
        }
    }

    private boolean d() {
        w.c("[UploadManager] record security info to database (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        try {
            o oVarA = o.a();
            if (oVarA == null) {
                w.d("[UploadManager] failed to get Database", new Object[0]);
                return false;
            }
            StringBuilder sb = new StringBuilder();
            byte[] bArr = this.f6812j;
            if (bArr == null) {
                w.c("[UploadManager] AES key is null, will not record", new Object[0]);
                return false;
            }
            sb.append(Base64.encodeToString(bArr, 0));
            sb.append("#");
            if (this.m != 0) {
                sb.append(Long.toString(this.f6813k));
            } else {
                sb.append("null");
            }
            sb.append("#");
            String str = this.f6814l;
            if (str != null) {
                sb.append(str);
            } else {
                sb.append("null");
            }
            sb.append("#");
            long j2 = this.m;
            if (j2 != 0) {
                sb.append(Long.toString(j2));
            } else {
                sb.append("null");
            }
            oVarA.a(555, "security_info", sb.toString().getBytes(), (n) null, true);
            return true;
        } catch (Throwable th) {
            w.a(th);
            c();
            return false;
        }
    }

    public final boolean b() {
        if (this.f6814l == null || this.m == 0) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() + this.f6811i;
        long j2 = this.m;
        if (j2 >= jCurrentTimeMillis) {
            return true;
        }
        w.c("[UploadManager] session ID expired time from server is: %d(%s), but now is: %d(%s)", Long.valueOf(j2), new Date(this.m).toString(), Long.valueOf(jCurrentTimeMillis), new Date(jCurrentTimeMillis).toString());
        return false;
    }

    public static /* synthetic */ boolean a(t tVar, boolean z4) {
        tVar.f6816o = false;
        return false;
    }

    public static synchronized t a(Context context) {
        try {
            if (f6804a == null) {
                f6804a = new t(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f6804a;
    }

    public final void b(boolean z4) {
        synchronized (this.f6815n) {
            w.c("[UploadManager] clear security context (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
            this.f6812j = null;
            this.f6814l = null;
            this.m = 0L;
        }
        if (z4) {
            c();
        }
    }

    public static synchronized t a() {
        return f6804a;
    }

    public final void a(int i3, as asVar, String str, s sVar, boolean z4) {
        a(i3, asVar, null, sVar, false, 0L, z4);
    }

    public final void a(int i3, int i6, byte[] bArr, String str, s sVar) {
        try {
            if (this.f6818q) {
                a((Runnable) new u(this.f6806c, i3, i6, bArr, (String) null, sVar, true), false, 0L);
            } else {
                v.a().b(new u(this.f6806c, i3, i6, bArr, (String) null, sVar, false));
            }
        } catch (Throwable th) {
            if (w.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    public final void a(int i3, as asVar, String str, s sVar, boolean z4, long j2, boolean z6) {
        try {
            if (this.f6818q) {
                a(new u(this.f6806c, i3, asVar, str, sVar, true, z6), z4, j2);
                return;
            }
            u uVar = new u(this.f6806c, i3, asVar, str, sVar, false, z6);
            if (z4) {
                a(uVar, j2);
            } else {
                v.a().b(uVar);
            }
        } catch (Throwable th) {
            if (w.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(int i3) {
        if (i3 < 0) {
            w.a("[UploadManager] number of task to execute should >= 0", new Object[0]);
            return false;
        }
        synchronized (this.f) {
            try {
                if (this.f6808e.isEmpty()) {
                    return true;
                }
                w.c("[UploadManager] execute upload tasks of queue which has %d tasks (pid=%d | tid=%d)", Integer.valueOf(this.f6808e.size()), Integer.valueOf(Process.myPid()), Long.valueOf(Thread.currentThread().getId()));
                if (i3 == 0 || i3 > this.f6808e.size()) {
                    i3 = this.f6808e.size();
                }
                v vVarA = v.a();
                if (vVarA == null) {
                    w.d("[UploadManager] async task handler has not been initialized", new Object[0]);
                    return false;
                }
                for (int i6 = 0; i6 < i3; i6++) {
                    try {
                        Runnable runnablePoll = this.f6808e.poll();
                        if (runnablePoll != null) {
                            vVarA.c(runnablePoll);
                        } else {
                            w.d("[UploadManager] upload task poll from queue is null", new Object[0]);
                        }
                    } catch (Throwable th) {
                        w.e("[UploadManager] failed to execute upload task with message: %s", th.getMessage());
                        return false;
                    }
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final long a(boolean z4) {
        long jC = com.tencent.bugly.proguard.a.c();
        int i3 = z4 ? 5 : 3;
        List<q> listA = this.f6805b.a(i3);
        long jD = 0;
        if (listA != null && listA.size() > 0) {
            try {
                q qVar = listA.get(0);
                if (qVar.f6799e >= jC) {
                    jD = com.tencent.bugly.proguard.a.d(qVar.f6800g);
                    listA.remove(qVar);
                }
            } catch (Throwable unused) {
                w.e("error local type %d", Integer.valueOf(i3));
            }
            if (listA.size() > 0) {
                o.a(listA);
            }
        }
        w.c("consume getted %d", Long.valueOf(jD));
        return jD;
    }

    public final synchronized void a(long j2, boolean z4) {
        int i3 = z4 ? 5 : 3;
        q qVar = new q();
        qVar.f6796b = i3;
        qVar.f6799e = com.tencent.bugly.proguard.a.c();
        qVar.f6797c = "";
        qVar.f6798d = "";
        qVar.f6800g = com.tencent.bugly.proguard.a.a(j2);
        o.b(i3);
        this.f6805b.a(qVar);
        w.c("consume update %d", Long.valueOf(j2));
    }

    public final byte[] b(byte[] bArr) {
        byte[] bArr2 = this.f6812j;
        if (bArr2 != null && (bArr2.length << 3) == 128) {
            return com.tencent.bugly.proguard.a.a(2, bArr, bArr2);
        }
        w.d("[UploadManager] AES key is invalid (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        return null;
    }

    public final synchronized void a(int i3, long j2) {
        try {
            if (i3 >= 0) {
                this.f6807d.put(Integer.valueOf(i3), Long.valueOf(j2));
                w.c("up %d %d", Integer.valueOf(i3), Long.valueOf(j2));
            } else {
                w.e("unknown up %d", Integer.valueOf(i3));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long a(int i3) {
        try {
            if (i3 >= 0) {
                Long l6 = this.f6807d.get(Integer.valueOf(i3));
                if (l6 == null) {
                    return -2L;
                }
                return l6.longValue();
            }
            w.e("unknown up %d", Integer.valueOf(i3));
            return -2L;
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean a(Runnable runnable) {
        if (runnable == null) {
            w.d("[UploadManager] upload task should not be null", new Object[0]);
            return false;
        }
        try {
            w.c("[UploadManager] add upload task to queue (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
            synchronized (this.f) {
                this.f6808e.put(runnable);
            }
            return true;
        } catch (Throwable th) {
            w.e("[UploadManager] failed to add upload task to queue: %s", th.getMessage());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Runnable runnable, long j2) {
        if (runnable == null) {
            w.d("[UploadManager] upload task should not be null", new Object[0]);
            return;
        }
        w.c("[UploadManager] execute synchronized upload task (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        Thread thread = new Thread(runnable);
        thread.setName("BuglySyncUploadThread");
        thread.start();
        try {
            thread.join(j2);
        } catch (Throwable th) {
            w.e("[UploadManager] failed to execute upload synchronized task with message: %s. Add it to queue", th.getMessage());
            a(runnable);
        }
    }

    private void a(Runnable runnable, boolean z4, long j2) throws Throwable {
        if (runnable == null) {
            w.d("[UploadManager] upload task should not be null", new Object[0]);
        }
        v vVarA = v.a();
        if (vVarA == null) {
            w.d("[UploadManager] async task handler has not been initialized", new Object[0]);
        }
        w.c("[UploadManager] add upload task (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        if (this.f6814l != null) {
            if (b()) {
                w.c("[UploadManager] sucessfully got session ID, try to execute upload task now (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                if (z4) {
                    a(runnable, j2);
                } else if (vVarA == null) {
                    a(runnable);
                } else {
                    vVarA.c(runnable);
                }
                b(0);
                return;
            }
            w.a("[UploadManager] session ID is expired, drop it (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
            b(false);
        }
        synchronized (this.f6817p) {
            try {
                try {
                    if (!this.f6816o) {
                        this.f6816o = true;
                        w.c("[UploadManager] try to request session ID now (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                        if (z4) {
                            a(new a(this.f6806c, runnable, j2), 0L);
                        } else {
                            a(runnable);
                            vVarA.c(new a(this, this.f6806c));
                        }
                    } else {
                        a(runnable);
                    }
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public final void a(int i3, at atVar) {
        if (this.f6818q) {
            if (i3 == 2) {
                w.c("[UploadManager] Session ID is invalid, will clear security context (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                b(true);
            } else {
                if (!this.f6816o) {
                    return;
                }
                if (atVar != null) {
                    w.c("[UploadManager] record security context (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                    try {
                        Map<String, String> map = atVar.f6713h;
                        if (map != null && map.containsKey("S1") && map.containsKey("S2")) {
                            long jCurrentTimeMillis = atVar.f6711e - System.currentTimeMillis();
                            this.f6811i = jCurrentTimeMillis;
                            w.c("[UploadManager] time lag of server is: %d", Long.valueOf(jCurrentTimeMillis));
                            String str = map.get("S1");
                            this.f6814l = str;
                            w.c("[UploadManager] session ID from server is: %s", str);
                            if (this.f6814l.length() > 0) {
                                try {
                                    long j2 = Long.parseLong(map.get("S2"));
                                    this.m = j2;
                                    w.c("[UploadManager] session expired time from server is: %d(%s)", Long.valueOf(j2), new Date(this.m).toString());
                                    if (this.m < 1000) {
                                        w.d("[UploadManager] session expired time from server is less than 1 second, will set to default value", new Object[0]);
                                        this.m = 259200000L;
                                    }
                                } catch (NumberFormatException unused) {
                                    w.d("[UploadManager] session expired time is invalid, will set to default value", new Object[0]);
                                    this.m = 259200000L;
                                }
                                b(0);
                                if (!d()) {
                                    w.c("[UploadManager] failed to record database", new Object[0]);
                                }
                            } else {
                                w.c("[UploadManager] session ID from server is invalid, try next time", new Object[0]);
                            }
                            b(false);
                        } else {
                            b(false);
                        }
                    } catch (Throwable th) {
                        w.a(th);
                    }
                } else {
                    w.c("[UploadManager] fail to init security context and clear local info (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                    b(false);
                }
            }
            synchronized (this.f6817p) {
                try {
                    if (this.f6816o) {
                        this.f6816o = false;
                        com.tencent.bugly.proguard.a.b(this.f6806c, "security_info");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final byte[] a(byte[] bArr) {
        byte[] bArr2 = this.f6812j;
        if (bArr2 != null && (bArr2.length << 3) == 128) {
            return com.tencent.bugly.proguard.a.a(1, bArr, bArr2);
        }
        w.d("[UploadManager] AES key is invalid (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        return null;
    }

    public final boolean a(Map<String, String> map) {
        if (map == null) {
            return false;
        }
        w.c("[UploadManager] integrate security to HTTP headers (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        String str = this.f6814l;
        if (str != null) {
            map.put("secureSessionId", str);
            return true;
        }
        byte[] bArr = this.f6812j;
        if (bArr != null && (bArr.length << 3) == 128) {
            if (this.f6810h == null) {
                byte[] bArrDecode = Base64.decode(this.f6809g, 0);
                this.f6810h = bArrDecode;
                if (bArrDecode == null) {
                    w.d("[UploadManager] failed to decode RSA public key", new Object[0]);
                    return false;
                }
            }
            byte[] bArrB = com.tencent.bugly.proguard.a.b(1, this.f6812j, this.f6810h);
            if (bArrB == null) {
                w.d("[UploadManager] failed to encrypt AES key", new Object[0]);
                return false;
            }
            String strEncodeToString = Base64.encodeToString(bArrB, 0);
            if (strEncodeToString == null) {
                w.d("[UploadManager] failed to encode AES key", new Object[0]);
                return false;
            }
            map.put("raKey", strEncodeToString);
            return true;
        }
        w.d("[UploadManager] AES key is invalid", new Object[0]);
        return false;
    }
}
