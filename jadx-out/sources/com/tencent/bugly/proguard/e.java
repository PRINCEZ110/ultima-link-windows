package com.tencent.bugly.proguard;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f6747a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static String a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        char[] cArr = new char[bArr.length * 2];
        for (int i3 = 0; i3 < bArr.length; i3++) {
            byte b3 = bArr[i3];
            int i6 = i3 * 2;
            char[] cArr2 = f6747a;
            cArr[i6 + 1] = cArr2[b3 & 15];
            cArr[i6] = cArr2[((byte) (b3 >>> 4)) & 15];
        }
        return new String(cArr);
    }
}
