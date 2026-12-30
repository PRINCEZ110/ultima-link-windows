package com.google.android.material.timepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class TimeModel implements Parcelable {
    public static final Parcelable.Creator<TimeModel> CREATOR = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5064d;

    public TimeModel(Parcel parcel) {
        int i3 = parcel.readInt();
        int i6 = parcel.readInt();
        int i7 = parcel.readInt();
        int i8 = parcel.readInt();
        this.f5062b = i3;
        this.f5063c = i6;
        this.f5064d = i7;
        this.f5061a = i8;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeModel)) {
            return false;
        }
        TimeModel timeModel = (TimeModel) obj;
        return this.f5062b == timeModel.f5062b && this.f5063c == timeModel.f5063c && this.f5061a == timeModel.f5061a && this.f5064d == timeModel.f5064d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5061a), Integer.valueOf(this.f5062b), Integer.valueOf(this.f5063c), Integer.valueOf(this.f5064d)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f5062b);
        parcel.writeInt(this.f5063c);
        parcel.writeInt(this.f5064d);
        parcel.writeInt(this.f5061a);
    }
}
