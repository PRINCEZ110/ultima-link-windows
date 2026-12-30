package com.jieli.bluetooth.bean.response;

import a3.n;
import com.jieli.bluetooth.utils.CHexConver;

/* JADX INFO: loaded from: classes.dex */
public class SearchDevStatusResponse extends SearchDevResponse {
    private int op;
    private int player;
    private int timeout;
    private int way;

    public SearchDevStatusResponse(int i3) {
        super(i3);
    }

    public int getOp() {
        return this.op;
    }

    public int getPlayer() {
        return this.player;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public int getWay() {
        return this.way;
    }

    public SearchDevStatusResponse setOp(int i3) {
        this.op = i3;
        return this;
    }

    public SearchDevStatusResponse setPlayer(int i3) {
        this.player = i3;
        return this;
    }

    public SearchDevStatusResponse setTimeout(int i3) {
        this.timeout = i3;
        return this;
    }

    public SearchDevStatusResponse setWay(int i3) {
        this.way = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.response.SearchDevResponse, com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        StringBuilder sb = new StringBuilder("SearchDevStatusResponse{type=");
        sb.append(getResult());
        sb.append(", op=");
        sb.append(this.op);
        sb.append(", timeout=");
        sb.append(this.timeout);
        sb.append(", way=");
        sb.append(this.way);
        sb.append(", player=");
        return n.l(sb, this.player, "} ");
    }

    public SearchDevStatusResponse(byte[] bArr) {
        super((bArr == null || bArr.length == 0) ? -1 : CHexConver.byteToInt(bArr[0]));
        if (bArr == null) {
            return;
        }
        setRawData(bArr);
        if (bArr.length > 1) {
            this.op = CHexConver.byteToInt(bArr[1]);
        }
        if (bArr.length > 3) {
            this.timeout = CHexConver.bytesToInt(bArr[2], bArr[3]);
        }
        if (bArr.length > 4) {
            this.way = CHexConver.byteToInt(bArr[4]);
        }
        if (bArr.length > 5) {
            this.player = CHexConver.byteToInt(bArr[5]);
        }
    }
}
