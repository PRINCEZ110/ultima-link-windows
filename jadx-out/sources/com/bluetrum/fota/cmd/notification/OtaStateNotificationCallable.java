package com.bluetrum.fota.cmd.notification;

import com.bluetrum.devicemanager.cmd.payloadhandler.PayloadHandler;

/* JADX INFO: loaded from: classes.dex */
public class OtaStateNotificationCallable extends PayloadHandler<Byte> {
    public OtaStateNotificationCallable(byte[] bArr) {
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
