package com.jieli.bluetooth.bean.parameter.flash;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.bean.command.external_flash.ExternalFlashIOCtrlCmd;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class ExternalFlashIOCtrlParam extends BaseParameter implements IDataOp {
    private int flag;
    private int op;
    private byte[] payload;

    public ExternalFlashIOCtrlParam() {
        this(0, 0, new byte[0]);
    }

    public int getFlag() {
        return this.flag;
    }

    public int getOp() {
        return this.op;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
    public byte[] getParamData() {
        return toData();
    }

    public byte[] getPayload() {
        return this.payload;
    }

    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.op = CHexConver.byteToInt(byteBufferWrap.get());
        this.flag = CHexConver.byteToInt(byteBufferWrap.get());
        this.payload = new byte[byteBufferWrap.remaining()];
        if (byteBufferWrap.remaining() > 0) {
            byteBufferWrap.get(this.payload);
        }
        return bArr.length;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.op);
            byteArrayOutputStream.write(this.flag);
            byteArrayOutputStream.write(this.payload);
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("ExternalFlashIOCtrlParam{op=");
        sb.append(ExternalFlashIOCtrlCmd.printFlashOpString(this.op));
        sb.append(", flag=");
        sb.append(this.flag);
        sb.append(", payload=");
        return n.o(this.payload, sb, '}');
    }

    public ExternalFlashIOCtrlParam(int i3, int i6, byte[] bArr) {
        this.op = i3;
        this.flag = i6;
        this.payload = bArr;
    }
}
