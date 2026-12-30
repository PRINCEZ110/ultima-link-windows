package com.jieli.bt.decryption;

/* JADX INFO: loaded from: classes.dex */
public final class HashDecryption {
    static {
        System.loadLibrary("jl_enc");
    }

    public static void decrypt(byte[] bArr, int i3, byte[] bArr2, int i6, byte[] bArr3) {
        decryptData(bArr, i3, bArr2, i6, bArr3);
    }

    private static native void decryptData(byte[] bArr, int i3, byte[] bArr2, int i6, byte[] bArr3);
}
