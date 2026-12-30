package com.jieli.bluetooth.bean.device;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommonUtil;

/* JADX INFO: loaded from: classes.dex */
public class ProtocolVersion implements IDataOp, Parcelable {
    public static final Parcelable.Creator<ProtocolVersion> CREATOR = new Parcelable.Creator<ProtocolVersion>() { // from class: com.jieli.bluetooth.bean.device.ProtocolVersion.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProtocolVersion createFromParcel(Parcel parcel) {
            return new ProtocolVersion(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProtocolVersion[] newArray(int i3) {
            return new ProtocolVersion[i3];
        }
    };
    private int versionCode;
    private String versionName;

    public ProtocolVersion() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getVersionCode() {
        return this.versionCode;
    }

    public String getVersionName() {
        return this.versionName;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return 0;
        }
        byte b3 = bArr[0];
        this.versionCode = CHexConver.byteToInt(b3);
        this.versionName = CommonUtil.formatString("%d.%d", Integer.valueOf((b3 >> 4) & 15), Integer.valueOf(b3 & 15));
        return 1;
    }

    public ProtocolVersion setVersionCode(int i3) {
        this.versionCode = i3;
        return this;
    }

    public ProtocolVersion setVersionName(String str) {
        this.versionName = str;
        return this;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        return new byte[]{CHexConver.intToByte(this.versionCode)};
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ProtocolVersion{versionCode=");
        sb.append(this.versionCode);
        sb.append(", versionName='");
        return n.m(sb, this.versionName, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.versionCode);
        parcel.writeString(this.versionName);
    }

    public ProtocolVersion(Parcel parcel) {
        this.versionCode = parcel.readInt();
        this.versionName = parcel.readString();
    }
}
