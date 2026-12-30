package com.umeng.analytics.pro;

/* JADX INFO: loaded from: classes.dex */
public class bp extends bw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f7183a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f7184b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f7185c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f7186d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f7187e = 4;
    public static final int f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f7188g = 6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f7189h = 7;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final cu f7190j = new cu("TApplicationException");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final ck f7191k = new ck("message", (byte) 11, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final ck f7192l = new ck(f.f7349y, (byte) 8, 2);
    private static final long m = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f7193i;

    public bp() {
        this.f7193i = 0;
    }

    public int a() {
        return this.f7193i;
    }

    public void b(cp cpVar) throws bw {
        cpVar.a(f7190j);
        if (getMessage() != null) {
            cpVar.a(f7191k);
            cpVar.a(getMessage());
            cpVar.c();
        }
        cpVar.a(f7192l);
        cpVar.a(this.f7193i);
        cpVar.c();
        cpVar.d();
        cpVar.b();
    }

    public static bp a(cp cpVar) throws bw {
        cpVar.j();
        String strZ = null;
        int iW = 0;
        while (true) {
            ck ckVarL = cpVar.l();
            byte b3 = ckVarL.f7271b;
            if (b3 == 0) {
                cpVar.k();
                return new bp(iW, strZ);
            }
            short s4 = ckVarL.f7272c;
            if (s4 != 1) {
                if (s4 != 2) {
                    cs.a(cpVar, b3);
                } else if (b3 == 8) {
                    iW = cpVar.w();
                } else {
                    cs.a(cpVar, b3);
                }
            } else if (b3 == 11) {
                strZ = cpVar.z();
            } else {
                cs.a(cpVar, b3);
            }
            cpVar.m();
        }
    }

    public bp(int i3) {
        this.f7193i = i3;
    }

    public bp(int i3, String str) {
        super(str);
        this.f7193i = i3;
    }

    public bp(String str) {
        super(str);
        this.f7193i = 0;
    }
}
