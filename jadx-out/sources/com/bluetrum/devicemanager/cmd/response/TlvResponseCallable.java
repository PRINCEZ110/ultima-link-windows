package com.bluetrum.devicemanager.cmd.response;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class TlvResponseCallable extends ResponseCallable<Map<Byte, Boolean>> {
    public TlvResponseCallable(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public Map<Byte, Boolean> call() throws Exception {
        HashMap map = new HashMap();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(getPayload());
        while (byteBufferWrap.remaining() >= 3) {
            byte b3 = byteBufferWrap.get();
            boolean z4 = true;
            if (byteBufferWrap.get() != 1) {
                return null;
            }
            byte b5 = byteBufferWrap.get();
            Byte bValueOf = Byte.valueOf(b3);
            if (b5 != 0) {
                z4 = false;
            }
            map.put(bValueOf, Boolean.valueOf(z4));
        }
        if (map.size() > 0) {
            return map;
        }
        return null;
    }
}
