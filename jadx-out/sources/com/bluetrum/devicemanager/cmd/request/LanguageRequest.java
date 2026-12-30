package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.devicemanager.cmd.Request;

/* JADX INFO: loaded from: classes.dex */
public final class LanguageRequest extends Request {
    public static final byte LANGUAGE_CHINESE = 1;
    public static final byte LANGUAGE_ENGLISH = 0;
    private final byte language;

    public LanguageRequest(byte b3) {
        super(Command.COMMAND_LANGUAGE);
        this.language = b3;
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte[] getPayload() {
        return new byte[]{this.language};
    }
}
