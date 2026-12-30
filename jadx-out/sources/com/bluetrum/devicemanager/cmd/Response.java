package com.bluetrum.devicemanager.cmd;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Response implements Command {
    private final byte command;
    private final byte[] commandData;
    private final byte commandType;

    public Response(byte b3) {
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
        return "Response{command=" + ((int) this.command) + ", commandType=" + ((int) this.commandType) + ", commandData=" + Arrays.toString(this.commandData) + '}';
    }

    public Response(byte b3, byte[] bArr) {
        this.command = b3;
        this.commandType = (byte) 2;
        this.commandData = bArr;
    }
}
