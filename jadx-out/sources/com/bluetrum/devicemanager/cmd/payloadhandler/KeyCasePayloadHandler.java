package com.bluetrum.devicemanager.cmd.payloadhandler;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class KeyCasePayloadHandler extends PayloadHandler<Map<Integer, Object>> {
    public KeyCasePayloadHandler(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public Map<Integer, Object> call() throws Exception {
        byte[] payload = getPayload();
        HashMap map = new HashMap();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(payload);
        while (byteBufferWrap.remaining() >= 3) {
            byte b3 = byteBufferWrap.get();
            byte b5 = byteBufferWrap.get();
            if (b5 != 1 && b5 != 2) {
                byteBufferWrap.position(byteBufferWrap.position() + b5);
            } else if (b5 == 1) {
                map.put(Integer.valueOf(b3), Integer.valueOf(byteBufferWrap.get() & 255));
            } else {
                short s4 = byteBufferWrap.getShort();
                HashMap map2 = new HashMap();
                map2.put(0, Integer.valueOf(((65535 & s4) >> 8) & 255));
                map2.put(1, Integer.valueOf(s4 & 255));
                map.put(Integer.valueOf(b3), map2);
            }
        }
        return map;
    }
}
