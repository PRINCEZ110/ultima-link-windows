package com.jieli.bluetooth.bean.response.flash;

import a3.n;
import com.jieli.bluetooth.utils.CHexConver;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class GetFlashFreeSpaceResponse extends ExternalFlashIOCtrlResponse {
    private int freeSpace;

    public GetFlashFreeSpaceResponse() {
        this(-1, 0);
    }

    public int getFreeSpace() {
        return this.freeSpace;
    }

    public long getRealFreeSpace() {
        return ((long) this.freeSpace) * 1024;
    }

    @Override // com.jieli.bluetooth.bean.response.flash.ExternalFlashIOCtrlResponse, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data <= 0) {
            return 0;
        }
        byte[] responseData = getResponseData();
        if (responseData.length < 4) {
            return 0;
        }
        this.freeSpace = ByteBuffer.wrap(responseData).getInt();
        return data;
    }

    @Override // com.jieli.bluetooth.bean.response.flash.ExternalFlashIOCtrlResponse, com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        StringBuilder sb = new StringBuilder("GetFlashFreeSpaceResponse{result=");
        sb.append(getResult());
        sb.append(", freeSpace=");
        return n.k(sb, this.freeSpace, '}');
    }

    public GetFlashFreeSpaceResponse(int i3, int i6) {
        super(i3, CHexConver.intToBigBytes(i6));
        this.freeSpace = i6;
    }
}
