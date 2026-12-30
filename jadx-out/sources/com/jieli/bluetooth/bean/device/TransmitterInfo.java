package com.jieli.bluetooth.bean.device;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;

/* JADX INFO: loaded from: classes.dex */
public class TransmitterInfo implements IDataOp, Parcelable {
    public static final Parcelable.Creator<TransmitterInfo> CREATOR = new Parcelable.Creator<TransmitterInfo>() { // from class: com.jieli.bluetooth.bean.device.TransmitterInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TransmitterInfo createFromParcel(Parcel parcel) {
            return new TransmitterInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TransmitterInfo[] newArray(int i3) {
            return new TransmitterInfo[i3];
        }
    };
    private int emitterStatus;
    private boolean emitterSupport;

    public TransmitterInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getEmitterStatus() {
        return this.emitterStatus;
    }

    public boolean isEmitterSupport() {
        return this.emitterSupport;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return 0;
        }
        byte b3 = bArr[0];
        setEmitterSupport((b3 & 15) == 1).setEmitterStatus((b3 >> 4) & 15);
        return 1;
    }

    public TransmitterInfo setEmitterStatus(int i3) {
        this.emitterStatus = i3;
        return this;
    }

    public TransmitterInfo setEmitterSupport(boolean z4) {
        this.emitterSupport = z4;
        return this;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        return new byte[]{CHexConver.intToByte(((this.emitterStatus << 4) | (this.emitterSupport ? 1 : 0)) == true ? 1 : 0)};
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TransmitterInfo{emitterSupport=");
        sb.append(this.emitterSupport);
        sb.append(", emitterStatus=");
        return n.k(sb, this.emitterStatus, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByte(this.emitterSupport ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.emitterStatus);
    }

    public TransmitterInfo(Parcel parcel) {
        this.emitterSupport = parcel.readByte() != 0;
        this.emitterStatus = parcel.readInt();
    }
}
