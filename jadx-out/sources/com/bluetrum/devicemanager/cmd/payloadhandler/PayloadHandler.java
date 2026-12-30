package com.bluetrum.devicemanager.cmd.payloadhandler;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public abstract class PayloadHandler<T> implements Callable<T> {
    private final byte[] payload;

    public PayloadHandler(byte[] bArr) {
        this.payload = bArr;
    }

    public byte[] getPayload() {
        return this.payload;
    }
}
