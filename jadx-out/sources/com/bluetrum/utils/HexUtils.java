package com.bluetrum.utils;

/* JADX INFO: loaded from: classes.dex */
public class HexUtils {
    private static final char[] HEX_ARRAY = "0123456789ABCDEF".toCharArray();

    public static String bytesToHex(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        char[] cArr = new char[bArr.length * 3];
        for (int i3 = 0; i3 < bArr.length; i3++) {
            byte b3 = bArr[i3];
            int i6 = i3 * 3;
            char[] cArr2 = HEX_ARRAY;
            cArr[i6] = cArr2[(b3 & 255) >>> 4];
            cArr[i6 + 1] = cArr2[b3 & 15];
            cArr[i6 + 2] = ' ';
        }
        return new String(cArr);
    }
}
