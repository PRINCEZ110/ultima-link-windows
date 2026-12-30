package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.devicemanager.cmd.Request;

/* JADX INFO: loaded from: classes.dex */
public final class LdacSwitchRequest extends Request {
    private final boolean ldacOn;

    public LdacSwitchRequest(boolean z4) {
        super(Command.COMMAND_LDAC_MODE);
        this.ldacOn = z4;
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte[] getPayload() {
        return new byte[]{this.ldacOn ? (byte) 1 : (byte) 0};
    }
}
