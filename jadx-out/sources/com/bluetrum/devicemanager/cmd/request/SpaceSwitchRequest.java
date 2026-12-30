package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Request;

/* JADX INFO: loaded from: classes.dex */
public final class SpaceSwitchRequest extends Request {
    private final boolean spaceOn;

    public SpaceSwitchRequest(boolean z4) {
        super((byte) 65);
        this.spaceOn = z4;
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte[] getPayload() {
        return new byte[]{this.spaceOn ? (byte) 1 : (byte) 0};
    }
}
