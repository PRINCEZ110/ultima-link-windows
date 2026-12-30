package com.jieli.bluetooth.bean.file.small.file.v0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class Record implements Parcelable {
    public static final Parcelable.Creator<Record> CREATOR = new Parcelable.Creator<Record>() { // from class: com.jieli.bluetooth.bean.file.small.file.v0.Record.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Record createFromParcel(Parcel parcel) {
            return new Record(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Record[] newArray(int i3) {
            return new Record[i3];
        }
    };
    private final long time;
    private final int[] value;

    public Record(long j2, int... iArr) {
        this.time = j2;
        this.value = iArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getTime() {
        return this.time;
    }

    public int[] getValue() {
        return this.value;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.time);
        parcel.writeIntArray(this.value);
    }

    public Record(Parcel parcel) {
        this.time = parcel.readLong();
        int[] iArrCreateIntArray = parcel.createIntArray();
        Objects.requireNonNull(iArrCreateIntArray);
        this.value = iArrCreateIntArray;
    }
}
