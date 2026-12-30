package com.bluetrum.fota;

/* JADX INFO: loaded from: classes.dex */
public final class OtaDataProvider {
    private int blockOffset;
    private final byte[] otaData;
    private int blockSize = -1;
    private int packetSize = 20;
    private int fileOffset = 0;

    public OtaDataProvider(byte[] bArr) {
        this.otaData = bArr;
    }

    public byte[] getDataToBeSent(int i3) {
        int length = this.blockSize;
        if (length == -1) {
            length = this.otaData.length;
        }
        int iMin = Math.min(length, this.packetSize - i3);
        int i6 = this.blockSize;
        if (i6 != -1) {
            int i7 = this.fileOffset;
            int i8 = this.blockOffset;
            if ((i7 - i8) + iMin > i6) {
                iMin = i6 - (i7 - i8);
            }
        }
        int i9 = this.fileOffset;
        int i10 = i9 + iMin;
        byte[] bArr = this.otaData;
        if (i10 > bArr.length) {
            iMin = bArr.length - i9;
        }
        byte[] bArr2 = new byte[iMin];
        System.arraycopy(bArr, i9, bArr2, 0, iMin);
        this.fileOffset += iMin;
        return bArr2;
    }

    public int getPacketSize() {
        return this.packetSize;
    }

    public int getProgress() {
        return (this.fileOffset * 100) / this.otaData.length;
    }

    public int getStartAddress() {
        return this.fileOffset;
    }

    public byte[] getStartData(int i3) {
        int length = this.blockSize;
        if (length == -1) {
            length = this.otaData.length;
        }
        int iMin = Math.min(length, this.packetSize - i3);
        int i6 = this.fileOffset;
        int i7 = i6 + iMin;
        byte[] bArr = this.otaData;
        if (i7 > bArr.length) {
            iMin = bArr.length - i6;
        }
        byte[] bArr2 = new byte[iMin];
        System.arraycopy(bArr, i6, bArr2, 0, iMin);
        this.fileOffset += iMin;
        return bArr2;
    }

    public int getTotalLengthToBeSent() {
        int i3 = this.blockSize;
        if (i3 == -1) {
            return this.otaData.length - this.fileOffset;
        }
        int iMin = Math.min(this.otaData.length - this.fileOffset, i3);
        this.blockOffset = this.fileOffset;
        return iMin;
    }

    public boolean isAllDataSent() {
        return this.fileOffset == this.otaData.length;
    }

    public boolean isBlockSentFinish() {
        int i3 = this.blockSize;
        if (i3 == -1) {
            return isAllDataSent();
        }
        return this.fileOffset - this.blockOffset == i3 || isAllDataSent();
    }

    public void reset() {
        this.fileOffset = 0;
        this.packetSize = 20;
        this.blockSize = -1;
    }

    public void setBlockSize(int i3) {
        this.blockSize = i3;
    }

    public void setPacketSize(int i3) {
        this.packetSize = i3;
    }

    public void setStartAddress(int i3) {
        this.fileOffset = i3;
    }
}
