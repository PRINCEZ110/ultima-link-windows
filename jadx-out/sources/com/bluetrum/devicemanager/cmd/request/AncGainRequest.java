package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Request;

/* JADX INFO: loaded from: classes.dex */
public class AncGainRequest extends Request {
    private byte gain;

    public AncGainRequest(byte b3) {
        super((byte) 48);
        this.gain = b3;
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte[] getPayload() {
        return new byte[]{this.gain};
    }
}
