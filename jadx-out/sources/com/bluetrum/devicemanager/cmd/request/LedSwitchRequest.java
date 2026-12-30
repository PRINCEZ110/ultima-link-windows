package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.devicemanager.cmd.Request;

/* JADX INFO: loaded from: classes.dex */
public final class LedSwitchRequest extends Request {
    private final boolean ledOn;

    public LedSwitchRequest(boolean z4) {
        super(Command.COMMAND_LED_MODE);
        this.ledOn = z4;
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte[] getPayload() {
        return new byte[]{this.ledOn ? (byte) 1 : (byte) 0};
    }
}
