package com.bluetrum.fota;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class OtaInfo {
    private final boolean allowUpdate;
    private final int blockSize;
    private final int startAddress;

    public OtaInfo(byte[] bArr) throws IllegalArgumentException {
        if (bArr.length != 9) {
            throw new IllegalArgumentException("Data length must be 9, now is " + bArr.length);
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        this.startAddress = byteBufferOrder.getInt();
        this.blockSize = byteBufferOrder.getInt();
        this.allowUpdate = byteBufferOrder.get() == 1;
    }

    public int getBlockSize() {
        return this.blockSize;
    }

    public int getStartAddress() {
        return this.startAddress;
    }

    public boolean isAllowUpdate() {
        return this.allowUpdate;
    }
}
