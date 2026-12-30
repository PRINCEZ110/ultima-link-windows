package com.umeng.commonsdk.config;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static boolean a(int i3, int i6) {
        return i6 >= 0 && i6 <= 31 && (i3 & (1 << i6)) != 0;
    }

    public static int b(int i3, int i6) {
        return i3 | (1 << i6);
    }

    public static int c(int i3, int i6) {
        return i3 & (~(1 << i6));
    }

    public static boolean a(long j2, int i3) {
        return i3 >= 0 && i3 <= 63 && (j2 & (1 << i3)) != 0;
    }

    public static long b(long j2, int i3) {
        return (i3 < 0 || i3 > 63) ? j2 : j2 | (1 << i3);
    }

    public static long c(long j2, int i3) {
        return (i3 < 0 || i3 > 63) ? j2 : j2 & (~(1 << i3));
    }
}
