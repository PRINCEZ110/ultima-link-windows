package com.jieli.bluetooth.bean.parameter.flash;

import a3.n;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class CreateFlashFileParam extends ExternalFlashIOCtrlParam {
    private String filePath;
    private int fileSize;

    public CreateFlashFileParam() {
        this(0, 0, "");
    }

    private static byte[] buildPayload(int i3, int i6, String str) {
        if (i3 == 0) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.intToBigBytes(i6));
            byteArrayOutputStream.write(str.getBytes());
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String getFilePath() {
        return this.filePath;
    }

    public int getFileSize() {
        return this.fileSize;
    }

    @Override // com.jieli.bluetooth.bean.parameter.flash.ExternalFlashIOCtrlParam, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0) {
            if (getOp() != 2) {
                return 0;
            }
            if (getFlag() != 0) {
                byte[] payload = getPayload();
                if (payload.length < 4) {
                    return 0;
                }
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(payload);
                this.fileSize = byteBufferWrap.getInt();
                byte[] bArr2 = new byte[byteBufferWrap.remaining()];
                if (!byteBufferWrap.hasRemaining()) {
                    this.filePath = "";
                    return data;
                }
                byteBufferWrap.get(bArr2);
                try {
                    this.filePath = new String(bArr2).trim();
                    return data;
                } catch (Exception e7) {
                    e7.printStackTrace();
                    this.filePath = "";
                    return data;
                }
            }
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.parameter.flash.ExternalFlashIOCtrlParam, com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("CreateFlashFileParam{flag=");
        sb.append(getFlag());
        sb.append(", fileSize=");
        sb.append(this.fileSize);
        sb.append(", filePath='");
        return n.m(sb, this.filePath, "'}");
    }

    public CreateFlashFileParam(int i3, String str) {
        this(1, i3, str);
    }

    public CreateFlashFileParam(int i3, int i6, String str) {
        super(2, i3, buildPayload(i3, i6, str));
        this.fileSize = i6;
        this.filePath = str;
    }
}
