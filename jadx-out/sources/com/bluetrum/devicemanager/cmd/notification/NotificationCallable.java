package com.bluetrum.devicemanager.cmd.notification;

import com.bluetrum.devicemanager.cmd.payloadhandler.PayloadHandler;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class NotificationCallable<T> extends PayloadHandler<T> {
    public NotificationCallable(byte[] bArr) {
        super(bArr);
    }
}
