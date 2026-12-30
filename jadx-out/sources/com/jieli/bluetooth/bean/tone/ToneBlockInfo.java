package com.jieli.bluetooth.bean.tone;

import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ToneBlockInfo implements IDataOp {
    private int blockSize;
    private String fileName;
    private int maxNum;
    private List<ToneInfo> tones;
    private int version;

    public ToneBlockInfo() {
    }

    public int getBlockSize() {
        return this.blockSize;
    }

    public String getFileName() {
        return this.fileName;
    }

    public int getMaxNum() {
        return this.maxNum;
    }

    public List<ToneInfo> getTones() {
        return this.tones;
    }

    public int getVersion() {
        return this.version;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        this.tones = new ArrayList();
        if (bArr != null) {
            int i3 = 7;
            if (bArr.length >= 7) {
                this.version = CHexConver.byteToInt(bArr[0]);
                this.blockSize = CHexConver.bytesToInt(bArr, 1, 4);
                this.maxNum = CHexConver.byteToInt(bArr[5]);
                int iByteToInt = CHexConver.byteToInt(bArr[6]);
                int i6 = iByteToInt + 7;
                if (i6 <= bArr.length) {
                    try {
                        this.fileName = new String(bArr, 7, iByteToInt).trim();
                        i3 = i6;
                    } catch (Exception e7) {
                        e7.printStackTrace();
                        return 7;
                    }
                }
                if (i3 < bArr.length) {
                    int length = bArr.length - i3;
                    byte[] bArr2 = new byte[length];
                    System.arraycopy(bArr, i3, bArr2, 0, length);
                    i3 += length;
                    this.tones.clear();
                    int i7 = 0;
                    while (i7 < length) {
                        int i8 = length - i7;
                        byte[] bArr3 = new byte[i8];
                        System.arraycopy(bArr2, i7, bArr3, 0, i8);
                        ToneInfo toneInfo = new ToneInfo();
                        int data = toneInfo.parseData(bArr3);
                        if (data <= 0) {
                            break;
                        }
                        this.tones.add(toneInfo);
                        i7 += data;
                    }
                }
                return i3;
            }
        }
        return 0;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.version);
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.blockSize));
            byteArrayOutputStream.write(this.maxNum);
            String str = this.fileName;
            int length = str == null ? 0 : str.getBytes().length;
            byteArrayOutputStream.write(length);
            if (length > 0) {
                byteArrayOutputStream.write(this.fileName.getBytes());
            }
            List<ToneInfo> list = this.tones;
            if (list != null) {
                Iterator<ToneInfo> it = list.iterator();
                while (it.hasNext()) {
                    byteArrayOutputStream.write(it.next().toData());
                }
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public ToneBlockInfo(int i3, int i6, int i7, String str, List<ToneInfo> list) {
        this.version = i3;
        this.blockSize = i6;
        this.maxNum = i7;
        this.fileName = str;
        this.tones = list;
    }
}
