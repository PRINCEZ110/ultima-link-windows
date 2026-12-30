package com.bluetrum.devicemanager.cmd.deviceinfo;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class DeviceInfoByteCallable extends DeviceInfoCallable<Byte> {
    public DeviceInfoByteCallable(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public Byte call() throws Exception {
        byte[] payload = getPayload();
        if (payload.length == 1) {
            return Byte.valueOf(payload[0]);
        }
        return null;
    }
}
