package com.bluetrum.devicemanager.cmd.response;

import com.bluetrum.devicemanager.cmd.payloadhandler.PayloadHandler;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ResponseCallable<T> extends PayloadHandler<T> {
    public ResponseCallable(byte[] bArr) {
        super(bArr);
    }
}
