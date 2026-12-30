package com.jieli.bluetooth.bean.device.alarm;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class AuditionParam implements Parcelable {
    public static final Parcelable.Creator<AuditionParam> CREATOR = new Parcelable.Creator<AuditionParam>() { // from class: com.jieli.bluetooth.bean.device.alarm.AuditionParam.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AuditionParam createFromParcel(Parcel parcel) {
            return new AuditionParam(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AuditionParam[] newArray(int i3) {
            return new AuditionParam[i3];
        }
    };
    private int cluster;
    private byte dev;
    private String name;
    private byte op;
    private byte type;

    public AuditionParam() {
        this.op = (byte) 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCluster() {
        return this.cluster;
    }

    public byte[] getData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.op);
            byteArrayOutputStream.write(this.type);
            byteArrayOutputStream.write(this.dev);
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.cluster));
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    public byte getDev() {
        return this.dev;
    }

    public String getName() {
        return this.name;
    }

    public byte getOp() {
        return this.op;
    }

    public byte getType() {
        return this.type;
    }

    public void setCluster(int i3) {
        this.cluster = i3;
    }

    public void setDev(byte b3) {
        this.dev = b3;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setType(byte b3) {
        this.type = b3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AuditionParam{op=");
        sb.append((int) this.op);
        sb.append(", type=");
        sb.append((int) this.type);
        sb.append(", dev=");
        sb.append((int) this.dev);
        sb.append(", cluster=");
        sb.append(this.cluster);
        sb.append(", name='");
        return n.m(sb, this.name, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByte(this.op);
        parcel.writeByte(this.type);
        parcel.writeByte(this.dev);
        parcel.writeInt(this.cluster);
        parcel.writeString(this.name);
    }

    public AuditionParam(Parcel parcel) {
        this.op = parcel.readByte();
        this.type = parcel.readByte();
        this.dev = parcel.readByte();
        this.cluster = parcel.readInt();
        this.name = parcel.readString();
    }
}
