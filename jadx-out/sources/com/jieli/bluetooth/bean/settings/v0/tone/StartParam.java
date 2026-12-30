package com.jieli.bluetooth.bean.settings.v0.tone;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class StartParam extends Param {
    public static final Parcelable.Creator<StartParam> CREATOR = new Parcelable.Creator<StartParam>() { // from class: com.jieli.bluetooth.bean.settings.v0.tone.StartParam.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StartParam createFromParcel(Parcel parcel) {
            return new StartParam(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StartParam[] newArray(int i3) {
            return new StartParam[i3];
        }
    };
    private short crc;
    private int devHandle;
    private int fileSize;
    private String filename;

    public StartParam(byte[] bArr) {
        super(1, bArr);
    }

    private static byte[] toPayload(int i3, int i6, short s4, String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.intToBigBytes(i3));
            byteArrayOutputStream.write(CHexConver.intToBigBytes(i6));
            byteArrayOutputStream.write(CHexConver.shortToBigBytes(s4));
            int length = str == null ? 0 : str.getBytes().length;
            byteArrayOutputStream.write(length);
            if (length > 0) {
                byteArrayOutputStream.write(str.getBytes());
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.jieli.bluetooth.bean.settings.v0.tone.Param, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public short getCrc() {
        return this.crc;
    }

    public int getDevHandle() {
        return this.devHandle;
    }

    public int getFileSize() {
        return this.fileSize;
    }

    public String getFilename() {
        return this.filename;
    }

    @Override // com.jieli.bluetooth.bean.settings.v0.tone.Param, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 11) {
            return 0;
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
        this.devHandle = byteBufferOrder.getInt();
        this.fileSize = byteBufferOrder.getInt();
        this.crc = byteBufferOrder.getShort();
        int iMin = Math.min(CHexConver.byteToInt(byteBufferOrder.get()), byteBufferOrder.remaining());
        int iPosition = byteBufferOrder.position();
        if (iMin > 0) {
            byte[] bArr2 = new byte[iMin];
            byteBufferOrder.get(bArr2);
            try {
                this.filename = new String(bArr2).trim();
                return iPosition + iMin;
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
        return iPosition;
    }

    @Override // com.jieli.bluetooth.bean.settings.v0.tone.Param
    public String toString() {
        StringBuilder sb = new StringBuilder("StartParam{devHandle=");
        sb.append(this.devHandle);
        sb.append(", fileSize=");
        sb.append(this.fileSize);
        sb.append(", crc=");
        sb.append((int) this.crc);
        sb.append(", filename='");
        return n.m(sb, this.filename, "'}");
    }

    @Override // com.jieli.bluetooth.bean.settings.v0.tone.Param, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeInt(this.devHandle);
        parcel.writeInt(this.fileSize);
        parcel.writeInt(this.crc);
        parcel.writeString(this.filename);
    }

    public StartParam(int i3, int i6, short s4, String str) {
        super(1, toPayload(i3, i6, s4, str));
        this.devHandle = i3;
        this.fileSize = i6;
        this.crc = s4;
        this.filename = str;
    }

    public StartParam(Parcel parcel) {
        super(parcel);
        this.devHandle = parcel.readInt();
        this.fileSize = parcel.readInt();
        this.crc = (short) parcel.readInt();
        this.filename = parcel.readString();
    }
}
