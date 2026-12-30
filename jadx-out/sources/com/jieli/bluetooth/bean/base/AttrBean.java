package com.jieli.bluetooth.bean.base;

import a3.n;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class AttrBean implements IDataOp {
    private byte[] attrData;
    private byte type;

    public byte[] getAttrData() {
        return this.attrData;
    }

    public byte[] getData() {
        return toData();
    }

    public byte getType() {
        return this.type;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr != null && bArr.length >= 1) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int iByteToInt = CHexConver.byteToInt(byteBufferWrap.get());
            if (iByteToInt >= 1 && iByteToInt <= byteBufferWrap.remaining()) {
                setType(byteBufferWrap.get());
                byte[] bArr2 = new byte[iByteToInt - 1];
                byteBufferWrap.get(bArr2);
                setAttrData(bArr2);
                return byteBufferWrap.position();
            }
        }
        return 0;
    }

    public void setAttrData(byte[] bArr) {
        this.attrData = bArr;
    }

    public void setType(byte b3) {
        this.type = b3;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = this.attrData;
            int length = bArr == null ? 0 : bArr.length;
            byteArrayOutputStream.write(length + 1);
            byteArrayOutputStream.write(this.type);
            if (length > 0) {
                byteArrayOutputStream.write(this.attrData);
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AttrBean{type=");
        sb.append((int) this.type);
        sb.append(", attrData=");
        return n.o(this.attrData, sb, '}');
    }
}
