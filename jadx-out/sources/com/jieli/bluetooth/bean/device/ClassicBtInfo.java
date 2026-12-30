package com.jieli.bluetooth.bean.device;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class ClassicBtInfo implements IDataOp, Parcelable {
    public static final Parcelable.Creator<ClassicBtInfo> CREATOR = new Parcelable.Creator<ClassicBtInfo>() { // from class: com.jieli.bluetooth.bean.device.ClassicBtInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ClassicBtInfo createFromParcel(Parcel parcel) {
            return new ClassicBtInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ClassicBtInfo[] newArray(int i3) {
            return new ClassicBtInfo[i3];
        }
    };
    private String edrAddr;
    private int edrProfile;
    private int edrStatus;

    public ClassicBtInfo() {
        this.edrProfile = 0;
        this.edrStatus = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getEdrAddr() {
        return this.edrAddr;
    }

    public int getEdrProfile() {
        return this.edrProfile;
    }

    public int getEdrStatus() {
        return this.edrStatus;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 8) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byte[] bArr2 = new byte[6];
        byteBufferWrap.get(bArr2);
        setEdrAddr(CHexConver.hexDataCovetToAddress(bArr2)).setEdrProfile(CHexConver.byteToInt(byteBufferWrap.get())).setEdrStatus(CHexConver.byteToInt(byteBufferWrap.get()));
        return byteBufferWrap.position();
    }

    public ClassicBtInfo setEdrAddr(String str) {
        this.edrAddr = str;
        return this;
    }

    public ClassicBtInfo setEdrProfile(int i3) {
        this.edrProfile = i3;
        return this;
    }

    public ClassicBtInfo setEdrStatus(int i3) {
        this.edrStatus = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            if (CHexConver.checkBluetoothAddress(this.edrAddr)) {
                byteArrayOutputStream.write(CHexConver.addressCovertToByteArray(this.edrAddr));
                byteArrayOutputStream.write(this.edrProfile);
                byteArrayOutputStream.write(this.edrStatus);
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ClassicBtInfo{edrAddr='");
        sb.append(this.edrAddr);
        sb.append("', edrProfile=");
        sb.append(this.edrProfile);
        sb.append(", edrStatus=");
        return n.k(sb, this.edrStatus, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.edrAddr);
        parcel.writeInt(this.edrProfile);
        parcel.writeInt(this.edrStatus);
    }

    public ClassicBtInfo(Parcel parcel) {
        this.edrProfile = 0;
        this.edrStatus = 0;
        this.edrAddr = parcel.readString();
        this.edrProfile = parcel.readInt();
        this.edrStatus = parcel.readInt();
    }
}
