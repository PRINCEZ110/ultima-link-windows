package com.bluetrum.devicemanager.cmd.notification;

import com.bluetrum.devicemanager.models.DevicePower;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class NotificationPowerCallable extends NotificationCallable<DevicePower> {
    public NotificationPowerCallable(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public DevicePower call() throws Exception {
        byte[] payload = getPayload();
        if (payload.length != 0) {
            return new DevicePower(payload);
        }
        return null;
    }
}
