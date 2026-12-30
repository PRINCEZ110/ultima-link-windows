package com.bluetrum.devicemanager.cmd.payloadhandler;

/* JADX INFO: loaded from: classes.dex */
public class UInt16ToIntegerPayloadHandler extends PayloadHandler<Integer> {
    public UInt16ToIntegerPayloadHandler(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public Integer call() throws Exception {
        byte[] payload = getPayload();
        if (payload.length != 2) {
            return null;
        }
        return Integer.valueOf(payload[0] | (payload[1] << 8));
    }
}
