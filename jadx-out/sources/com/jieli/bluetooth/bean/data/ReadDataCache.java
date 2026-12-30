package com.jieli.bluetooth.bean.data;

import a3.n;
import com.jieli.bluetooth.interfaces.rcsp.data.OnDataEventCallback;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ReadDataCache extends ReadParams {
    private OnDataEventCallback mCallback;
    private final ByteArrayOutputStream mOutputStream;
    private int offset;
    private int seq;

    public ReadDataCache(ReadParams readParams) {
        super(readParams.getDataType(), readParams.getVersion(), readParams.getSendLimit(), readParams.getReceiveLimit(), readParams.getDataLen(), readParams.getCrc());
        this.mOutputStream = new ByteArrayOutputStream();
        this.seq = -1;
    }

    public OnDataEventCallback getCallback() {
        return this.mCallback;
    }

    public int getOffset() {
        return this.offset;
    }

    public byte[] getOutputData() {
        return this.mOutputStream.toByteArray();
    }

    public int getSeq() {
        return this.seq;
    }

    public boolean putData(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return false;
        }
        try {
            this.mOutputStream.write(bArr);
            return true;
        } catch (IOException e7) {
            e7.printStackTrace();
            return false;
        }
    }

    public void release() {
        this.mOutputStream.reset();
        this.offset = 0;
        this.seq = -1;
    }

    public ReadDataCache setCallback(OnDataEventCallback onDataEventCallback) {
        this.mCallback = onDataEventCallback;
        return this;
    }

    public void setOffset(int i3) {
        this.offset = i3;
    }

    public void setSeq(int i3) {
        this.seq = i3;
    }

    @Override // com.jieli.bluetooth.bean.data.ReadParams, com.jieli.bluetooth.bean.data.DataParams
    public String toString() {
        StringBuilder sb = new StringBuilder("ReadDataCache{mOutputStream=");
        sb.append(this.mOutputStream);
        sb.append(", mCallback=");
        sb.append(this.mCallback);
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append(", seq=");
        return n.k(sb, this.seq, '}');
    }
}
