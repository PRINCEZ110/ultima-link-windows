package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import c3.m;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public final class zzas extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzas> CREATOR = new e(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3742d;

    public zzas(int i3, int i6, int i7, int i8) {
        m.f("Start hour must be in range [0, 23].", i3 >= 0 && i3 <= 23);
        m.f("Start minute must be in range [0, 59].", i6 >= 0 && i6 <= 59);
        m.f("End hour must be in range [0, 23].", i7 >= 0 && i7 <= 23);
        m.f("End minute must be in range [0, 59].", i8 >= 0 && i8 <= 59);
        m.f("Parameters can't be all 0.", ((i3 + i6) + i7) + i8 > 0);
        this.f3739a = i3;
        this.f3740b = i6;
        this.f3741c = i7;
        this.f3742d = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzas)) {
            return false;
        }
        zzas zzasVar = (zzas) obj;
        return this.f3739a == zzasVar.f3739a && this.f3740b == zzasVar.f3740b && this.f3741c == zzasVar.f3741c && this.f3742d == zzasVar.f3742d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3739a), Integer.valueOf(this.f3740b), Integer.valueOf(this.f3741c), Integer.valueOf(this.f3742d)});
    }

    public final String toString() {
        int i3 = this.f3739a;
        int length = String.valueOf(i3).length();
        int i6 = this.f3740b;
        int length2 = String.valueOf(i6).length();
        int i7 = this.f3741c;
        int length3 = String.valueOf(i7).length();
        int i8 = this.f3742d;
        StringBuilder sb = new StringBuilder(length + 50 + length2 + 10 + length3 + 12 + String.valueOf(i8).length() + 1);
        sb.append("UserPreferredSleepWindow [startHour=");
        sb.append(i3);
        sb.append(", startMinute=");
        sb.append(i6);
        sb.append(", endHour=");
        sb.append(i7);
        sb.append(", endMinute=");
        sb.append(i8);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        m.d(parcel);
        int iT = o3.e.T(parcel, 20293);
        o3.e.X(parcel, 1, 4);
        parcel.writeInt(this.f3739a);
        o3.e.X(parcel, 2, 4);
        parcel.writeInt(this.f3740b);
        o3.e.X(parcel, 3, 4);
        parcel.writeInt(this.f3741c);
        o3.e.X(parcel, 4, 4);
        parcel.writeInt(this.f3742d);
        o3.e.V(parcel, iT);
    }
}
