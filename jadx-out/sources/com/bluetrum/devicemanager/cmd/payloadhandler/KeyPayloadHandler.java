package com.bluetrum.devicemanager.cmd.payloadhandler;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class KeyPayloadHandler extends PayloadHandler<Map<Integer, Integer>> {
    public KeyPayloadHandler(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public Map<Integer, Integer> call() throws Exception {
        byte[] payload = getPayload();
        HashMap map = new HashMap();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(payload);
        while (byteBufferWrap.remaining() >= 3) {
            byte b3 = byteBufferWrap.get();
            byte b5 = byteBufferWrap.get();
            if (b5 != 1) {
                byteBufferWrap.position(byteBufferWrap.position() + b5);
            } else {
                map.put(Integer.valueOf(b3), Integer.valueOf(byteBufferWrap.get()));
            }
        }
        return map;
    }
}
