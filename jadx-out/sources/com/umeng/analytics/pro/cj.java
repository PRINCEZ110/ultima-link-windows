package com.umeng.analytics.pro;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class cj extends cp {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final cu f7243d = new cu("");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ck f7244e = new ck("", (byte) 0, 0);
    private static final byte[] f = {0, 0, 1, 3, 7, 0, 4, 0, 5, 0, 6, 8, 12, 11, 10, 9};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte f7245h = -126;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte f7246i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final byte f7247j = 31;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final byte f7248k = -32;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f7249l = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    byte[] f7250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    byte[] f7251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    byte[] f7252c;
    private bo m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private short f7253n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ck f7254o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Boolean f7255p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f7256q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private byte[] f7257r;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final byte f7259a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final byte f7260b = 2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final byte f7261c = 3;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final byte f7262d = 4;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final byte f7263e = 5;
        public static final byte f = 6;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final byte f7264g = 7;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final byte f7265h = 8;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final byte f7266i = 9;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final byte f7267j = 10;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final byte f7268k = 11;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final byte f7269l = 12;

        private b() {
        }
    }

    public cj(dd ddVar, long j2) {
        super(ddVar);
        this.m = new bo(15);
        this.f7253n = (short) 0;
        this.f7254o = null;
        this.f7255p = null;
        this.f7250a = new byte[5];
        this.f7251b = new byte[10];
        this.f7257r = new byte[1];
        this.f7252c = new byte[1];
        this.f7256q = j2;
    }

    private int E() throws bw {
        int i3 = 0;
        if (this.f7285g.h() >= 5) {
            byte[] bArrF = this.f7285g.f();
            int iG = this.f7285g.g();
            int i6 = 0;
            int i7 = 0;
            while (true) {
                byte b3 = bArrF[iG + i3];
                i6 |= (b3 & 127) << i7;
                if ((b3 & 128) != 128) {
                    this.f7285g.a(i3 + 1);
                    return i6;
                }
                i7 += 7;
                i3++;
            }
        } else {
            int i8 = 0;
            while (true) {
                byte bU = u();
                i3 |= (bU & 127) << i8;
                if ((bU & 128) != 128) {
                    return i3;
                }
                i8 += 7;
            }
        }
    }

    private long F() throws bw {
        int i3 = 0;
        long j2 = 0;
        if (this.f7285g.h() >= 10) {
            byte[] bArrF = this.f7285g.f();
            int iG = this.f7285g.g();
            long j5 = 0;
            int i6 = 0;
            while (true) {
                byte b3 = bArrF[iG + i3];
                j5 |= ((long) (b3 & 127)) << i6;
                if ((b3 & 128) != 128) {
                    this.f7285g.a(i3 + 1);
                    return j5;
                }
                i6 += 7;
                i3++;
            }
        } else {
            while (true) {
                byte bU = u();
                j2 |= ((long) (bU & 127)) << i3;
                if ((bU & 128) != 128) {
                    return j2;
                }
                i3 += 7;
            }
        }
    }

    private int c(int i3) {
        return (i3 >> 31) ^ (i3 << 1);
    }

    private long d(long j2) {
        return (-(j2 & 1)) ^ (j2 >>> 1);
    }

    private int g(int i3) {
        return (-(i3 & 1)) ^ (i3 >>> 1);
    }

    @Override // com.umeng.analytics.pro.cp
    public ByteBuffer A() throws bw {
        int iE = E();
        f(iE);
        if (iE == 0) {
            return ByteBuffer.wrap(new byte[0]);
        }
        byte[] bArr = new byte[iE];
        this.f7285g.d(bArr, 0, iE);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.umeng.analytics.pro.cp
    public void B() {
        this.m.c();
        this.f7253n = (short) 0;
    }

    @Override // com.umeng.analytics.pro.cp
    public void a() throws bw {
    }

    @Override // com.umeng.analytics.pro.cp
    public void b() throws bw {
        this.f7253n = this.m.a();
    }

    @Override // com.umeng.analytics.pro.cp
    public void e() throws bw {
    }

    @Override // com.umeng.analytics.pro.cp
    public void f() throws bw {
    }

    @Override // com.umeng.analytics.pro.cp
    public cn h() throws bw {
        byte bU = u();
        if (bU != -126) {
            throw new cq("Expected protocol id " + Integer.toHexString(-126) + " but got " + Integer.toHexString(bU));
        }
        byte bU2 = u();
        byte b3 = (byte) (bU2 & f7247j);
        if (b3 != 1) {
            throw new cq(a3.n.e(b3, "Expected version 1 but got "));
        }
        return new cn(z(), (byte) ((bU2 >> 5) & 3), E());
    }

    @Override // com.umeng.analytics.pro.cp
    public void i() throws bw {
    }

    @Override // com.umeng.analytics.pro.cp
    public cu j() throws bw {
        this.m.a(this.f7253n);
        this.f7253n = (short) 0;
        return f7243d;
    }

    @Override // com.umeng.analytics.pro.cp
    public void k() throws bw {
        this.f7253n = this.m.a();
    }

    @Override // com.umeng.analytics.pro.cp
    public ck l() throws bw {
        byte bU = u();
        if (bU == 0) {
            return f7244e;
        }
        short s4 = (short) ((bU & 240) >> 4);
        byte b3 = (byte) (bU & 15);
        ck ckVar = new ck("", d(b3), s4 == 0 ? v() : (short) (this.f7253n + s4));
        if (c(bU)) {
            this.f7255p = b3 == 1 ? Boolean.TRUE : Boolean.FALSE;
        }
        this.f7253n = ckVar.f7272c;
        return ckVar;
    }

    @Override // com.umeng.analytics.pro.cp
    public void m() throws bw {
    }

    @Override // com.umeng.analytics.pro.cp
    public cm n() throws bw {
        int iE = E();
        byte bU = iE == 0 ? (byte) 0 : u();
        return new cm(d((byte) (bU >> 4)), d((byte) (bU & 15)), iE);
    }

    @Override // com.umeng.analytics.pro.cp
    public void o() throws bw {
    }

    @Override // com.umeng.analytics.pro.cp
    public cl p() throws bw {
        byte bU = u();
        int iE = (bU >> 4) & 15;
        if (iE == 15) {
            iE = E();
        }
        return new cl(d(bU), iE);
    }

    @Override // com.umeng.analytics.pro.cp
    public void q() throws bw {
    }

    @Override // com.umeng.analytics.pro.cp
    public ct r() throws bw {
        return new ct(p());
    }

    @Override // com.umeng.analytics.pro.cp
    public void s() throws bw {
    }

    @Override // com.umeng.analytics.pro.cp
    public boolean t() throws bw {
        Boolean bool = this.f7255p;
        if (bool == null) {
            return u() == 1;
        }
        boolean zBooleanValue = bool.booleanValue();
        this.f7255p = null;
        return zBooleanValue;
    }

    @Override // com.umeng.analytics.pro.cp
    public byte u() throws bw {
        if (this.f7285g.h() <= 0) {
            this.f7285g.d(this.f7252c, 0, 1);
            return this.f7252c[0];
        }
        byte b3 = this.f7285g.f()[this.f7285g.g()];
        this.f7285g.a(1);
        return b3;
    }

    @Override // com.umeng.analytics.pro.cp
    public short v() throws bw {
        return (short) g(E());
    }

    @Override // com.umeng.analytics.pro.cp
    public int w() throws bw {
        return g(E());
    }

    @Override // com.umeng.analytics.pro.cp
    public long x() throws bw {
        return d(F());
    }

    @Override // com.umeng.analytics.pro.cp
    public double y() throws bw {
        byte[] bArr = new byte[8];
        this.f7285g.d(bArr, 0, 8);
        return Double.longBitsToDouble(a(bArr));
    }

    @Override // com.umeng.analytics.pro.cp
    public String z() throws bw {
        int iE = E();
        f(iE);
        if (iE == 0) {
            return "";
        }
        try {
            if (this.f7285g.h() < iE) {
                return new String(e(iE), "UTF-8");
            }
            String str = new String(this.f7285g.f(), this.f7285g.g(), iE, "UTF-8");
            this.f7285g.a(iE);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new bw("UTF-8 not supported!");
        }
    }

    public static class a implements cr {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f7258a;

        public a() {
            this.f7258a = -1L;
        }

        @Override // com.umeng.analytics.pro.cr
        public cp a(dd ddVar) {
            return new cj(ddVar, this.f7258a);
        }

        public a(int i3) {
            this.f7258a = i3;
        }
    }

    private void b(int i3) throws bw {
        int i6 = 0;
        while ((i3 & (-128)) != 0) {
            this.f7250a[i6] = (byte) ((i3 & 127) | 128);
            i3 >>>= 7;
            i6++;
        }
        byte[] bArr = this.f7250a;
        bArr[i6] = (byte) i3;
        this.f7285g.b(bArr, 0, i6 + 1);
    }

    private long c(long j2) {
        return (j2 >> 63) ^ (j2 << 1);
    }

    private byte[] e(int i3) throws bw {
        if (i3 == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i3];
        this.f7285g.d(bArr, 0, i3);
        return bArr;
    }

    private void f(int i3) throws cq {
        if (i3 < 0) {
            throw new cq(a3.n.e(i3, "Negative length: "));
        }
        long j2 = this.f7256q;
        if (j2 != -1 && i3 > j2) {
            throw new cq(a3.n.e(i3, "Length exceeded max allowed: "));
        }
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(cn cnVar) throws bw {
        b(f7245h);
        d(((cnVar.f7279b << 5) & (-32)) | 1);
        b(cnVar.f7280c);
        a(cnVar.f7278a);
    }

    @Override // com.umeng.analytics.pro.cp
    public void d() throws bw {
        b((byte) 0);
    }

    @Override // com.umeng.analytics.pro.cp
    public void g() throws bw {
    }

    private void d(int i3) throws bw {
        b((byte) i3);
    }

    @Override // com.umeng.analytics.pro.cp
    public void c() throws bw {
    }

    private boolean c(byte b3) {
        int i3 = b3 & 15;
        return i3 == 1 || i3 == 2;
    }

    private byte d(byte b3) throws cq {
        byte b5 = (byte) (b3 & 15);
        switch (b5) {
            case 0:
                return (byte) 0;
            case 1:
            case 2:
                return (byte) 2;
            case 3:
                return (byte) 3;
            case 4:
                return (byte) 6;
            case 5:
                return (byte) 8;
            case 6:
                return (byte) 10;
            case 7:
                return (byte) 4;
            case 8:
                return (byte) 11;
            case 9:
                return (byte) 15;
            case 10:
                return (byte) 14;
            case 11:
                return (byte) 13;
            case 12:
                return (byte) 12;
            default:
                throw new cq(a3.n.e(b5, "don't know what type: "));
        }
    }

    private void b(long j2) throws bw {
        int i3 = 0;
        while (((-128) & j2) != 0) {
            this.f7251b[i3] = (byte) ((127 & j2) | 128);
            j2 >>>= 7;
            i3++;
        }
        byte[] bArr = this.f7251b;
        bArr[i3] = (byte) j2;
        this.f7285g.b(bArr, 0, i3 + 1);
    }

    private byte e(byte b3) {
        return f[b3];
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(cu cuVar) throws bw {
        this.m.a(this.f7253n);
        this.f7253n = (short) 0;
    }

    private void b(byte b3) throws bw {
        byte[] bArr = this.f7257r;
        bArr[0] = b3;
        this.f7285g.b(bArr);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(ck ckVar) throws bw {
        if (ckVar.f7271b == 2) {
            this.f7254o = ckVar;
        } else {
            a(ckVar, (byte) -1);
        }
    }

    public cj(dd ddVar) {
        this(ddVar, -1L);
    }

    private void a(ck ckVar, byte b3) throws bw {
        if (b3 == -1) {
            b3 = e(ckVar.f7271b);
        }
        short s4 = ckVar.f7272c;
        short s6 = this.f7253n;
        if (s4 > s6 && s4 - s6 <= 15) {
            d(b3 | ((s4 - s6) << 4));
        } else {
            b(b3);
            a(ckVar.f7272c);
        }
        this.f7253n = ckVar.f7272c;
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(cm cmVar) throws bw {
        int i3 = cmVar.f7277c;
        if (i3 == 0) {
            d(0);
            return;
        }
        b(i3);
        d(e(cmVar.f7276b) | (e(cmVar.f7275a) << 4));
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(cl clVar) throws bw {
        a(clVar.f7273a, clVar.f7274b);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(ct ctVar) throws bw {
        a(ctVar.f7294a, ctVar.f7295b);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(boolean z4) throws bw {
        ck ckVar = this.f7254o;
        if (ckVar != null) {
            a(ckVar, z4 ? (byte) 1 : (byte) 2);
            this.f7254o = null;
        } else {
            b(z4 ? (byte) 1 : (byte) 2);
        }
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(byte b3) throws bw {
        b(b3);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(short s4) throws bw {
        b(c((int) s4));
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(int i3) throws bw {
        b(c(i3));
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(long j2) throws bw {
        b(c(j2));
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(double d3) throws bw {
        byte[] bArr = {0, 0, 0, 0, 0, 0, 0, 0};
        a(Double.doubleToLongBits(d3), bArr, 0);
        this.f7285g.b(bArr);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(String str) throws bw {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new bw("UTF-8 not supported!");
        }
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(ByteBuffer byteBuffer) throws bw {
        int iLimit = byteBuffer.limit() - byteBuffer.position();
        a(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), iLimit);
    }

    private void a(byte[] bArr, int i3, int i6) throws bw {
        b(i6);
        this.f7285g.b(bArr, i3, i6);
    }

    public void a(byte b3, int i3) throws bw {
        if (i3 <= 14) {
            d(e(b3) | (i3 << 4));
        } else {
            d(e(b3) | 240);
            b(i3);
        }
    }

    private void a(long j2, byte[] bArr, int i3) {
        bArr[i3] = (byte) (j2 & 255);
        bArr[i3 + 1] = (byte) ((j2 >> 8) & 255);
        bArr[i3 + 2] = (byte) ((j2 >> 16) & 255);
        bArr[i3 + 3] = (byte) ((j2 >> 24) & 255);
        bArr[i3 + 4] = (byte) ((j2 >> 32) & 255);
        bArr[i3 + 5] = (byte) ((j2 >> 40) & 255);
        bArr[i3 + 6] = (byte) ((j2 >> 48) & 255);
        bArr[i3 + 7] = (byte) ((j2 >> 56) & 255);
    }

    private long a(byte[] bArr) {
        return ((((long) bArr[7]) & 255) << 56) | ((((long) bArr[6]) & 255) << 48) | ((((long) bArr[5]) & 255) << 40) | ((((long) bArr[4]) & 255) << 32) | ((((long) bArr[3]) & 255) << 24) | ((((long) bArr[2]) & 255) << 16) | ((((long) bArr[1]) & 255) << 8) | (255 & ((long) bArr[0]));
    }
}
