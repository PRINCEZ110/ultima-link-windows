package com.umeng.analytics.pro;

/* JADX INFO: loaded from: classes.dex */
public abstract class dd {
    public abstract int a(byte[] bArr, int i3, int i6) throws de;

    public void a(int i3) {
    }

    public abstract boolean a();

    public abstract void b() throws de;

    public void b(byte[] bArr) throws de {
        b(bArr, 0, bArr.length);
    }

    public abstract void b(byte[] bArr, int i3, int i6) throws de;

    public abstract void c();

    public void d() throws de {
    }

    public byte[] f() {
        return null;
    }

    public int g() {
        return 0;
    }

    public int h() {
        return -1;
    }

    public boolean i() {
        return a();
    }

    public int d(byte[] bArr, int i3, int i6) throws de {
        int i7 = 0;
        while (i7 < i6) {
            int iA = a(bArr, i3 + i7, i6 - i7);
            if (iA <= 0) {
                throw new de("Cannot read. Remote side has closed. Tried to read " + i6 + " bytes, but only got " + i7 + " bytes. (This is often indicative of an internal error on the server side. Please check your server logs.)");
            }
            i7 += iA;
        }
        return i7;
    }
}
