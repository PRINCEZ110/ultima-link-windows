package com.bluetrum.devicemanager.cmd.notification;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class NotificationByteCallable extends NotificationCallable<Byte> {
    public NotificationByteCallable(byte[] bArr) {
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
