package com.jieli.bluetooth.bean.device;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class FileOpConfiguration implements IDataOp, Parcelable {
    public static final int BIT_SUPPORT_FILE_BY_NAME_WITH_DEV = 1;
    public static final int BIT_SUPPORT_PACKET_CRC = 0;
    public static final int BIT_SUPPORT_SMALL_FILE_TRANSFER = 2;
    public static final Parcelable.Creator<FileOpConfiguration> CREATOR = new Parcelable.Creator<FileOpConfiguration>() { // from class: com.jieli.bluetooth.bean.device.FileOpConfiguration.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FileOpConfiguration createFromParcel(Parcel parcel) {
            return new FileOpConfiguration(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FileOpConfiguration[] newArray(int i3) {
            return new FileOpConfiguration[i3];
        }
    };
    private boolean supportFileByNameWithDev;
    private boolean supportPackageCrc16;
    private boolean supportSmallFileTransfer;

    public FileOpConfiguration() {
        this.supportPackageCrc16 = false;
        this.supportFileByNameWithDev = false;
        this.supportSmallFileTransfer = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isSupportFileByNameWithDev() {
        return this.supportFileByNameWithDev;
    }

    public boolean isSupportPackageCrc16() {
        return this.supportPackageCrc16;
    }

    public boolean isSupportSmallFileTransfer() {
        return this.supportSmallFileTransfer;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return 0;
        }
        if (bArr.length < 4) {
            return -1;
        }
        int iBytesToInt = CHexConver.bytesToInt(bArr);
        this.supportPackageCrc16 = CHexConver.readBitValue(iBytesToInt, 0);
        this.supportFileByNameWithDev = CHexConver.readBitValue(iBytesToInt, 1);
        this.supportSmallFileTransfer = CHexConver.readBitValue(iBytesToInt, 2);
        return 4;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.intToBigBytes(CHexConver.writeBitValue(CHexConver.writeBitValue(CHexConver.writeBitValue(0, 0, this.supportPackageCrc16), 1, this.supportFileByNameWithDev), 2, this.supportSmallFileTransfer)));
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FileOpConfiguration{supportPackageCrc16=");
        sb.append(this.supportPackageCrc16);
        sb.append(", supportFileByNameWithDev=");
        sb.append(this.supportFileByNameWithDev);
        sb.append(", supportSmallFileTransfer=");
        return n.n(sb, this.supportSmallFileTransfer, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByte(this.supportPackageCrc16 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.supportFileByNameWithDev ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.supportSmallFileTransfer ? (byte) 1 : (byte) 0);
    }

    public FileOpConfiguration(Parcel parcel) {
        this.supportPackageCrc16 = false;
        this.supportFileByNameWithDev = false;
        this.supportSmallFileTransfer = false;
        this.supportPackageCrc16 = parcel.readByte() != 0;
        this.supportFileByNameWithDev = parcel.readByte() != 0;
        this.supportSmallFileTransfer = parcel.readByte() != 0;
    }
}
