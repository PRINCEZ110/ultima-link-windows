package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.devicemanager.cmd.Request;

/* JADX INFO: loaded from: classes.dex */
public final class BluetoothNameRequest extends Request {
    private final String bluetoothName;

    public BluetoothNameRequest(String str) {
        super(Command.COMMAND_BLUETOOTH_NAME);
        this.bluetoothName = str;
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte[] getPayload() {
        return this.bluetoothName.getBytes();
    }
}
