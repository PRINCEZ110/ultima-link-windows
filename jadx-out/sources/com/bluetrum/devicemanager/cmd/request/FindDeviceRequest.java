package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.devicemanager.cmd.Request;

/* JADX INFO: loaded from: classes.dex */
public final class FindDeviceRequest extends Request {
    private final boolean enable;

    public FindDeviceRequest(boolean z4) {
        super(Command.COMMAND_FIND_DEVICE);
        this.enable = z4;
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte[] getPayload() {
        return new byte[]{this.enable ? (byte) 1 : (byte) 0};
    }
}
