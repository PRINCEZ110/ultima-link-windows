package com.jieli.bluetooth.bean.device;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class OTASettings implements IDataOp, Parcelable {
    public static final Parcelable.Creator<OTASettings> CREATOR = new Parcelable.Creator<OTASettings>() { // from class: com.jieli.bluetooth.bean.device.OTASettings.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OTASettings createFromParcel(Parcel parcel) {
            return new OTASettings(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OTASettings[] newArray(int i3) {
            return new OTASettings[i3];
        }
    };
    private boolean isNeedBootLoader;
    private boolean isSupportDoubleBackup;
    private boolean isSupportReuseSpaceOTA;
    private int singleBackupOtaWay;

    public OTASettings() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getSingleBackupOtaWay() {
        return this.singleBackupOtaWay;
    }

    public boolean isNeedBootLoader() {
        return this.isNeedBootLoader;
    }

    public boolean isSupportDoubleBackup() {
        return this.isSupportDoubleBackup;
    }

    public boolean isSupportReuseSpaceOTA() {
        return this.isSupportReuseSpaceOTA;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length >= 1) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                setSupportDoubleBackup(byteBufferWrap.get() == 1);
                if (byteBufferWrap.hasRemaining()) {
                    setNeedBootLoader(byteBufferWrap.get() == 1);
                }
                if (byteBufferWrap.hasRemaining()) {
                    setSingleBackupOtaWay(CHexConver.byteToInt(byteBufferWrap.get()));
                }
                if (byteBufferWrap.hasRemaining()) {
                    setSupportReuseSpaceOTA(CHexConver.checkBitValue(byteBufferWrap.get(), 0));
                }
                return byteBufferWrap.position();
            }
        }
        return 0;
    }

    public void setNeedBootLoader(boolean z4) {
        this.isNeedBootLoader = z4;
    }

    public void setSingleBackupOtaWay(int i3) {
        this.singleBackupOtaWay = i3;
    }

    public void setSupportDoubleBackup(boolean z4) {
        this.isSupportDoubleBackup = z4;
    }

    public void setSupportReuseSpaceOTA(boolean z4) {
        this.isSupportReuseSpaceOTA = z4;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(this.isSupportDoubleBackup ? 1 : 0);
        byteArrayOutputStream.write(this.isNeedBootLoader ? 1 : 0);
        byteArrayOutputStream.write(this.singleBackupOtaWay);
        byteArrayOutputStream.write(CHexConver.setBitValue((byte) 0, 0, this.isSupportReuseSpaceOTA));
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("OTASettings{isSupportDoubleBackup=");
        sb.append(this.isSupportDoubleBackup);
        sb.append(", isNeedBootLoader=");
        sb.append(this.isNeedBootLoader);
        sb.append(", singleBackupOtaWay=");
        sb.append(this.singleBackupOtaWay);
        sb.append(", isSupportReuseSpaceOTA=");
        return n.n(sb, this.isSupportReuseSpaceOTA, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByte(this.isSupportDoubleBackup ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isNeedBootLoader ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.singleBackupOtaWay);
        parcel.writeByte(this.isSupportReuseSpaceOTA ? (byte) 1 : (byte) 0);
    }

    public OTASettings(Parcel parcel) {
        this.isSupportDoubleBackup = parcel.readByte() != 0;
        this.isNeedBootLoader = parcel.readByte() != 0;
        this.singleBackupOtaWay = parcel.readInt();
        this.isSupportReuseSpaceOTA = parcel.readByte() != 0;
    }
}
