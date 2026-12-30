package com.bluetrum.devicemanager.cmd.payloadhandler;

/* JADX INFO: loaded from: classes.dex */
public class IntegerPayloadHandler extends PayloadHandler<Integer> {
    public IntegerPayloadHandler(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public Integer call() throws Exception {
        byte[] payload = getPayload();
        if (payload.length != 4) {
            return null;
        }
        return Integer.valueOf(payload[0] | (payload[3] << 24) | (payload[2] << 16) | (payload[1] << 8));
    }
}
