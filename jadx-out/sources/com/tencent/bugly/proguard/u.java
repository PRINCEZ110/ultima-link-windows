package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Process;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f6825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f6827e;
    private final com.tencent.bugly.crashreport.common.info.a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.tencent.bugly.crashreport.common.strategy.a f6828g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final r f6829h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final t f6830i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f6831j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final s f6832k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final s f6833l;
    private String m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f6834n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f6835o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f6836p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f6837q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f6838r;

    public u(Context context, int i3, as asVar, String str, s sVar, boolean z4, boolean z6) {
        this(context, i3, asVar.f6688g, a.a(asVar), str, sVar, z4, z6);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017  */
    /* JADX WARN: Code duplicated, block: B:12:0x001a  */
    private void a(at atVar, boolean z4, int i3, String str, int i6) {
        String strValueOf;
        int i7 = this.f6826d;
        if (i7 == 630) {
            strValueOf = "crash";
        } else if (i7 == 640) {
            strValueOf = "userinfo";
        } else if (i7 == 830) {
            strValueOf = "crash";
        } else if (i7 != 840) {
            strValueOf = String.valueOf(i7);
        } else {
            strValueOf = "userinfo";
        }
        if (z4) {
            w.a("[upload] success: %s", strValueOf);
        } else {
            w.e("[upload] fail! %s %d %s", strValueOf, Integer.valueOf(i3), str);
            if (this.f6837q) {
                this.f6830i.a(i6, (at) null);
            }
        }
        if (this.f6835o + this.f6836p > 0) {
            this.f6830i.a(this.f6830i.a(this.f6838r) + this.f6835o + this.f6836p, this.f6838r);
        }
        s sVar = this.f6832k;
        if (sVar != null) {
            sVar.a(z4);
        }
        s sVar2 = this.f6833l;
        if (sVar2 != null) {
            sVar2.a(z4);
        }
    }

    public final void b(long j2) {
        this.f6836p += j2;
    }

    /* JADX WARN: Code duplicated, block: B:137:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:166:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.bugly.crashreport.common.strategy.a aVar;
        byte[] bArrA;
        Map<String, String> map;
        long j2;
        u uVar = this;
        try {
            byte[] bArrA2 = uVar.f6827e;
            uVar.f6834n = 0;
            uVar.f6835o = 0L;
            uVar.f6836p = 0L;
            uVar.f6830i.a(uVar.f6831j, System.currentTimeMillis());
            if (com.tencent.bugly.crashreport.common.info.b.e(uVar.f6825c) == null) {
                uVar.a(null, false, 0, "network is not availiable!", 0);
                return;
            }
            if (bArrA2 != null && bArrA2.length != 0) {
                long jA = uVar.f6830i.a(uVar.f6838r);
                if (((long) bArrA2.length) + jA >= 2097152) {
                    w.e("up too much wait to next time ! %d %d ", Long.valueOf(jA), 2097152L);
                    uVar.a(null, false, 0, "[upload] fail, over net consume: 2048K", 0);
                    return;
                }
                w.c("do upload task %d", Integer.valueOf(uVar.f6826d));
                if (uVar.f6825c != null && uVar.f != null && (aVar = uVar.f6828g) != null && uVar.f6829h != null) {
                    StrategyBean strategyBeanC = aVar.c();
                    if (strategyBeanC == null) {
                        uVar.a(null, false, 0, "[upload] fail, illegal local strategy!", 0);
                        return;
                    }
                    HashMap map2 = new HashMap();
                    map2.put("prodId", uVar.f.e());
                    map2.put("bundleId", uVar.f.f6404c);
                    map2.put("appVer", uVar.f.f6409i);
                    int i3 = 1;
                    if (uVar.f6837q) {
                        map2.put("cmd", Integer.toString(uVar.f6826d));
                        map2.put("platformId", Byte.toString((byte) 1));
                        uVar.f.getClass();
                        map2.put("sdkVer", "2.2.0");
                        map2.put("strategylastUpdateTime", Long.toString(strategyBeanC.m));
                        if (!uVar.f6830i.a(map2)) {
                            uVar.a(null, false, 0, "[upload] fail, failed to add security info to HTTP headers", 0);
                            return;
                        }
                        try {
                            byte[] bArrA3 = a.a(bArrA2, 2);
                            if (bArrA3 == null) {
                                a(null, false, 0, "[upload] fail, failed to zip request body", 0);
                                return;
                            }
                            uVar = this;
                            bArrA2 = uVar.f6830i.a(bArrA3);
                            if (bArrA2 == null) {
                                uVar.a(null, false, 0, "[upload] fail, failed to encrypt request body", 0);
                                return;
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (w.a(th)) {
                            }
                            th.printStackTrace();
                        }
                    }
                    byte[] bArr = bArrA2;
                    int i6 = -1;
                    int i7 = 0;
                    long j5 = 0;
                    int i8 = 0;
                    while (true) {
                        if (i7 >= uVar.f6823a) {
                            a(null, false, i8, "try OT Fail!", 0);
                            return;
                        }
                        i7++;
                        if (i7 != 0) {
                            w.d("failed to upload last time, wait and try(%d) again", Integer.valueOf(i7));
                            try {
                                Thread.sleep(uVar.f6824b);
                            } catch (InterruptedException e7) {
                                e7.printStackTrace();
                            }
                        }
                        w.c("send %d", Integer.valueOf(bArr.length));
                        String str = uVar.m;
                        if (str == null || str.trim().length() <= 0) {
                            if (!uVar.f6837q) {
                                uVar.m = strategyBeanC.f6445q;
                            } else if (uVar.f6826d == 830) {
                                uVar.m = strategyBeanC.f6444p;
                            } else {
                                uVar.m = strategyBeanC.f6443o;
                            }
                        }
                        w.c("do upload to %s with cmd %d (pid=%d | tid=%d)", uVar.m, Integer.valueOf(uVar.f6826d), Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                        bArrA = uVar.f6829h.a(uVar.m, bArr, uVar, map2);
                        if (bArrA == null) {
                            w.e("try upload fail! %d %s", Integer.valueOf(uVar.f6826d), "upload fail, no response!");
                            i8 = i3;
                        } else {
                            map = uVar.f6829h.f6802a;
                            if (!uVar.f6837q) {
                                break;
                            }
                            if (map == null || map.size() == 0 || !map.containsKey("status")) {
                                j2 = j5;
                                w.c("no headers from server, just try again (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                                w.e("try upload fail! %d %s", Integer.valueOf(uVar.f6826d), "upload fail, no status header");
                            } else {
                                try {
                                    i6 = Integer.parseInt(map.get("status"));
                                    j2 = j5;
                                    try {
                                        w.c("status from server is %d (pid=%d | tid=%d)", Integer.valueOf(i6), Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                                        if (i6 == 0) {
                                            break;
                                        }
                                        if (i6 != 2) {
                                            uVar.a(null, false, 1, "upload fail, status: " + Integer.toString(i6), i6);
                                            return;
                                        }
                                        if (uVar.f6835o + uVar.f6836p > j2) {
                                            uVar.f6830i.a(uVar.f6830i.a(uVar.f6838r) + uVar.f6835o + uVar.f6836p, uVar.f6838r);
                                        }
                                        uVar.f6830i.a(i6, (at) null);
                                        w.a("Session ID is invalid, will try again immediately (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                                        uVar.f6830i.a(uVar.f6831j, uVar.f6826d, uVar.f6827e, (String) null, uVar.f6833l);
                                        return;
                                    } catch (Throwable unused) {
                                        w.e("try upload fail! %d %s", Integer.valueOf(uVar.f6826d), "upload fail, format of status header is invalid: " + Integer.toString(i6));
                                        j5 = j2;
                                        i8 = 1;
                                        i3 = 1;
                                    }
                                } catch (Throwable unused2) {
                                    j2 = j5;
                                }
                            }
                            j5 = j2;
                            i8 = 1;
                            i3 = 1;
                        }
                    }
                    w.c("recv %d", Integer.valueOf(bArrA.length));
                    if (uVar.f6837q) {
                        if (bArrA.length == 0) {
                            for (Map.Entry<String, String> entry : map.entrySet()) {
                                w.c("[HTTP headers from server] key = %s, value = %s", entry.getKey(), entry.getValue());
                            }
                            uVar.a(null, false, 1, "upload fail, response data from server is empty", 0);
                            return;
                        }
                        byte[] bArrB = uVar.f6830i.b(bArrA);
                        if (bArrB == null) {
                            uVar.a(null, false, 1, "upload fail, failed to decrypt response from server", 0);
                            return;
                        }
                        bArrA = a.b(bArrB, 2);
                        if (bArrA == null) {
                            a(null, false, 1, "upload fail, failed to unzip(gzip) response from server", 0);
                            return;
                        }
                        uVar = this;
                    }
                    at atVarA = a.a(bArrA, uVar.f6837q);
                    if (atVarA == null) {
                        uVar.a(null, false, 1, "upload fail, resp null!", 0);
                        return;
                    }
                    if (uVar.f6837q) {
                        uVar.f6830i.a(i6, atVarA);
                    }
                    Integer numValueOf = Integer.valueOf(atVarA.f6708b);
                    byte[] bArr2 = atVarA.f6709c;
                    w.c("response %d %d", numValueOf, Integer.valueOf(bArr2 == null ? 0 : bArr2.length));
                    if (a(atVarA, uVar.f, uVar.f6828g)) {
                        a(atVarA, true, 2, null, 0);
                        return;
                    } else {
                        uVar.a(atVarA, false, 2, atVarA.f, 0);
                        return;
                    }
                }
                a(null, false, 0, "[upload] fail, illegal access error!", 0);
                return;
            }
            a(null, false, 0, "[upload] fail, request package is empty!", 0);
        } catch (Throwable th2) {
            th = th2;
            if (w.a(th)) {
                th.printStackTrace();
            }
        }
    }

    public u(Context context, int i3, int i6, byte[] bArr, String str, s sVar, boolean z4) {
        this(context, i3, i6, bArr, str, sVar, z4, 1, 30000, false);
    }

    private u(Context context, int i3, int i6, byte[] bArr, String str, s sVar, boolean z4, boolean z6) {
        this(context, i3, i6, bArr, str, sVar, z4, 1, 30000, z6);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0054  */
    private u(Context context, int i3, int i6, byte[] bArr, String str, s sVar, boolean z4, int i7, int i8, boolean z6) {
        this.f6823a = 1;
        this.f6824b = 30000;
        this.m = "";
        this.f6834n = 0;
        this.f6835o = 0L;
        this.f6836p = 0L;
        this.f6837q = true;
        this.f6838r = false;
        this.f6825c = context;
        this.f = com.tencent.bugly.crashreport.common.info.a.a(context);
        this.f6827e = bArr;
        this.f6828g = com.tencent.bugly.crashreport.common.strategy.a.a();
        this.f6829h = r.a(context);
        this.f6830i = t.a();
        this.f6831j = i3;
        this.m = str;
        this.f6832k = sVar;
        this.f6833l = null;
        this.f6837q = z4;
        if (z4) {
            if (i6 == 510) {
                i6 = 840;
            } else if (i6 == 630) {
                i6 = 830;
            } else if (i6 == 640) {
                i6 = 840;
            }
        }
        this.f6826d = i6;
        this.f6823a = 1;
        this.f6824b = 30000;
        this.f6838r = z6;
    }

    private static boolean a(at atVar, com.tencent.bugly.crashreport.common.info.a aVar, com.tencent.bugly.crashreport.common.strategy.a aVar2) {
        if (atVar == null) {
            w.d("resp == null!", new Object[0]);
            return false;
        }
        byte b3 = atVar.f6707a;
        if (b3 != 0) {
            w.e("resp result error %d", Byte.valueOf(b3));
            return false;
        }
        try {
            String str = atVar.f6710d;
            if (str != null && str.trim().length() > 0 && com.tencent.bugly.crashreport.common.info.a.a().h() != atVar.f6710d) {
                o.a().a(com.tencent.bugly.crashreport.common.strategy.a.f6451a, "key_ip", atVar.f6710d.getBytes("UTF-8"), (n) null, true);
                aVar.d(atVar.f6710d);
            }
            String str2 = atVar.f6712g;
            if (str2 != null && str2.trim().length() > 0 && com.tencent.bugly.crashreport.common.info.a.a().i() != atVar.f6712g) {
                o.a().a(com.tencent.bugly.crashreport.common.strategy.a.f6451a, "key_imei", atVar.f6712g.getBytes("UTF-8"), (n) null, true);
                aVar.e(atVar.f6712g);
            }
        } catch (Throwable unused) {
        }
        aVar.f6408h = atVar.f6711e;
        int i3 = atVar.f6708b;
        if (i3 != 510) {
            return true;
        }
        byte[] bArr = atVar.f6709c;
        if (bArr == null) {
            w.e("remote data is miss! %d", Integer.valueOf(i3));
            return false;
        }
        av avVar = (av) a.a(bArr, av.class);
        if (avVar == null) {
            w.e("remote data is error! %d", Integer.valueOf(atVar.f6708b));
            return false;
        }
        Boolean boolValueOf = Boolean.valueOf(avVar.f6718a);
        Boolean boolValueOf2 = Boolean.valueOf(avVar.f6720c);
        Boolean boolValueOf3 = Boolean.valueOf(avVar.f6719b);
        Map<String, String> map = avVar.f6723g;
        w.c("en:%b qu:%b uin:%b vm:%d", boolValueOf, boolValueOf2, boolValueOf3, Integer.valueOf(map == null ? -1 : map.size()));
        aVar2.a(avVar);
        return true;
    }

    public final void a(long j2) {
        this.f6834n++;
        this.f6835o += j2;
    }
}
