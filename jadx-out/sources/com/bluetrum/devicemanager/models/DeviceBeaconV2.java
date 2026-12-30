package com.bluetrum.devicemanager.models;

import com.bluetrum.utils.BluetoothUtils;
import com.bluetrum.utils.ParserUtils;

/* JADX INFO: loaded from: classes.dex */
public class DeviceBeaconV2 extends EarbudsBeacon {
    public static final int BEACON_DATA_LENGTH = 13;

    public DeviceBeaconV2(byte[] bArr) {
        super(bArr);
        byte[] bArr2 = new byte[6];
        this.byteBuffer.get(bArr2);
        deobfuscateBtAddress(bArr2);
        this.mBtAddress = BluetoothUtils.getAddressStringFromByte(bArr2);
        byte b3 = this.byteBuffer.get();
        this.needAuth = ParserUtils.getBitValue(b3, 0) == 1;
        this.connectionState = (b3 >> 2) & 3;
        this.useCustomSppUuid = ParserUtils.getBitValue(b3, 4) == 1;
        this.brandId = this.byteBuffer.get() | (this.byteBuffer.get() << 8) | (this.byteBuffer.get() << 16);
    }

    private void deobfuscateBtAddress(byte[] bArr) {
        for (int i3 = 0; i3 < bArr.length; i3++) {
            bArr[i3] = (byte) (bArr[i3] ^ (-83));
        }
    }
}
