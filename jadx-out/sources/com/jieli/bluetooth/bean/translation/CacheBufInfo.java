package com.jieli.bluetooth.bean.translation;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.exception.ParseDataException;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class CacheBufInfo implements IDataOp, Parcelable {
    public static final Parcelable.Creator<CacheBufInfo> CREATOR = new Parcelable.Creator<CacheBufInfo>() { // from class: com.jieli.bluetooth.bean.translation.CacheBufInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CacheBufInfo createFromParcel(Parcel parcel) {
            return new CacheBufInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CacheBufInfo[] newArray(int i3) {
            return new CacheBufInfo[i3];
        }
    };
    private int leftSize;
    private int source;

    public CacheBufInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getLeftSize() {
        return this.leftSize;
    }

    public int getSource() {
        return this.source;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 5) {
            return -1;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        setSource(CHexConver.byteToInt(byteBufferWrap.get()));
        setLeftSize(byteBufferWrap.getInt());
        return byteBufferWrap.position();
    }

    public CacheBufInfo setLeftSize(int i3) {
        this.leftSize = i3;
        return this;
    }

    public CacheBufInfo setSource(int i3) {
        this.source = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.source);
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.leftSize));
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CacheBufInfo{source=");
        sb.append(this.source);
        sb.append(", leftSize=");
        return n.k(sb, this.leftSize, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.source);
        parcel.writeInt(this.leftSize);
    }

    public CacheBufInfo(byte[] bArr) throws ParseDataException {
        int data = parseData(bArr);
        if (data <= 0) {
            throw new ParseDataException(data);
        }
    }

    public CacheBufInfo(Parcel parcel) {
        this.source = parcel.readInt();
        this.leftSize = parcel.readInt();
    }
}
