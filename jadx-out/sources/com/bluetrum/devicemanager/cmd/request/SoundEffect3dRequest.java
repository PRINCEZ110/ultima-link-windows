package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Request;

/* JADX INFO: loaded from: classes.dex */
public class SoundEffect3dRequest extends Request {
    private final boolean on;

    public SoundEffect3dRequest(boolean z4) {
        super((byte) 50);
        this.on = z4;
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte[] getPayload() {
        return new byte[]{this.on ? (byte) 1 : (byte) 0};
    }
}
