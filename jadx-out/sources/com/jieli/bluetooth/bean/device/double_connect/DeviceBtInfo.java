package com.jieli.bluetooth.bean.device.double_connect;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class DeviceBtInfo implements Parcelable {
    public static final Parcelable.Creator<DeviceBtInfo> CREATOR = new Parcelable.Creator<DeviceBtInfo>() { // from class: com.jieli.bluetooth.bean.device.double_connect.DeviceBtInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceBtInfo createFromParcel(Parcel parcel) {
            return new DeviceBtInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceBtInfo[] newArray(int i3) {
            return new DeviceBtInfo[i3];
        }
    };
    private String address;
    private String btName;
    private boolean isBind;

    public DeviceBtInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAddress() {
        return this.address;
    }

    public String getBtName() {
        return this.btName;
    }

    public boolean isBind() {
        return this.isBind;
    }

    public int parseData(byte[] bArr) {
        int iByteToInt;
        if (bArr == null || bArr.length == 0) {
            return 0;
        }
        this.isBind = CHexConver.byteToInt(bArr[0]) == 1;
        int i3 = 7;
        if (7 <= bArr.length) {
            byte[] bArr2 = new byte[6];
            System.arraycopy(bArr, 1, bArr2, 0, 6);
            this.address = BluetoothUtil.hexDataCovetToAddress(bArr2);
        } else {
            i3 = 1;
        }
        int i6 = i3 + 1;
        if (i6 > bArr.length || (iByteToInt = CHexConver.byteToInt(bArr[i3])) <= 0 || iByteToInt > bArr.length - 1) {
            return i3;
        }
        byte[] bArr3 = new byte[iByteToInt];
        System.arraycopy(bArr, i6, bArr3, 0, iByteToInt);
        int i7 = i6 + iByteToInt;
        try {
            this.btName = new String(bArr3).trim();
            return i7;
        } catch (Exception e7) {
            e7.printStackTrace();
            return i7;
        }
    }

    public DeviceBtInfo setAddress(String str) {
        this.address = str;
        return this;
    }

    public DeviceBtInfo setBind(boolean z4) {
        this.isBind = z4;
        return this;
    }

    public DeviceBtInfo setBtName(String str) {
        if (str != null) {
            try {
                byte[] bytes = str.getBytes();
                if (bytes.length > 60) {
                    str = new String(bytes, 0, 60);
                }
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
        this.btName = str;
        return this;
    }

    public byte[] toData() {
        byte[] bArrAddressCovertToByteArray;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.isBind ? 1 : 0);
            byte[] bArr = new byte[6];
            String str = this.address;
            if (str != null && (bArrAddressCovertToByteArray = BluetoothUtil.addressCovertToByteArray(str)) != null && bArrAddressCovertToByteArray.length == 6) {
                bArr = bArrAddressCovertToByteArray;
            }
            byteArrayOutputStream.write(bArr);
            String str2 = this.btName;
            if (str2 != null) {
                byteArrayOutputStream.write(str2.getBytes().length);
                byteArrayOutputStream.write(this.btName.getBytes());
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DeviceBtInfo{isBind=");
        sb.append(this.isBind);
        sb.append(", address='");
        sb.append(this.address);
        sb.append("', btName='");
        return n.m(sb, this.btName, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByte(this.isBind ? (byte) 1 : (byte) 0);
        parcel.writeString(this.address);
        parcel.writeString(this.btName);
    }

    public DeviceBtInfo(Parcel parcel) {
        this.isBind = parcel.readByte() != 0;
        this.address = parcel.readString();
        this.btName = parcel.readString();
    }
}
