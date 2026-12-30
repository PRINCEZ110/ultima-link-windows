package com.tencent.bugly.proguard;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static m f6771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long f6772b = System.currentTimeMillis();

    private m(Context context) {
    }

    public static synchronized m a(Context context) {
        try {
            if (f6771a == null) {
                f6771a = new m(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f6771a;
    }

    private synchronized boolean b(int i3) {
        try {
            String str = com.tencent.bugly.crashreport.common.info.a.a().f6405d;
            if (str == null) {
                w.a("process name is null", new Object[0]);
                return false;
            }
            long jD = d(0);
            o oVarA = o.a();
            com.tencent.bugly.crashreport.common.info.a.a().getClass();
            List<l> listA = oVarA.a(i3, str, jD, "2.2.0");
            if (listA == null) {
                return false;
            }
            if (listA.size() < 2) {
                return false;
            }
            int i6 = 0;
            while (true) {
                int i7 = i6 + 1;
                if (i7 >= listA.size()) {
                    return false;
                }
                if (listA.get(i7).f6767c - listA.get(i6).f6767c < 86400000) {
                    return true;
                }
                i6 = i7;
            }
        } catch (Exception unused) {
            w.a("FrenquencyCrash failed", new Object[0]);
            return false;
        }
    }

    private synchronized l c(int i3) {
        l lVarA = null;
        try {
            String str = com.tencent.bugly.crashreport.common.info.a.a().f6405d;
            if (str == null) {
                w.a("process name is null", new Object[0]);
                return null;
            }
            lVarA = o.a().a(i3, str);
            return lVarA;
        } catch (Exception unused) {
            w.a("getLatestCrashRecord failed", new Object[0]);
        }
    }

    private synchronized long d(int i3) {
        long jCurrentTimeMillis;
        jCurrentTimeMillis = 0;
        if (i3 != 0 && i3 == 1) {
            jCurrentTimeMillis = System.currentTimeMillis() - 86400000;
        }
        return jCurrentTimeMillis;
    }

    public static synchronized m a() {
        return f6771a;
    }

    public final synchronized boolean a(int i3, int i6) {
        l lVar;
        try {
            lVar = new l();
            lVar.f6765a = 1004L;
            lVar.f6766b = com.tencent.bugly.crashreport.common.info.a.a().f6405d;
            lVar.f = com.tencent.bugly.crashreport.common.info.a.a().f6409i;
            com.tencent.bugly.crashreport.common.info.a.a().getClass();
            lVar.f6769e = "2.2.0";
            lVar.f6768d = i6;
            lVar.f6767c = System.currentTimeMillis();
            lVar.f6770g = f6772b;
        } catch (Exception unused) {
            w.a("saveCrashRecord failed", new Object[0]);
            return false;
        }
        return o.a().a(lVar);
    }

    private synchronized int b(int i3, int i6) {
        try {
        } catch (Exception unused) {
            w.a("clearHistoryCrashRecord failed", new Object[0]);
            return 0;
        }
        return o.a().a(i3, com.tencent.bugly.crashreport.common.info.a.a().f6405d, d(1));
    }

    public final synchronized boolean a(int i3) {
        boolean z4;
        boolean z6 = true;
        try {
            l lVarC = c(i3);
            z4 = lVarC == null || System.currentTimeMillis() - lVarC.f6767c > 86400000 || !b(i3);
            if (z4) {
                try {
                    b(i3, 1);
                } catch (Exception unused) {
                    z6 = z4;
                    w.a("canInit failed", new Object[0]);
                    z4 = z6;
                }
            }
        } catch (Exception unused2) {
        }
        return z4;
    }

    public final synchronized int b() {
        o oVarA;
        try {
            oVarA = o.a();
            com.tencent.bugly.crashreport.common.info.a.a().getClass();
        } catch (Exception unused) {
            w.a("clearInvalidCrashRecord failed", new Object[0]);
            return 0;
        }
        return oVarA.b();
    }
}
