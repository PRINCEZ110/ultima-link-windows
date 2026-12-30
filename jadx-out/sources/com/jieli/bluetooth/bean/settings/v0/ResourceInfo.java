package com.jieli.bluetooth.bean.settings.v0;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommonUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ResourceInfo implements IDataOp, Parcelable {
    public static final String ANIM_NAME_PREFIX = "ANI";
    public static final Parcelable.Creator<ResourceInfo> CREATOR = new Parcelable.Creator<ResourceInfo>() { // from class: com.jieli.bluetooth.bean.settings.v0.ResourceInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ResourceInfo createFromParcel(Parcel parcel) {
            return new ResourceInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ResourceInfo[] newArray(int i3) {
            return new ResourceInfo[i3];
        }
    };
    public static final String CUSTOM_SCREEN_NAME = "VIE_CST";
    public static final String CUSTOM_WALLPAPER_NAME = "csbg_x";
    public static final String SCREEN_NAME_PREFIX = "VIE";
    public static final String WALLPAPER_NAME_PREFIX = "csbg";
    private int cluster;
    private short crc;
    private int devHandle;
    private String filePath;

    public ResourceInfo(byte[] bArr) {
        parseData(bArr);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCluster() {
        return this.cluster;
    }

    public short getCrc() {
        return this.crc;
    }

    public int getDevHandle() {
        return this.devHandle;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public String getFilename() {
        int i3;
        String filePath = getFilePath();
        if (filePath == null) {
            return null;
        }
        int iLastIndexOf = filePath.lastIndexOf("/");
        return (iLastIndexOf <= -1 || (i3 = iLastIndexOf + 1) >= filePath.length()) ? filePath : filePath.substring(i3);
    }

    public boolean isInvalid() {
        if (this.cluster != 0 || this.crc != 0) {
            return false;
        }
        String str = this.filePath;
        return str == null || str.isEmpty();
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 12) {
            return 0;
        }
        this.devHandle = CHexConver.bytesToInt(bArr, 0, 4);
        this.cluster = CHexConver.bytesToInt(bArr, 4, 4);
        this.crc = CHexConver.bytesToShort(bArr, 8);
        int iBytesToInt = CHexConver.bytesToInt(bArr, 10, 2);
        int i3 = iBytesToInt + 12;
        if (i3 > bArr.length) {
            this.filePath = "";
            return 12;
        }
        try {
            this.filePath = new String(bArr, 12, iBytesToInt);
            return i3;
        } catch (Exception e7) {
            e7.printStackTrace();
            this.filePath = "";
            return 12;
        }
    }

    public ResourceInfo setCrc(short s4) {
        this.crc = s4;
        return this;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.devHandle));
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.cluster));
            byteArrayOutputStream.write(CHexConver.shortToBigBytes(this.crc));
            byteArrayOutputStream.write(CHexConver.int2byte2(this.filePath.getBytes().length));
            byteArrayOutputStream.write(this.filePath.getBytes());
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e7) {
            throw new RuntimeException(e7);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ResourceInfo{devHandle=");
        sb.append(this.devHandle);
        sb.append(", cluster=");
        sb.append(this.cluster);
        sb.append(", crc=");
        sb.append(CommonUtil.formatInt(this.crc));
        sb.append(", filePath='");
        return n.m(sb, this.filePath, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.devHandle);
        parcel.writeInt(this.cluster);
        parcel.writeInt(this.crc);
        parcel.writeString(this.filePath);
    }

    public ResourceInfo(int i3, String str) {
        this(i3, 0, (short) 0, str);
    }

    public ResourceInfo(int i3, int i6, short s4, String str) {
        this.devHandle = i3;
        this.cluster = i6;
        this.crc = s4;
        this.filePath = str;
    }

    public ResourceInfo(Parcel parcel) {
        this.devHandle = parcel.readInt();
        this.cluster = parcel.readInt();
        this.crc = (short) parcel.readInt();
        this.filePath = parcel.readString();
    }
}
