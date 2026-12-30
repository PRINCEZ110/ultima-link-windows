package com.jieli.bluetooth.bean.device.double_connect;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class DoubleConnectionState implements Parcelable {
    public static final Parcelable.Creator<DoubleConnectionState> CREATOR = new Parcelable.Creator<DoubleConnectionState>() { // from class: com.jieli.bluetooth.bean.device.double_connect.DoubleConnectionState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DoubleConnectionState createFromParcel(Parcel parcel) {
            return new DoubleConnectionState(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DoubleConnectionState[] newArray(int i3) {
            return new DoubleConnectionState[i3];
        }
    };
    private String btAddress;
    private boolean isOn;
    private int version;

    public DoubleConnectionState() {
        this.version = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBtAddress() {
        return this.btAddress;
    }

    public int getVersion() {
        return this.version;
    }

    public boolean isOn() {
        return this.isOn;
    }

    public void parseStateData(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        this.version = CHexConver.byteToInt(bArr[0]);
        int i3 = 1;
        if (bArr.length > 1) {
            this.isOn = CHexConver.byteToInt(bArr[1]) == 1;
            i3 = 2;
        }
        if (bArr.length >= i3 + 6) {
            byte[] bArr2 = new byte[6];
            System.arraycopy(bArr, i3, bArr2, 0, 6);
            this.btAddress = BluetoothUtil.hexDataCovetToAddress(bArr2);
        }
    }

    public DoubleConnectionState setBtAddress(String str) {
        this.btAddress = str;
        return this;
    }

    public DoubleConnectionState setOn(boolean z4) {
        this.isOn = z4;
        return this;
    }

    public DoubleConnectionState setVersion(int i3) {
        this.version = i3;
        return this;
    }

    public byte[] toData() {
        byte[] bArrAddressCovertToByteArray;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write((byte) this.version);
        byteArrayOutputStream.write(this.isOn ? (byte) 1 : (byte) 0);
        try {
            String str = this.btAddress;
            if (str != null && (bArrAddressCovertToByteArray = BluetoothUtil.addressCovertToByteArray(str)) != null && bArrAddressCovertToByteArray.length == 6) {
                byteArrayOutputStream.write(bArrAddressCovertToByteArray);
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DoubleConnectionState{version=");
        sb.append(this.version);
        sb.append(", isOn=");
        sb.append(this.isOn);
        sb.append(", btAddress='");
        return n.m(sb, this.btAddress, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.version);
        parcel.writeByte(this.isOn ? (byte) 1 : (byte) 0);
        parcel.writeString(this.btAddress);
    }

    public DoubleConnectionState(Parcel parcel) {
        this.version = 0;
        this.version = parcel.readInt();
        this.isOn = parcel.readByte() != 0;
        this.btAddress = parcel.readString();
    }
}
