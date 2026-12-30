package com.jieli.bluetooth.bean.response.flash;

import a3.n;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class ExternalFlashIOCtrlResponse extends CommonResponse implements IDataOp {
    private byte[] responseData;
    private int result;

    public ExternalFlashIOCtrlResponse() {
        this(-1, new byte[0]);
    }

    public byte[] getResponseData() {
        return this.responseData;
    }

    public int getResult() {
        return this.result;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.result = CHexConver.byteToInt(byteBufferWrap.get());
        this.responseData = new byte[byteBufferWrap.remaining()];
        if (byteBufferWrap.hasRemaining()) {
            byteBufferWrap.get(this.responseData);
        }
        return bArr.length;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.result);
            byteArrayOutputStream.write(this.responseData);
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        StringBuilder sb = new StringBuilder("ExternalFlashIOCtrlResponse{result=");
        sb.append(this.result);
        sb.append(", responseData=");
        return n.o(this.responseData, sb, '}');
    }

    public ExternalFlashIOCtrlResponse(int i3) {
        this(i3, new byte[0]);
    }

    public ExternalFlashIOCtrlResponse(int i3, byte[] bArr) {
        this.result = i3;
        this.responseData = bArr;
    }
}
