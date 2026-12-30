package com.jieli.bluetooth.bean.device;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class SystemInfo implements IDataOp, Parcelable {
    public static final Parcelable.Creator<SystemInfo> CREATOR = new Parcelable.Creator<SystemInfo>() { // from class: com.jieli.bluetooth.bean.device.SystemInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SystemInfo createFromParcel(Parcel parcel) {
            return new SystemInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SystemInfo[] newArray(int i3) {
            return new SystemInfo[i3];
        }
    };
    private int lowPowerLimit;
    private int maxVol;
    private int quantity;
    private boolean supportVolumeSync;
    private int volume;

    public SystemInfo() {
        this.supportVolumeSync = false;
        this.lowPowerLimit = 30;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getLowPowerLimit() {
        return this.lowPowerLimit;
    }

    public int getMaxVol() {
        return this.maxVol;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public int getVolume() {
        return this.volume;
    }

    public boolean isSupportVolumeSync() {
        return this.supportVolumeSync;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 3) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.quantity = CHexConver.byteToInt(byteBufferWrap.get());
        this.volume = CHexConver.byteToInt(byteBufferWrap.get());
        this.maxVol = CHexConver.byteToInt(byteBufferWrap.get());
        if (byteBufferWrap.remaining() > 0) {
            this.supportVolumeSync = CHexConver.checkBitValue(byteBufferWrap.get(), 0);
        }
        if (byteBufferWrap.remaining() > 0) {
            this.lowPowerLimit = CHexConver.byteToInt(byteBufferWrap.get());
        }
        return byteBufferWrap.position();
    }

    public SystemInfo setLowPowerLimit(int i3) {
        this.lowPowerLimit = i3;
        return this;
    }

    public SystemInfo setMaxVol(int i3) {
        this.maxVol = i3;
        return this;
    }

    public SystemInfo setQuantity(int i3) {
        this.quantity = i3;
        return this;
    }

    public SystemInfo setSupportVolumeSync(boolean z4) {
        this.supportVolumeSync = z4;
        return this;
    }

    public SystemInfo setVolume(int i3) {
        this.volume = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(this.quantity);
        byteArrayOutputStream.write(this.volume);
        byteArrayOutputStream.write(this.maxVol);
        byteArrayOutputStream.write(CHexConver.setBitValue((byte) 0, 0, this.supportVolumeSync));
        byteArrayOutputStream.write(this.lowPowerLimit);
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SystemInfo{quantity=");
        sb.append(this.quantity);
        sb.append(", volume=");
        sb.append(this.volume);
        sb.append(", maxVol=");
        sb.append(this.maxVol);
        sb.append(", supportVolumeSync=");
        sb.append(this.supportVolumeSync);
        sb.append(", lowPowerLimit=");
        return n.k(sb, this.lowPowerLimit, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.quantity);
        parcel.writeInt(this.volume);
        parcel.writeInt(this.maxVol);
        parcel.writeByte(this.supportVolumeSync ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.lowPowerLimit);
    }

    public SystemInfo(Parcel parcel) {
        this.supportVolumeSync = false;
        this.lowPowerLimit = 30;
        this.quantity = parcel.readInt();
        this.volume = parcel.readInt();
        this.maxVol = parcel.readInt();
        this.supportVolumeSync = parcel.readByte() != 0;
        this.lowPowerLimit = parcel.readInt();
    }
}
