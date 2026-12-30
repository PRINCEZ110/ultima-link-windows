package com.bluetrum.devicemanager.models;

import com.bluetrum.utils.BluetoothUtils;

/* JADX INFO: loaded from: classes.dex */
public class DeviceBeaconV3 extends EarbudsBeacon {
    public static final int BEACON_DATA_LENGTH = 8;

    public DeviceBeaconV3(byte[] bArr) {
        super(bArr);
        byte[] bArr2 = new byte[6];
        this.byteBuffer.get(bArr2);
        deobfuscateBtAddress(bArr2);
        this.mBtAddress = BluetoothUtils.getAddressStringFromByte(bArr2);
    }

    private void deobfuscateBtAddress(byte[] bArr) {
        for (int i3 = 0; i3 < bArr.length; i3++) {
            bArr[i3] = (byte) (bArr[i3] ^ (-83));
        }
    }
}
