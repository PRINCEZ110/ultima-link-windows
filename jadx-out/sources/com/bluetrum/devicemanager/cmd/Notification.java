package com.bluetrum.devicemanager.cmd;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Notification implements Command {
    private final byte command;
    private final byte[] commandData;
    private final byte commandType;

    public Notification(byte b3) {
        this(b3, null);
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte getCommand() {
        return this.command;
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte getCommandType() {
        return this.commandType;
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte[] getPayload() {
        return this.commandData;
    }

    public String toString() {
        return "Notification{command=" + ((int) this.command) + ", commandType=" + ((int) this.commandType) + ", commandData=" + Arrays.toString(this.commandData) + '}';
    }

    public Notification(byte b3, byte[] bArr) {
        this.command = b3;
        this.commandType = (byte) 3;
        this.commandData = bArr;
    }
}
