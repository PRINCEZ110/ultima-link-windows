package com.bluetrum.devicemanager.cmd.deviceinfo;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class DeviceInfoBooleanCallable extends DeviceInfoCallable<Boolean> {
    public DeviceInfoBooleanCallable(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public Boolean call() throws Exception {
        byte[] payload = getPayload();
        if (payload.length != 1) {
            return null;
        }
        byte b3 = payload[0];
        if (b3 == 0) {
            return Boolean.FALSE;
        }
        if (b3 == 1) {
            return Boolean.TRUE;
        }
        return null;
    }
}
