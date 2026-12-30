package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.devicemanager.cmd.Request;

/* JADX INFO: loaded from: classes.dex */
public final class ClearPairRecordRequest extends Request {
    public ClearPairRecordRequest() {
        super(Command.COMMAND_CLEAR_PAIR_RECORD);
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte[] getPayload() {
        return new byte[0];
    }
}
