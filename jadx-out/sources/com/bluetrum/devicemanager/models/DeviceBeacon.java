package com.bluetrum.devicemanager.models;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public abstract class DeviceBeacon {
    private final int beaconVersion;
    protected int brandId = 0;
    protected ByteBuffer byteBuffer;
    private final byte[] data;
    private final int productId;

    public DeviceBeacon(byte[] bArr) {
        this.data = bArr;
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        this.byteBuffer = byteBufferOrder;
        this.beaconVersion = (bArr.length == 8 ? 2 : byteBufferOrder.get() & 255) & 15;
        this.byteBuffer.getShort();
        this.productId = ByteBuffer.wrap(new byte[]{bArr[1], bArr[2]}).getShort() & 65535;
    }

    public static DeviceBeacon getDeviceBeacon(byte[] bArr) {
        if (!isDeviceBeacon(bArr)) {
            return null;
        }
        int deviceBeaconVersion = getDeviceBeaconVersion(bArr);
        if (deviceBeaconVersion == 1 && bArr.length == 8) {
            return new DeviceBeaconV3(bArr);
        }
        if (deviceBeaconVersion == 1 && (bArr.length == 27 || bArr.length == 13)) {
            return new DeviceBeaconV4(bArr);
        }
        if (deviceBeaconVersion == 1) {
            return new DeviceBeaconV1(bArr);
        }
        if (deviceBeaconVersion == 2) {
            return new DeviceBeaconV2(bArr);
        }
        return null;
    }

    public static int getDeviceBeaconVersion(byte[] bArr) {
        if (bArr.length == 13 || bArr.length == 8) {
            return 1;
        }
        return bArr[0] & 15;
    }

    public static boolean isDeviceBeacon(byte[] bArr) {
        if (bArr != null) {
            return (bArr.length == 13 && getDeviceBeaconVersion(bArr) == 1) || (bArr.length == 13 && getDeviceBeaconVersion(bArr) == 2) || ((bArr.length == 8 && getDeviceBeaconVersion(bArr) == 1) || ((bArr.length == 27 || bArr.length == 13) && getDeviceBeaconVersion(bArr) == 1));
        }
        return false;
    }

    public int getAgentId() {
        return getBrandId() >> 16;
    }

    public byte[] getBeaconData() {
        return this.data;
    }

    public int getBeaconVersion() {
        return this.beaconVersion;
    }

    public int getBrandId() {
        return this.brandId;
    }

    public int getProductId() {
        return this.productId;
    }
}
