package com.bluetrum.devicemanager.cmd.deviceinfo;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class DeviceInfoOtaChecksumCallable extends DeviceInfoCallable<byte[]> {
    public DeviceInfoOtaChecksumCallable(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public byte[] call() throws Exception {
        byte[] payload = getPayload();
        return payload.length == 4 ? new byte[]{payload[3], payload[2], payload[1], payload[0]} : new byte[0];
    }
}
