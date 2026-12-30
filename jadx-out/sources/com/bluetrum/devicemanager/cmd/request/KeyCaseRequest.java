package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Request;

/* JADX INFO: loaded from: classes.dex */
public final class KeyCaseRequest extends Request {
    public static final byte KEY_CASE_DOUBLE_TAP = 2;
    public static final byte KEY_CASE_LONG_PRESS = 4;
    public static final byte KEY_CASE_ROTATION_PRESS = 5;
    public static final byte KEY_CASE_SINGLE_TAP = 1;
    public static final byte KEY_CASE_TRIPLE_TAP = 3;
    private final byte callControl;
    private final byte keyFunction;
    private final byte keyType;
    private final byte length;

    public KeyCaseRequest(byte b3, byte b5, byte b7, byte b8) {
        super((byte) 64);
        this.keyType = b3;
        this.length = b5;
        this.keyFunction = b7;
        this.callControl = b8;
    }

    public byte getKeyFunction() {
        return this.keyFunction;
    }

    public byte getKeyType() {
        return this.keyType;
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte[] getPayload() {
        return new byte[]{this.keyType, this.length, this.keyFunction, this.callControl};
    }
}
