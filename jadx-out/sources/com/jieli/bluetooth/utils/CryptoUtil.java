package com.jieli.bluetooth.utils;

import com.jieli.bluetooth.impl.RcspAuth;

/* JADX INFO: loaded from: classes.dex */
public class CryptoUtil {
    static {
        RcspAuth.loadLibrariesOnce(null);
    }

    public static short CRC16(byte[] bArr, short s4) {
        return crc16(bArr, s4);
    }

    private static native short crc16(byte[] bArr, short s4);
}
