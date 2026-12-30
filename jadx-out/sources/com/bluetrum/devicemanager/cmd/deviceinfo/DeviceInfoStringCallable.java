package com.bluetrum.devicemanager.cmd.deviceinfo;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class DeviceInfoStringCallable extends DeviceInfoCallable<String> {
    public DeviceInfoStringCallable(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public String call() throws Exception {
        return new String(getPayload());
    }
}
