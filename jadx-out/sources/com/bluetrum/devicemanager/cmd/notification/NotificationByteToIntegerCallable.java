package com.bluetrum.devicemanager.cmd.notification;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class NotificationByteToIntegerCallable extends NotificationCallable<Integer> {
    public NotificationByteToIntegerCallable(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public Integer call() throws Exception {
        byte[] payload = getPayload();
        if (payload.length == 1) {
            return Integer.valueOf(payload[0]);
        }
        return null;
    }
}
