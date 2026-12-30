package com.bluetrum.devicemanager;

/* JADX INFO: loaded from: classes.dex */
class RequestSplitter {
    private int maxPayloadSize;

    public RequestSplitter(int i3) {
        this.maxPayloadSize = i3;
    }

    public byte[] chunk(byte[] bArr, int i3) {
        int i6 = this.maxPayloadSize;
        int i7 = i3 * i6;
        int iMin = Math.min(i6, bArr.length - i7);
        if (iMin <= 0) {
            return new byte[0];
        }
        byte[] bArr2 = new byte[iMin];
        System.arraycopy(bArr, i7, bArr2, 0, iMin);
        return bArr2;
    }

    public int getFragNum(int i3) {
        int i6 = this.maxPayloadSize;
        return ((i3 + i6) - 1) / i6;
    }

    public int getMaxPayloadSize() {
        return this.maxPayloadSize;
    }

    public void setMaxPayloadSize(int i3) {
        this.maxPayloadSize = i3;
    }
}
