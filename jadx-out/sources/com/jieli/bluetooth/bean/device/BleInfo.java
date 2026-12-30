package com.jieli.bluetooth.bean.device;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class BleInfo implements IDataOp, Parcelable {
    public static final Parcelable.Creator<BleInfo> CREATOR = new Parcelable.Creator<BleInfo>() { // from class: com.jieli.bluetooth.bean.device.BleInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BleInfo createFromParcel(Parcel parcel) {
            return new BleInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BleInfo[] newArray(int i3) {
            return new BleInfo[i3];
        }
    };
    private String bleAddr;
    private boolean bleOnly;
    private boolean isBLEToSppWay;
    private boolean isLeAudioConnected;
    private boolean isSupportLeAudio;

    public BleInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBleAddr() {
        return this.bleAddr;
    }

    public boolean isBLEToSppWay() {
        return this.isBLEToSppWay;
    }

    public boolean isBleOnly() {
        return this.bleOnly;
    }

    public boolean isLeAudioConnected() {
        return this.isLeAudioConnected;
    }

    public boolean isSupportLeAudio() {
        return this.isSupportLeAudio;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return 0;
        }
        if (bArr.length < 7) {
            return -1;
        }
        this.bleOnly = CHexConver.byteToInt(bArr[0]) == 1;
        byte[] bArr2 = new byte[6];
        System.arraycopy(bArr, 1, bArr2, 0, 6);
        this.bleAddr = BluetoothUtil.hexDataCovetToAddress(bArr2);
        if (7 >= bArr.length) {
            return 7;
        }
        byte b3 = bArr[7];
        this.isBLEToSppWay = CHexConver.checkBitValue(b3, 0);
        this.isSupportLeAudio = CHexConver.checkBitValue(b3, 1);
        this.isLeAudioConnected = CHexConver.checkBitValue(b3, 2);
        return 8;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        byte[] bArrAddressCovertToByteArray = BluetoothUtil.addressCovertToByteArray(this.bleAddr);
        if (bArrAddressCovertToByteArray == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.bleOnly ? 1 : 0);
            byteArrayOutputStream.write(bArrAddressCovertToByteArray);
            byteArrayOutputStream.write(CHexConver.setBitValue(CHexConver.setBitValue(CHexConver.setBitValue((byte) 0, 0, this.isBLEToSppWay), 1, this.isSupportLeAudio), 2, this.isLeAudioConnected));
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BleInfo{bleAddr='");
        sb.append(this.bleAddr);
        sb.append("', bleOnly=");
        sb.append(this.bleOnly);
        sb.append(", isBLEToSppWay=");
        sb.append(this.isBLEToSppWay);
        sb.append(", isSupportLeAudio=");
        sb.append(this.isSupportLeAudio);
        sb.append(", isLeAudioConnected=");
        return n.n(sb, this.isLeAudioConnected, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.bleAddr);
        parcel.writeByte(this.bleOnly ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isBLEToSppWay ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isSupportLeAudio ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isLeAudioConnected ? (byte) 1 : (byte) 0);
    }

    public BleInfo(byte[] bArr) {
        parseData(bArr);
    }

    public BleInfo(String str, boolean z4, boolean z6, boolean z7, boolean z8) {
        this.bleAddr = str;
        this.bleOnly = z4;
        this.isBLEToSppWay = z6;
        this.isSupportLeAudio = z7;
        this.isLeAudioConnected = z8;
    }

    public BleInfo(Parcel parcel) {
        this.bleAddr = parcel.readString();
        this.bleOnly = parcel.readByte() != 0;
        this.isBLEToSppWay = parcel.readByte() != 0;
        this.isSupportLeAudio = parcel.readByte() != 0;
        this.isLeAudioConnected = parcel.readByte() != 0;
    }
}
