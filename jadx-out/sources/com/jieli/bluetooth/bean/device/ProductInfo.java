package com.jieli.bluetooth.bean.device;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.constant.BluetoothConstant;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class ProductInfo implements IDataOp, Parcelable {
    public static final Parcelable.Creator<ProductInfo> CREATOR = new Parcelable.Creator<ProductInfo>() { // from class: com.jieli.bluetooth.bean.device.ProductInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProductInfo createFromParcel(Parcel parcel) {
            return new ProductInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProductInfo[] newArray(int i3) {
            return new ProductInfo[i3];
        }
    };
    private int pid;
    private int uid;
    private int vid;

    public ProductInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getPid() {
        return this.pid;
    }

    public int getUid() {
        return this.uid;
    }

    public int getVid() {
        return this.vid;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (bArr.length == 4) {
            setVid(BluetoothConstant.JL_VID).setUid(byteBufferWrap.getShort()).setPid(byteBufferWrap.getShort());
        } else {
            setVid(byteBufferWrap.getShort()).setPid(byteBufferWrap.getShort()).setUid(byteBufferWrap.getShort());
        }
        return byteBufferWrap.position();
    }

    public ProductInfo setPid(int i3) {
        this.pid = i3;
        return this;
    }

    public ProductInfo setUid(int i3) {
        this.uid = i3;
        return this;
    }

    public ProductInfo setVid(int i3) {
        this.vid = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.int2byte2(this.vid));
            byteArrayOutputStream.write(CHexConver.int2byte2(this.pid));
            byteArrayOutputStream.write(CHexConver.int2byte2(this.uid));
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ProductInfo{vid=");
        sb.append(this.vid);
        sb.append(", pid=");
        sb.append(this.pid);
        sb.append(", uid=");
        return n.k(sb, this.uid, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.vid);
        parcel.writeInt(this.pid);
        parcel.writeInt(this.uid);
    }

    public ProductInfo(Parcel parcel) {
        this.vid = parcel.readInt();
        this.pid = parcel.readInt();
        this.uid = parcel.readInt();
    }
}
