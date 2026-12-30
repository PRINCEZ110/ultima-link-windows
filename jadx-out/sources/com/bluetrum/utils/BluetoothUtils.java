package com.bluetrum.utils;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes.dex */
public class BluetoothUtils {
    static final int BD_ADDR_LEN = 6;
    public static final int DATA_TYPE_MANUFACTURER_SPECIFIC_DATA = 255;
    private static final String TAG = "BluetoothUtils";

    public static String getAddressStringFromByte(byte[] bArr) {
        if (bArr == null || bArr.length != 6) {
            return null;
        }
        return String.format("%02X:%02X:%02X:%02X:%02X:%02X", Byte.valueOf(bArr[0]), Byte.valueOf(bArr[1]), Byte.valueOf(bArr[2]), Byte.valueOf(bArr[3]), Byte.valueOf(bArr[4]), Byte.valueOf(bArr[5]));
    }

    public static byte[] getByteAddress(BluetoothDevice bluetoothDevice) {
        return getBytesFromAddress(bluetoothDevice.getAddress());
    }

    public static byte[] getBytesFromAddress(String str) {
        byte[] bArr = new byte[6];
        int i3 = 0;
        int i6 = 0;
        while (i3 < str.length()) {
            if (str.charAt(i3) != ':') {
                bArr[i6] = (byte) Integer.parseInt(str.substring(i3, i3 + 2), 16);
                i6++;
                i3++;
            }
            i3++;
        }
        return bArr;
    }
}
