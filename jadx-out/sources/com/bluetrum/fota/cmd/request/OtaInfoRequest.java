package com.bluetrum.fota.cmd.request;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class OtaInfoRequest extends OtaRequest {
    private final byte[] payload;

    public OtaInfoRequest(int i3, byte[] bArr, int i6) {
        super(OtaRequest.COMMAND_OTA_GET_INFO);
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(12).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.putInt(i3);
        byteBufferOrder.put(bArr);
        byteBufferOrder.putInt(i6);
        this.payload = byteBufferOrder.array();
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte[] getPayload() {
        return this.payload;
    }
}
