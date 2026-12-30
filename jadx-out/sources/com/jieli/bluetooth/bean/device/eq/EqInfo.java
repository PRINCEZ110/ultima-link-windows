package com.jieli.bluetooth.bean.device.eq;

import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.constant.BluetoothConstant;
import com.jieli.bluetooth.utils.CHexConver;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class EqInfo implements Parcelable {
    public static final Parcelable.Creator<EqInfo> CREATOR = new Parcelable.Creator<EqInfo>() { // from class: com.jieli.bluetooth.bean.device.eq.EqInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EqInfo createFromParcel(Parcel parcel) {
            return new EqInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EqInfo[] newArray(int i3) {
            return new EqInfo[i3];
        }
    };
    public static final int MODE_CLASSICAL = 3;
    public static final int MODE_COUNTRY = 5;
    public static final int MODE_CUSTOM = 6;
    public static final int MODE_JAZZ = 4;
    public static final int MODE_POPULAR = 2;
    public static final int MODE_ROCK = 1;
    public static final int MODE_STANDARD = 0;
    private int count;
    private boolean dynamic;
    private int[] freqs;
    private int mode;
    private byte[] value;

    public EqInfo() {
        this(0, new byte[10]);
    }

    public EqInfo copy() {
        EqInfo eqInfo = new EqInfo(this.mode, this.value, getFreqs());
        eqInfo.count = this.count;
        eqInfo.setDynamic(this.dynamic);
        return eqInfo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCount() {
        return this.count;
    }

    public int[] getFreqs() {
        return this.freqs;
    }

    public int getMode() {
        return this.mode;
    }

    public byte[] getValue() {
        return this.value;
    }

    public boolean isDynamic() {
        return this.dynamic;
    }

    public void setDynamic(boolean z4) {
        this.dynamic = z4;
    }

    public void setFreqs(int[] iArr) {
        this.freqs = iArr;
        this.count = iArr == null ? 0 : iArr.length;
    }

    public void setMode(int i3) {
        this.mode = i3;
    }

    public void setValue(byte[] bArr) {
        this.value = bArr;
    }

    public String toString() {
        return "EqInfo{mode=" + this.mode + ", dynamic=" + this.dynamic + ", value=" + CHexConver.byte2HexStr(this.value) + ", freqs=" + Arrays.toString(this.freqs) + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.mode);
        parcel.writeByteArray(this.value);
        parcel.writeIntArray(this.freqs);
        parcel.writeByte(this.dynamic ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.count);
    }

    public EqInfo(int i3, byte[] bArr) {
        this(i3, bArr, BluetoothConstant.DEFAULT_EQ_FREQS);
    }

    public EqInfo(int i3, byte[] bArr, int[] iArr) {
        setMode(i3);
        setValue(bArr);
        setFreqs(iArr);
    }

    public EqInfo(Parcel parcel) {
        this.mode = parcel.readInt();
        this.value = parcel.createByteArray();
        this.freqs = parcel.createIntArray();
        this.dynamic = parcel.readByte() != 0;
        this.count = parcel.readInt();
    }
}
