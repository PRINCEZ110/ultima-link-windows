package com.jieli.bluetooth.bean.device;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommonUtil;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class Version implements IDataOp, Parcelable {
    public static final Parcelable.Creator<Version> CREATOR = new Parcelable.Creator<Version>() { // from class: com.jieli.bluetooth.bean.device.Version.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Version createFromParcel(Parcel parcel) {
            return new Version(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Version[] newArray(int i3) {
            return new Version[i3];
        }
    };
    private int versionCode;
    private String versionName;

    public Version() {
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
        if (bArr == null || bArr.length < 2) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        short s4 = byteBufferWrap.getShort();
        this.versionCode = s4;
        this.versionName = CommonUtil.formatString("%d.%d.%d.%d", Integer.valueOf((s4 >> 12) & 15), Integer.valueOf((s4 >> 8) & 15), Integer.valueOf((s4 >> 4) & 15), Integer.valueOf(s4 & 15));
        return byteBufferWrap.position();
    }

    public Version setVersionCode(int i3) {
        this.versionCode = i3;
        return this;
    }

    public Version setVersionName(String str) {
        this.versionName = str;
        return this;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        return CHexConver.int2byte2(this.versionCode);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Version{versionName='");
        sb.append(this.versionName);
        sb.append("', versionCode=");
        return n.k(sb, this.versionCode, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.versionName);
        parcel.writeInt(this.versionCode);
    }

    public Version(Parcel parcel) {
        this.versionName = parcel.readString();
        this.versionCode = parcel.readInt();
    }
}
