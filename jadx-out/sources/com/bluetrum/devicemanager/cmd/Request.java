package com.bluetrum.devicemanager.cmd;

/* JADX INFO: loaded from: classes.dex */
public abstract class Request implements Command {
    private static final int DEFAULT_REQUEST_TIMEOUT = 10000;
    private final byte command;
    private int timeout = DEFAULT_REQUEST_TIMEOUT;
    private final byte commandType = 1;

    public Request(byte b3) {
        this.command = b3;
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte getCommand() {
        return this.command;
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte getCommandType() {
        return this.commandType;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public void setTimeout(int i3) {
        this.timeout = i3;
    }

    public boolean withResponse() {
        return true;
    }
}
