package com.bluetrum.devicemanager.models;

import com.bluetrum.utils.BluetoothUtils;

/* JADX INFO: loaded from: classes.dex */
public class DeviceBeaconV4 extends EarbudsBeacon {
    public static final int BEACON_DATA_LENGTH = 27;
    public static final int BEACON_DATA_LENGTH13 = 13;

    public DeviceBeaconV4(byte[] bArr) {
        byte b3;
        super(bArr);
        byte[] bArr2 = new byte[6];
        this.byteBuffer.get(bArr2);
        deobfuscateBtAddress(bArr2);
        this.mBtAddress = BluetoothUtils.getAddressStringFromByte(bArr2);
        if (getProductId() == 6) {
            b3 = 1;
            if (bArr[0] > 1) {
                b3 = 4;
            }
        } else {
            b3 = this.byteBuffer.get();
        }
        this.connectionState = (b3 >> 2) & 3;
    }

    private void deobfuscateBtAddress(byte[] bArr) {
        for (int i3 = 0; i3 < bArr.length; i3++) {
            bArr[i3] = (byte) (bArr[i3] ^ (-83));
        }
    }
}
