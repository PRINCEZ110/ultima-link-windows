package com.jieli.bluetooth.bean.data;

import a3.n;
import com.jieli.bluetooth.interfaces.rcsp.data.OnDataEventCallback;

/* JADX INFO: loaded from: classes.dex */
public class SendDataCache extends SendParams {
    private final OnDataEventCallback callback;
    private int offset;
    private int seq;

    public SendDataCache(SendParams sendParams, OnDataEventCallback onDataEventCallback) {
        super(sendParams.getDataType(), sendParams.getVersion(), sendParams.getSendLimit(), sendParams.getReceiveLimit(), sendParams.getData());
        this.seq = -1;
        this.callback = onDataEventCallback;
        this.offset = 0;
    }

    public OnDataEventCallback getCallback() {
        return this.callback;
    }

    public int getOffset() {
        return this.offset;
    }

    public int getSeq() {
        return this.seq;
    }

    public void release() {
        this.seq = -1;
        this.offset = 0;
    }

    public void setOffset(int i3) {
        this.offset = i3;
    }

    public void setSeq(int i3) {
        this.seq = i3;
    }

    @Override // com.jieli.bluetooth.bean.data.SendParams, com.jieli.bluetooth.bean.data.DataParams
    public String toString() {
        StringBuilder sb = new StringBuilder("SendDataCache{callback=");
        sb.append(this.callback);
        sb.append(", seq=");
        sb.append(this.seq);
        sb.append(", offset=");
        return n.k(sb, this.offset, '}');
    }
}
