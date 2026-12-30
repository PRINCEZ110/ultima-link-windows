package com.bluetrum.fota.cmd.response;

import com.bluetrum.devicemanager.cmd.payloadhandler.PayloadHandler;
import com.bluetrum.fota.OtaInfo;

/* JADX INFO: loaded from: classes.dex */
public final class OtaInfoResponseCallable extends PayloadHandler<OtaInfo> {
    public OtaInfoResponseCallable(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public OtaInfo call() throws Exception {
        byte[] payload = getPayload();
        if (payload.length == 9) {
            return new OtaInfo(payload);
        }
        return null;
    }
}
