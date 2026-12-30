package com.jieli.bluetooth.bean.settings.v0;

import a3.n;
import android.bluetooth.BluetoothAdapter;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.tool.ParseHelper;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class DeviceState implements IDataOp, Parcelable {
    public static final Parcelable.Creator<DeviceState> CREATOR = new Parcelable.Creator<DeviceState>() { // from class: com.jieli.bluetooth.bean.settings.v0.DeviceState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceState createFromParcel(Parcel parcel) {
            return new DeviceState(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceState[] newArray(int i3) {
            return new DeviceState[i3];
        }
    };
    public static final String INVALID_ADDRESS = "00:00:00:00:00:00";
    private String bleAddress;
    private String classAddress;
    private int connectWay;
    private int state;
    private int type;

    public DeviceState(byte[] bArr) {
        parseData(bArr);
    }

    public static boolean isValidAddress(String str) {
        if (BluetoothAdapter.checkBluetoothAddress(str)) {
            return !INVALID_ADDRESS.equals(str);
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBleAddress() {
        return this.bleAddress;
    }

    public String getClassAddress() {
        return this.classAddress;
    }

    public int getConnectWay() {
        return this.connectWay;
    }

    public int getState() {
        return this.state;
    }

    public int getType() {
        return this.type;
    }

    public boolean isOnlyBle() {
        return isValidAddress(this.bleAddress) && !isValidAddress(this.classAddress);
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 15) {
            return 0;
        }
        this.type = CHexConver.byteToInt(bArr[0]);
        byte[] bArr2 = new byte[6];
        System.arraycopy(bArr, 1, bArr2, 0, 6);
        this.classAddress = ParseHelper.hexDataCovetToAddress(bArr2);
        byte[] bArr3 = new byte[6];
        System.arraycopy(bArr, 7, bArr3, 0, 6);
        this.bleAddress = ParseHelper.hexDataCovetToAddress(bArr3);
        this.state = CHexConver.byteToInt(bArr[13]);
        this.connectWay = CHexConver.checkBitValue(bArr[14], 0) ? 1 : 0;
        return 15;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.type);
            byte[] bArrAddressCovertToByteArray = BluetoothUtil.addressCovertToByteArray(this.classAddress);
            if (bArrAddressCovertToByteArray == null) {
                bArrAddressCovertToByteArray = new byte[6];
            }
            byteArrayOutputStream.write(bArrAddressCovertToByteArray);
            byte[] bArrAddressCovertToByteArray2 = BluetoothUtil.addressCovertToByteArray(this.bleAddress);
            if (bArrAddressCovertToByteArray2 == null) {
                bArrAddressCovertToByteArray2 = new byte[6];
            }
            byteArrayOutputStream.write(bArrAddressCovertToByteArray2);
            byteArrayOutputStream.write(this.state);
            boolean z4 = true;
            if (this.connectWay != 1) {
                z4 = false;
            }
            byteArrayOutputStream.write(CHexConver.setBitValue((byte) 0, 0, z4));
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e7) {
            throw new RuntimeException(e7);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DeviceState{type=");
        sb.append(this.type);
        sb.append(", classAddress='");
        sb.append(this.classAddress);
        sb.append("', bleAddress='");
        sb.append(this.bleAddress);
        sb.append("', state=");
        sb.append(this.state);
        sb.append(", connectWay=");
        return n.k(sb, this.connectWay, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.type);
        parcel.writeString(this.classAddress);
        parcel.writeString(this.bleAddress);
        parcel.writeInt(this.state);
        parcel.writeInt(this.connectWay);
    }

    public DeviceState(int i3, String str, String str2, int i6, int i7) {
        this.type = i3;
        this.classAddress = str;
        this.bleAddress = str2;
        this.state = i6;
        this.connectWay = i7;
    }

    public DeviceState(Parcel parcel) {
        this.type = parcel.readInt();
        this.classAddress = parcel.readString();
        this.bleAddress = parcel.readString();
        this.state = parcel.readInt();
        this.connectWay = parcel.readInt();
    }
}
