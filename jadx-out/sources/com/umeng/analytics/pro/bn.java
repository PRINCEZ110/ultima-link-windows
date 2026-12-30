package com.umeng.analytics.pro;

/* JADX INFO: loaded from: classes.dex */
public class bn {
    public static final boolean a(int i3, int i6) {
        return (i3 & (1 << i6)) != 0;
    }

    public static final int b(int i3, int i6) {
        return i3 & (~(1 << i6));
    }

    public static final boolean a(long j2, int i3) {
        return (j2 & (1 << i3)) != 0;
    }

    public static final long b(long j2, int i3) {
        return j2 & (~(1 << i3));
    }

    public static final void a(int i3, byte[] bArr) {
        a(i3, bArr, 0);
    }

    public static final byte b(byte b3, int i3) {
        return (byte) b((int) b3, i3);
    }

    public static final void a(int i3, byte[] bArr, int i6) {
        bArr[i6] = (byte) ((i3 >> 24) & 255);
        bArr[i6 + 1] = (byte) ((i3 >> 16) & 255);
        bArr[i6 + 2] = (byte) ((i3 >> 8) & 255);
        bArr[i6 + 3] = (byte) (i3 & 255);
    }

    public static final short b(short s4, int i3) {
        return (short) b((int) s4, i3);
    }

    public static final int a(byte[] bArr) {
        return a(bArr, 0);
    }

    public static final int a(byte[] bArr, int i3) {
        return (bArr[i3 + 3] & 255) | ((bArr[i3] & 255) << 24) | ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3 + 2] & 255) << 8);
    }

    public static final boolean a(byte b3, int i3) {
        return a((int) b3, i3);
    }

    public static final boolean a(short s4, int i3) {
        return a((int) s4, i3);
    }

    public static final byte a(byte b3, int i3, boolean z4) {
        return (byte) a((int) b3, i3, z4);
    }

    public static final short a(short s4, int i3, boolean z4) {
        return (short) a((int) s4, i3, z4);
    }

    public static final int a(int i3, int i6, boolean z4) {
        return z4 ? i3 | (1 << i6) : b(i3, i6);
    }

    public static final long a(long j2, int i3, boolean z4) {
        return z4 ? j2 | (1 << i3) : b(j2, i3);
    }
}
