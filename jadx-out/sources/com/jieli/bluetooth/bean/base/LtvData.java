package com.jieli.bluetooth.bean.base;

import a3.n;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LtvData implements IDataOp {
    public static final int VERSION_0 = 0;
    public static final int VERSION_1 = 1;
    private byte[] data;
    private int len;
    private int type;
    private final int version;

    public LtvData() {
        this(0, 0, new byte[0]);
    }

    public static List<LtvData> parseLTVData(byte[] bArr) {
        return parseLTVData(0, bArr);
    }

    public byte[] getData() {
        return this.data;
    }

    public int getLen() {
        return this.len;
    }

    public int getType() {
        return this.type;
    }

    public int getVersion() {
        return this.version;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 1 || (this.version != 0 && bArr.length < 2)) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        int iByteToInt = this.version == 0 ? CHexConver.byteToInt(byteBufferWrap.get()) : byteBufferWrap.getShort();
        if (iByteToInt >= 1 && iByteToInt <= byteBufferWrap.remaining()) {
            setLen(iByteToInt);
            setType(CHexConver.byteToInt(byteBufferWrap.get()));
            byte[] bArr2 = new byte[iByteToInt - 1];
            byteBufferWrap.get(bArr2);
            setData(bArr2);
            return byteBufferWrap.position();
        }
        return 0;
    }

    public LtvData setData(byte[] bArr) {
        this.data = bArr;
        return this;
    }

    public LtvData setLen(int i3) {
        this.len = i3;
        return this;
    }

    public LtvData setType(int i3) {
        this.type = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.len);
            if (this.version == 0) {
                byteArrayOutputStream.write(this.type);
            } else {
                byteArrayOutputStream.write(CHexConver.int2byte2(this.type));
            }
            byte[] bArr = this.data;
            if (bArr != null) {
                byteArrayOutputStream.write(bArr);
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LtvBean{version=");
        sb.append(this.version);
        sb.append(", len=");
        sb.append(this.len);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", data=");
        return n.o(this.data, sb, '}');
    }

    public LtvData(int i3) {
        this(i3, 0, 0, new byte[0]);
    }

    public static List<LtvData> parseLTVData(int i3, byte[] bArr) {
        LtvData ltvData;
        int data;
        if (bArr == null || bArr.length <= 1) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        int i6 = 0;
        while (i6 < bArr.length && (data = (ltvData = new LtvData(i3)).parseData(Arrays.copyOfRange(bArr, i6, bArr.length))) > 0) {
            i6 += data;
            arrayList.add(ltvData);
        }
        return arrayList;
    }

    public LtvData(int i3, byte[] bArr) {
        this((bArr == null ? 0 : bArr.length) + 1, i3, bArr);
    }

    public LtvData(int i3, int i6, byte[] bArr) {
        this(0, i3, i6, bArr);
    }

    public LtvData(int i3, int i6, int i7, byte[] bArr) {
        this.version = i3;
        this.len = i6;
        this.type = i7;
        this.data = bArr;
    }
}
