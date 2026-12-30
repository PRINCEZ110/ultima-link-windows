package com.tencent.bugly.crashreport.common.info;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.tencent.bugly.proguard.w;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static a W;
    private final Context A;
    private String B;
    private String C;
    private String S;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f6403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f6405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f6406e;
    public final String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f6407g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f6408h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f6409i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f6410j;
    public List<String> m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f6413n;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f6419t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f6420u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f6421v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f6422w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f6424y;
    private String D = "unknown";
    private String E = "unknown";
    private String F = "";
    private String G = null;
    private String H = null;
    private String I = null;
    private String J = null;
    private long K = -1;
    private long L = -1;
    private long M = -1;
    private String N = null;
    private String O = null;
    private Map<String, PlugInBean> P = null;
    private boolean Q = true;
    private String R = null;
    private Boolean T = null;
    private String U = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f6411k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f6412l = null;
    private Map<String, PlugInBean> V = null;
    private int X = -1;
    private int Y = -1;
    private Map<String, String> Z = new HashMap();
    private Map<String, String> aa = new HashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f6414o = "unknown";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f6415p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f6416q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f6417r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f6418s = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f6423x = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public HashMap<String, String> f6425z = new HashMap<>();
    private String ab = null;
    private String ac = null;
    private String ad = null;
    private String ae = null;
    private final Object af = new Object();
    private final Object ag = new Object();
    private final Object ah = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6402a = System.currentTimeMillis();

    private a(Context context) {
        Context applicationContext;
        this.f6409i = null;
        this.S = null;
        this.f6410j = null;
        this.m = null;
        this.f6419t = false;
        this.f6420u = null;
        this.f6421v = null;
        this.f6422w = null;
        this.f6424y = false;
        this.A = (context == null || (applicationContext = context.getApplicationContext()) == null) ? context : applicationContext;
        this.f6403b = (byte) 1;
        PackageInfo packageInfoB = AppInfo.b(context);
        if (packageInfoB != null) {
            String strA = AppInfo.a(packageInfoB);
            this.f6409i = strA;
            this.f6420u = strA;
            this.f6421v = AppInfo.b(packageInfoB);
        }
        this.f6404c = AppInfo.a(context);
        this.f6405d = AppInfo.c(context);
        this.f6406e = b.l();
        this.f = b.a();
        this.f6407g = "Android " + b.b() + ",level " + b.c();
        Map<String, String> mapD = AppInfo.d(context);
        if (mapD != null) {
            try {
                this.m = AppInfo.a(mapD);
                String str = mapD.get("BUGLY_APPID");
                if (str != null) {
                    this.S = str;
                }
                String str2 = mapD.get("BUGLY_APP_VERSION");
                if (str2 != null) {
                    this.f6409i = str2;
                }
                String str3 = mapD.get("BUGLY_APP_CHANNEL");
                if (str3 != null) {
                    this.f6410j = str3;
                }
                String str4 = mapD.get("BUGLY_ENABLE_DEBUG");
                if (str4 != null) {
                    this.f6419t = str4.toLowerCase().equals("true");
                }
                String str5 = mapD.get("com.tencent.rdm.uuid");
                if (str5 != null) {
                    this.f6422w = str5;
                }
            } catch (Throwable th) {
                if (!w.a(th)) {
                    th.printStackTrace();
                }
            }
        }
        try {
            if (!context.getDatabasePath("bugly_db_").exists()) {
                this.f6424y = true;
                w.c("App is first time to be installed on the device.", new Object[0]);
            }
        } catch (Throwable th2) {
            if (com.tencent.bugly.b.f6351b) {
                th2.printStackTrace();
            }
        }
        w.c("com info create end", new Object[0]);
    }

    public static synchronized a a(Context context) {
        try {
            if (W == null) {
                W = new a(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return W;
    }

    public static String b() {
        return "2.2.0";
    }

    public final synchronized int A() {
        return this.Z.size();
    }

    public final synchronized Set<String> B() {
        return this.Z.keySet();
    }

    public final synchronized Map<String, String> C() {
        if (this.aa.size() <= 0) {
            return null;
        }
        return new HashMap(this.aa);
    }

    public final synchronized int D() {
        return this.X;
    }

    public final synchronized int E() {
        return this.Y;
    }

    public final synchronized boolean F() {
        return AppInfo.f(this.A);
    }

    public final synchronized Map<String, PlugInBean> G() {
        return null;
    }

    public final synchronized int H() {
        return b.c();
    }

    public final String I() {
        if (this.ab == null) {
            this.ab = b.m();
        }
        return this.ab;
    }

    public final String J() {
        if (this.ac == null) {
            this.ac = b.i(this.A);
        }
        return this.ac;
    }

    public final String K() {
        return b.j(this.A);
    }

    public final String L() {
        return b.n();
    }

    public final String M() {
        if (this.ad == null) {
            this.ad = b.k(this.A);
        }
        return this.ad;
    }

    public final long N() {
        return b.o();
    }

    public final void c() {
        synchronized (this.af) {
            this.B = UUID.randomUUID().toString();
        }
    }

    public final String d() {
        if (this.B == null) {
            synchronized (this.af) {
                try {
                    if (this.B == null) {
                        this.B = UUID.randomUUID().toString();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.B;
    }

    public final String e() {
        return this.S;
    }

    public final synchronized String f() {
        return this.D;
    }

    public final synchronized String g() {
        String str = this.C;
        if (str != null) {
            return str;
        }
        String str2 = j() + "|" + l() + "|" + m();
        this.C = str2;
        return str2;
    }

    public final synchronized String h() {
        return this.E;
    }

    public final synchronized String i() {
        return this.F;
    }

    public final synchronized String j() {
        if (!this.Q) {
            return "";
        }
        if (this.G == null) {
            this.G = b.a(this.A);
        }
        return this.G;
    }

    public final synchronized String k() {
        if (!this.Q) {
            return "";
        }
        if (this.H == null) {
            this.H = b.d(this.A);
        }
        return this.H;
    }

    public final synchronized String l() {
        if (!this.Q) {
            return "";
        }
        if (this.I == null) {
            this.I = b.b(this.A);
        }
        return this.I;
    }

    public final synchronized String m() {
        if (!this.Q) {
            return "";
        }
        if (this.J == null) {
            this.J = b.c(this.A);
        }
        return this.J;
    }

    public final synchronized long n() {
        try {
            if (this.K <= 0) {
                this.K = b.e();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.K;
    }

    public final synchronized long o() {
        try {
            if (this.L <= 0) {
                this.L = b.g();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.L;
    }

    public final synchronized long p() {
        try {
            if (this.M <= 0) {
                this.M = b.i();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.M;
    }

    public final synchronized String q() {
        try {
            if (this.N == null) {
                this.N = b.d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.N;
    }

    public final String r() {
        if (this.O == null) {
            synchronized (this.ag) {
                try {
                    if (this.O == null) {
                        this.O = b.g(this.A);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.O;
    }

    public final void s() {
        try {
            Map<String, ?> all = this.A.getSharedPreferences("BuglySdkInfos", 0).getAll();
            if (!all.isEmpty()) {
                synchronized (this.ah) {
                    try {
                        for (Map.Entry<String, ?> entry : all.entrySet()) {
                            try {
                                this.f6425z.put(entry.getKey(), entry.getValue().toString());
                            } catch (Throwable th) {
                                w.a(th);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } catch (Throwable th3) {
            w.a(th3);
        }
        if (this.f6425z.isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry2 : this.f6425z.entrySet()) {
            sb.append("[");
            sb.append(entry2.getKey());
            sb.append(",");
            sb.append(entry2.getValue());
            sb.append("] ");
        }
        c("SDK_INFO", sb.toString());
    }

    public final String t() {
        if (this.ae == null) {
            this.ae = AppInfo.e(this.A);
        }
        return this.ae;
    }

    public final synchronized Map<String, PlugInBean> u() {
        return null;
    }

    public final String v() {
        if (this.R == null) {
            this.R = b.k();
        }
        return this.R;
    }

    public final synchronized Boolean w() {
        try {
            if (this.T == null) {
                this.T = Boolean.valueOf(b.h(this.A));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.T;
    }

    public final synchronized String x() {
        try {
            if (this.U == null) {
                String str = b.f(this.A);
                this.U = str;
                w.a("rom:%s", str);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.U;
    }

    public final synchronized Map<String, String> y() {
        if (this.Z.size() <= 0) {
            return null;
        }
        return new HashMap(this.Z);
    }

    public final synchronized void z() {
        this.Z.clear();
    }

    public final synchronized void b(String str) {
        if (str == null) {
            str = "10000";
        }
        try {
            this.D = str;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e(String str) {
        this.F = str;
    }

    public final synchronized String f(String str) {
        if (str != null) {
            if (str.trim().length() > 0) {
                return this.Z.remove(str);
            }
        }
        w.d("key should not be empty %s", str);
        return null;
    }

    public static synchronized a a() {
        return W;
    }

    public final synchronized void c(String str) {
        this.C = str;
    }

    public final void a(String str) {
        this.S = str;
    }

    public final synchronized void b(String str, String str2) {
        if (str != null) {
            if (str.trim().length() > 0 && str2 != null && str2.trim().length() > 0) {
                this.Z.put(str, str2);
                return;
            }
        }
        w.d("key&value should not be empty %s %s", str, str2);
    }

    public final synchronized String g(String str) {
        if (str != null) {
            if (str.trim().length() > 0) {
                return this.Z.get(str);
            }
        }
        w.d("key should not be empty %s", str);
        return null;
    }

    public final void a(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        synchronized (this.ah) {
            this.f6425z.put(str, str2);
        }
    }

    public final synchronized void c(String str, String str2) {
        if (str != null) {
            if (str.trim().length() > 0 && str2 != null && str2.trim().length() > 0) {
                this.aa.put(str, str2);
                return;
            }
        }
        w.d("server key&value should not be empty %s %s", str, str2);
    }

    public final synchronized void d(String str) {
        this.E = str;
    }

    public final synchronized void a(int i3) {
        int i6 = this.X;
        if (i6 != i3) {
            this.X = i3;
            w.a("user scene tag %d changed to tag %d", Integer.valueOf(i6), Integer.valueOf(this.X));
        }
    }
}
