package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.devicemanager.cmd.Request;

/* JADX INFO: loaded from: classes.dex */
public final class AutoShutdownRequest extends Request {
    private static final byte AUTO_SHUTDOWN_CANCEL = -1;
    private static final byte AUTO_SHUTDOWN_IMMEDIATELY = 0;
    private final byte setting;

    public AutoShutdownRequest(byte b3) {
        super(Command.COMMAND_AUTO_SHUTDOWN);
        this.setting = b3;
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte[] getPayload() {
        return new byte[]{this.setting};
    }
}
