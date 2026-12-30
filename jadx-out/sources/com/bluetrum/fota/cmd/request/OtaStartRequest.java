package com.bluetrum.fota.cmd.request;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class OtaStartRequest extends OtaRequest {
    private final byte[] payload;

    public OtaStartRequest(int i3, int i6, byte[] bArr) {
        super(OtaRequest.COMMAND_OTA_START);
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(bArr.length + 8).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.putInt(i3);
        byteBufferOrder.putInt(i6);
        byteBufferOrder.put(bArr);
        this.payload = byteBufferOrder.array();
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte[] getPayload() {
        return this.payload;
    }
}
