package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.devicemanager.cmd.Request;

/* JADX INFO: loaded from: classes.dex */
public final class AncModeRequest extends Request {
    public static final byte ANC_MODE_OFF = 0;
    public static final byte ANC_MODE_ON = 1;
    public static final byte ANC_MODE_TRANSPARENCY = 2;
    private final byte mode;

    public AncModeRequest(byte b3) {
        super(Command.COMMAND_ANC_MODE);
        this.mode = b3;
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte[] getPayload() {
        return new byte[]{this.mode};
    }
}
