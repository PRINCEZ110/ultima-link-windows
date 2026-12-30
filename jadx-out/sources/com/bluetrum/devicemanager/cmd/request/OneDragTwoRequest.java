package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.devicemanager.cmd.Request;

/* JADX INFO: loaded from: classes.dex */
public final class OneDragTwoRequest extends Request {
    public static final byte ONE_DRAG_TWO_OFF = 0;
    public static final byte ONE_DRAG_TWO_ON = 1;
    private final byte mode;

    public OneDragTwoRequest(byte b3) {
        super(Command.COMMAND_ONE_DRAG_TWO);
        this.mode = b3;
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte[] getPayload() {
        return new byte[]{1, 1, this.mode};
    }
}
