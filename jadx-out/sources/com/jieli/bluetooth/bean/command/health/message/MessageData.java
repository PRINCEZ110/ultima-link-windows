package com.jieli.bluetooth.bean.command.health.message;

import a3.n;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class MessageData extends BaseInfo {
    private byte[] data;
    private int seq;

    public MessageData(byte[] bArr) {
        super(bArr);
    }

    private static byte[] beanToData(int i3, byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(i3);
            if (bArr != null) {
                byteArrayOutputStream.write(bArr);
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public byte[] getData() {
        return this.data;
    }

    public int getSeq() {
        return this.seq;
    }

    @Override // com.jieli.bluetooth.bean.command.health.message.BaseInfo, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        byte[] messageData;
        this.seq = -1;
        this.data = new byte[0];
        int data = super.parseData(bArr);
        if (data > 0 && (messageData = getMessageData()) != null && messageData.length != 0) {
            this.seq = CHexConver.byteToInt(messageData[0]);
            if (messageData.length > 1) {
                int length = messageData.length - 1;
                byte[] bArr2 = new byte[length];
                this.data = bArr2;
                System.arraycopy(messageData, 1, bArr2, 0, length);
            }
        }
        return data;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MessageData{seq=");
        sb.append(this.seq);
        sb.append(", data=");
        return n.o(this.data, sb, '}');
    }

    public MessageData(int i3, byte[] bArr) {
        super(2, 0, beanToData(i3, bArr));
        this.seq = i3;
        this.data = bArr;
    }
}
