package com.jieli.bluetooth.bean.settings.v0.tone;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.interfaces.IDataOp;

/* JADX INFO: loaded from: classes.dex */
public class Param implements IDataOp, Parcelable {
    public static final Parcelable.Creator<Param> CREATOR = new Parcelable.Creator<Param>() { // from class: com.jieli.bluetooth.bean.settings.v0.tone.Param.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Param createFromParcel(Parcel parcel) {
            return new Param(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Param[] newArray(int i3) {
            return new Param[i3];
        }
    };
    public static final int OP_END = 0;
    public static final int OP_START = 1;
    private final int op;
    private final byte[] payload;

    public Param(int i3, byte[] bArr) {
        this.op = i3;
        this.payload = bArr;
        parseData(bArr);
    }

    public int describeContents() {
        return 0;
    }

    public int getOp() {
        return this.op;
    }

    public byte[] getPayload() {
        return this.payload;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return 0;
        }
        return bArr.length;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        return this.payload;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Param{op=");
        sb.append(this.op);
        sb.append(", payload=");
        return n.o(this.payload, sb, '}');
    }

    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.op);
        parcel.writeByteArray(this.payload);
    }

    public Param(Parcel parcel) {
        this.op = parcel.readInt();
        this.payload = parcel.createByteArray();
    }
}
