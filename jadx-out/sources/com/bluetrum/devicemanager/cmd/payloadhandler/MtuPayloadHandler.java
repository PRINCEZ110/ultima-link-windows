package com.bluetrum.devicemanager.cmd.payloadhandler;

/* JADX INFO: loaded from: classes.dex */
public class MtuPayloadHandler extends PayloadHandler<Integer> {
    public MtuPayloadHandler(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public Integer call() throws Exception {
        byte[] payload = getPayload();
        if (payload.length == 1) {
            return Integer.valueOf(payload[0] & 255);
        }
        return null;
    }
}
