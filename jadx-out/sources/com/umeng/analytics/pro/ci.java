package com.umeng.analytics.pro;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class ci extends cp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final int f7227a = -65536;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final int f7228b = -2147418112;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final cu f7229h = new cu();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f7230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f7231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f7232e;
    protected boolean f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f7233i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte[] f7234j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte[] f7235k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte[] f7236l;
    private byte[] m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte[] f7237n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private byte[] f7238o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private byte[] f7239p;

    public static class a implements cr {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected boolean f7240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected boolean f7241b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected int f7242c;

        public a() {
            this(false, true);
        }

        @Override // com.umeng.analytics.pro.cr
        public cp a(dd ddVar) {
            ci ciVar = new ci(ddVar, this.f7240a, this.f7241b);
            int i3 = this.f7242c;
            if (i3 != 0) {
                ciVar.c(i3);
            }
            return ciVar;
        }

        public a(boolean z4, boolean z6) {
            this(z4, z6, 0);
        }

        public a(boolean z4, boolean z6, int i3) {
            this.f7240a = z4;
            this.f7241b = z6;
            this.f7242c = i3;
        }
    }

    public ci(dd ddVar) {
        this(ddVar, false, true);
    }

    @Override // com.umeng.analytics.pro.cp
    public ByteBuffer A() throws bw {
        int iW = w();
        d(iW);
        if (this.f7285g.h() >= iW) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.f7285g.f(), this.f7285g.g(), iW);
            this.f7285g.a(iW);
            return byteBufferWrap;
        }
        byte[] bArr = new byte[iW];
        this.f7285g.d(bArr, 0, iW);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a() {
    }

    @Override // com.umeng.analytics.pro.cp
    public void b() {
    }

    @Override // com.umeng.analytics.pro.cp
    public void c() {
    }

    @Override // com.umeng.analytics.pro.cp
    public void d() throws bw {
        a((byte) 0);
    }

    @Override // com.umeng.analytics.pro.cp
    public void e() {
    }

    @Override // com.umeng.analytics.pro.cp
    public void f() {
    }

    @Override // com.umeng.analytics.pro.cp
    public void g() {
    }

    @Override // com.umeng.analytics.pro.cp
    public cn h() throws bw {
        int iW = w();
        if (iW < 0) {
            if ((f7227a & iW) == f7228b) {
                return new cn(z(), (byte) (iW & 255), w());
            }
            throw new cq(4, "Bad version in readMessageBegin");
        }
        if (this.f7230c) {
            throw new cq(4, "Missing version in readMessageBegin, old client?");
        }
        return new cn(b(iW), u(), w());
    }

    @Override // com.umeng.analytics.pro.cp
    public void i() {
    }

    @Override // com.umeng.analytics.pro.cp
    public cu j() {
        return f7229h;
    }

    @Override // com.umeng.analytics.pro.cp
    public void k() {
    }

    @Override // com.umeng.analytics.pro.cp
    public ck l() throws bw {
        byte bU = u();
        return new ck("", bU, bU == 0 ? (short) 0 : v());
    }

    @Override // com.umeng.analytics.pro.cp
    public void m() {
    }

    @Override // com.umeng.analytics.pro.cp
    public cm n() throws bw {
        return new cm(u(), u(), w());
    }

    @Override // com.umeng.analytics.pro.cp
    public void o() {
    }

    @Override // com.umeng.analytics.pro.cp
    public cl p() throws bw {
        return new cl(u(), w());
    }

    @Override // com.umeng.analytics.pro.cp
    public void q() {
    }

    @Override // com.umeng.analytics.pro.cp
    public ct r() throws bw {
        return new ct(u(), w());
    }

    @Override // com.umeng.analytics.pro.cp
    public void s() {
    }

    @Override // com.umeng.analytics.pro.cp
    public boolean t() throws bw {
        return u() == 1;
    }

    @Override // com.umeng.analytics.pro.cp
    public byte u() throws bw {
        if (this.f7285g.h() < 1) {
            a(this.m, 0, 1);
            return this.m[0];
        }
        byte b3 = this.f7285g.f()[this.f7285g.g()];
        this.f7285g.a(1);
        return b3;
    }

    @Override // com.umeng.analytics.pro.cp
    public short v() throws bw {
        int iG;
        byte[] bArrF = this.f7237n;
        if (this.f7285g.h() >= 2) {
            bArrF = this.f7285g.f();
            iG = this.f7285g.g();
            this.f7285g.a(2);
        } else {
            a(this.f7237n, 0, 2);
            iG = 0;
        }
        return (short) ((bArrF[iG + 1] & 255) | ((bArrF[iG] & 255) << 8));
    }

    @Override // com.umeng.analytics.pro.cp
    public int w() throws bw {
        int iG;
        byte[] bArrF = this.f7238o;
        if (this.f7285g.h() >= 4) {
            bArrF = this.f7285g.f();
            iG = this.f7285g.g();
            this.f7285g.a(4);
        } else {
            a(this.f7238o, 0, 4);
            iG = 0;
        }
        return (bArrF[iG + 3] & 255) | ((bArrF[iG] & 255) << 24) | ((bArrF[iG + 1] & 255) << 16) | ((bArrF[iG + 2] & 255) << 8);
    }

    @Override // com.umeng.analytics.pro.cp
    public long x() throws bw {
        int iG;
        byte[] bArrF = this.f7239p;
        if (this.f7285g.h() >= 8) {
            bArrF = this.f7285g.f();
            iG = this.f7285g.g();
            this.f7285g.a(8);
        } else {
            a(this.f7239p, 0, 8);
            iG = 0;
        }
        return ((long) (bArrF[iG + 7] & 255)) | (((long) (bArrF[iG] & 255)) << 56) | (((long) (bArrF[iG + 1] & 255)) << 48) | (((long) (bArrF[iG + 2] & 255)) << 40) | (((long) (bArrF[iG + 3] & 255)) << 32) | (((long) (bArrF[iG + 4] & 255)) << 24) | (((long) (bArrF[iG + 5] & 255)) << 16) | (((long) (bArrF[iG + 6] & 255)) << 8);
    }

    @Override // com.umeng.analytics.pro.cp
    public double y() throws bw {
        return Double.longBitsToDouble(x());
    }

    @Override // com.umeng.analytics.pro.cp
    public String z() throws bw {
        int iW = w();
        if (this.f7285g.h() < iW) {
            return b(iW);
        }
        try {
            String str = new String(this.f7285g.f(), this.f7285g.g(), iW, "UTF-8");
            this.f7285g.a(iW);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new bw("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    public ci(dd ddVar, boolean z4, boolean z6) {
        super(ddVar);
        this.f = false;
        this.f7233i = new byte[1];
        this.f7234j = new byte[2];
        this.f7235k = new byte[4];
        this.f7236l = new byte[8];
        this.m = new byte[1];
        this.f7237n = new byte[2];
        this.f7238o = new byte[4];
        this.f7239p = new byte[8];
        this.f7230c = z4;
        this.f7231d = z6;
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(cu cuVar) {
    }

    public String b(int i3) throws bw {
        try {
            d(i3);
            byte[] bArr = new byte[i3];
            this.f7285g.d(bArr, 0, i3);
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new bw("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    public void c(int i3) {
        this.f7232e = i3;
        this.f = true;
    }

    public void d(int i3) throws bw {
        if (i3 < 0) {
            throw new cq(a3.n.e(i3, "Negative length: "));
        }
        if (this.f) {
            int i6 = this.f7232e - i3;
            this.f7232e = i6;
            if (i6 < 0) {
                throw new cq(a3.n.e(i3, "Message length exceeded: "));
            }
        }
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(cn cnVar) throws bw {
        if (this.f7231d) {
            a(f7228b | cnVar.f7279b);
            a(cnVar.f7278a);
            a(cnVar.f7280c);
        } else {
            a(cnVar.f7278a);
            a(cnVar.f7279b);
            a(cnVar.f7280c);
        }
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(ck ckVar) throws bw {
        a(ckVar.f7271b);
        a(ckVar.f7272c);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(cm cmVar) throws bw {
        a(cmVar.f7275a);
        a(cmVar.f7276b);
        a(cmVar.f7277c);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(cl clVar) throws bw {
        a(clVar.f7273a);
        a(clVar.f7274b);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(ct ctVar) throws bw {
        a(ctVar.f7294a);
        a(ctVar.f7295b);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(boolean z4) throws bw {
        a(z4 ? (byte) 1 : (byte) 0);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(byte b3) throws bw {
        byte[] bArr = this.f7233i;
        bArr[0] = b3;
        this.f7285g.b(bArr, 0, 1);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(short s4) throws bw {
        byte[] bArr = this.f7234j;
        bArr[0] = (byte) ((s4 >> 8) & 255);
        bArr[1] = (byte) (s4 & 255);
        this.f7285g.b(bArr, 0, 2);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(int i3) throws bw {
        byte[] bArr = this.f7235k;
        bArr[0] = (byte) ((i3 >> 24) & 255);
        bArr[1] = (byte) ((i3 >> 16) & 255);
        bArr[2] = (byte) ((i3 >> 8) & 255);
        bArr[3] = (byte) (i3 & 255);
        this.f7285g.b(bArr, 0, 4);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(long j2) throws bw {
        byte[] bArr = this.f7236l;
        bArr[0] = (byte) ((j2 >> 56) & 255);
        bArr[1] = (byte) ((j2 >> 48) & 255);
        bArr[2] = (byte) ((j2 >> 40) & 255);
        bArr[3] = (byte) ((j2 >> 32) & 255);
        bArr[4] = (byte) ((j2 >> 24) & 255);
        bArr[5] = (byte) ((j2 >> 16) & 255);
        bArr[6] = (byte) ((j2 >> 8) & 255);
        bArr[7] = (byte) (j2 & 255);
        this.f7285g.b(bArr, 0, 8);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(double d3) throws bw {
        a(Double.doubleToLongBits(d3));
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(String str) throws bw {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            a(bytes.length);
            this.f7285g.b(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new bw("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(ByteBuffer byteBuffer) throws bw {
        int iLimit = byteBuffer.limit() - byteBuffer.position();
        a(iLimit);
        this.f7285g.b(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), iLimit);
    }

    private int a(byte[] bArr, int i3, int i6) throws bw {
        d(i6);
        return this.f7285g.d(bArr, i3, i6);
    }
}
