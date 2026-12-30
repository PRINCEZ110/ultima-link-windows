package com.jieli.bluetooth.bean.response;

import a3.n;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class ExternalFlashMsgResponse extends CommonResponse implements IDataOp {
    private int blockSize;
    private int cluster;
    private int fatSize;
    private int flashSize;
    private String[] matchVersions = new String[0];
    private int receiveMtu;
    private int screenHeight;
    private int screenWidth;
    private int sysStatus;
    private int system;
    private int version;

    public int getBlockSize() {
        return this.blockSize;
    }

    public int getCluster() {
        return this.cluster;
    }

    public int getFatSize() {
        return this.fatSize;
    }

    public int getFlashSize() {
        return this.flashSize;
    }

    public String[] getMatchVersions() {
        return this.matchVersions;
    }

    public int getReceiveMtu() {
        return this.receiveMtu;
    }

    public int getScreenHeight() {
        return this.screenHeight;
    }

    public int getScreenWidth() {
        return this.screenWidth;
    }

    public int getSysStatus() {
        return this.sysStatus;
    }

    public int getSystem() {
        return this.system;
    }

    public int getVersion() {
        return this.version;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 18) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.flashSize = byteBufferWrap.getInt();
        this.fatSize = byteBufferWrap.getInt();
        this.system = CHexConver.byteToInt(byteBufferWrap.get());
        this.sysStatus = CHexConver.byteToInt(byteBufferWrap.get());
        this.version = byteBufferWrap.getShort();
        this.blockSize = byteBufferWrap.getShort();
        this.cluster = byteBufferWrap.getShort();
        int i3 = byteBufferWrap.getShort();
        if (i3 > byteBufferWrap.remaining()) {
            return 0;
        }
        byte[] bArr2 = new byte[i3];
        byteBufferWrap.get(bArr2);
        try {
            this.matchVersions = new String(bArr2).split(",");
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        if (byteBufferWrap.remaining() >= 2) {
            this.receiveMtu = byteBufferWrap.getShort();
        }
        if (byteBufferWrap.remaining() >= 2) {
            this.screenWidth = byteBufferWrap.getShort();
        }
        if (byteBufferWrap.remaining() >= 2) {
            this.screenHeight = byteBufferWrap.getShort();
        }
        return byteBufferWrap.position();
    }

    public ExternalFlashMsgResponse setBlockSize(int i3) {
        this.blockSize = i3;
        return this;
    }

    public ExternalFlashMsgResponse setCluster(int i3) {
        this.cluster = i3;
        return this;
    }

    public ExternalFlashMsgResponse setFatSize(int i3) {
        this.fatSize = i3;
        return this;
    }

    public ExternalFlashMsgResponse setFlashSize(int i3) {
        this.flashSize = i3;
        return this;
    }

    public ExternalFlashMsgResponse setMatchVersions(String[] strArr) {
        this.matchVersions = strArr;
        return this;
    }

    public ExternalFlashMsgResponse setReceiveMtu(int i3) {
        this.receiveMtu = i3;
        return this;
    }

    public ExternalFlashMsgResponse setScreenHeight(int i3) {
        this.screenHeight = i3;
        return this;
    }

    public ExternalFlashMsgResponse setScreenWidth(int i3) {
        this.screenWidth = i3;
        return this;
    }

    public ExternalFlashMsgResponse setSysStatus(int i3) {
        this.sysStatus = i3;
        return this;
    }

    public ExternalFlashMsgResponse setSystem(int i3) {
        this.system = i3;
        return this;
    }

    public ExternalFlashMsgResponse setVersion(int i3) {
        this.version = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.flashSize));
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.fatSize));
            byteArrayOutputStream.write(this.system);
            byteArrayOutputStream.write(this.sysStatus);
            byteArrayOutputStream.write(CHexConver.int2byte2(this.version));
            byteArrayOutputStream.write(CHexConver.int2byte2(this.blockSize));
            byteArrayOutputStream.write(CHexConver.int2byte2(this.cluster));
            StringBuilder sb = new StringBuilder();
            int i3 = 0;
            while (true) {
                String[] strArr = this.matchVersions;
                if (i3 >= strArr.length) {
                    break;
                }
                sb.append(strArr[i3]);
                if (i3 != this.matchVersions.length - 1) {
                    sb.append(",");
                }
                i3++;
            }
            byte[] bytes = sb.toString().getBytes();
            byteArrayOutputStream.write(CHexConver.int2byte2(bytes.length));
            byteArrayOutputStream.write(bytes);
            byteArrayOutputStream.write(CHexConver.int2byte2(this.receiveMtu));
            byteArrayOutputStream.write(CHexConver.int2byte2(this.screenWidth));
            byteArrayOutputStream.write(CHexConver.int2byte2(this.screenHeight));
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        StringBuilder sb = new StringBuilder("ExternalFlashMsgResponse{flashSize=");
        sb.append(this.flashSize);
        sb.append(", fatSize=");
        sb.append(this.fatSize);
        sb.append(", system=");
        sb.append(this.system);
        sb.append(", sysStatus=");
        sb.append(this.sysStatus);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", blockSize=");
        sb.append(this.blockSize);
        sb.append(", cluster=");
        sb.append(this.cluster);
        sb.append(", matchVersions=");
        sb.append(Arrays.toString(this.matchVersions));
        sb.append(", receiveMtu=");
        sb.append(this.receiveMtu);
        sb.append(", screenWidth=");
        sb.append(this.screenWidth);
        sb.append(", screenHeight=");
        return n.k(sb, this.screenHeight, '}');
    }
}
