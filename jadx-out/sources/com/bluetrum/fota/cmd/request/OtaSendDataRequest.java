package com.bluetrum.fota.cmd.request;

/* JADX INFO: loaded from: classes.dex */
public final class OtaSendDataRequest extends OtaRequest {
    private final byte[] payload;

    public OtaSendDataRequest(byte[] bArr) {
        super(OtaRequest.COMMAND_OTA_SEND_DATA);
        this.payload = bArr;
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte[] getPayload() {
        return this.payload;
    }
}
