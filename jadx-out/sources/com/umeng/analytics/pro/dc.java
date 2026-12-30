package com.umeng.analytics.pro;

/* JADX INFO: loaded from: classes.dex */
public final class dc extends dd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f7317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7319c;

    public dc() {
    }

    @Override // com.umeng.analytics.pro.dd
    public boolean a() {
        return true;
    }

    @Override // com.umeng.analytics.pro.dd
    public void b() throws de {
    }

    @Override // com.umeng.analytics.pro.dd
    public void c() {
    }

    public void e() {
        this.f7317a = null;
    }

    @Override // com.umeng.analytics.pro.dd
    public byte[] f() {
        return this.f7317a;
    }

    @Override // com.umeng.analytics.pro.dd
    public int g() {
        return this.f7318b;
    }

    @Override // com.umeng.analytics.pro.dd
    public int h() {
        return this.f7319c - this.f7318b;
    }

    public dc(byte[] bArr) {
        a(bArr);
    }

    public void a(byte[] bArr) {
        c(bArr, 0, bArr.length);
    }

    @Override // com.umeng.analytics.pro.dd
    public void b(byte[] bArr, int i3, int i6) throws de {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    public void c(byte[] bArr, int i3, int i6) {
        this.f7317a = bArr;
        this.f7318b = i3;
        this.f7319c = i3 + i6;
    }

    @Override // com.umeng.analytics.pro.dd
    public int a(byte[] bArr, int i3, int i6) throws de {
        int iH = h();
        if (i6 > iH) {
            i6 = iH;
        }
        if (i6 > 0) {
            System.arraycopy(this.f7317a, this.f7318b, bArr, i3, i6);
            a(i6);
        }
        return i6;
    }

    public dc(byte[] bArr, int i3, int i6) {
        c(bArr, i3, i6);
    }

    @Override // com.umeng.analytics.pro.dd
    public void a(int i3) {
        this.f7318b += i3;
    }
}
