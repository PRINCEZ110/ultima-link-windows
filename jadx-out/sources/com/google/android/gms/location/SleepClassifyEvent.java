package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import c3.m;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public class SleepClassifyEvent extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SleepClassifyEvent> CREATOR = new d(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3722e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3723g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3724h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3725i;

    public SleepClassifyEvent(int i3, int i6, int i7, int i8, int i9, int i10, int i11, boolean z4, int i12) {
        this.f3718a = i3;
        this.f3719b = i6;
        this.f3720c = i7;
        this.f3721d = i8;
        this.f3722e = i9;
        this.f = i10;
        this.f3723g = i11;
        this.f3724h = z4;
        this.f3725i = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SleepClassifyEvent)) {
            return false;
        }
        SleepClassifyEvent sleepClassifyEvent = (SleepClassifyEvent) obj;
        return this.f3718a == sleepClassifyEvent.f3718a && this.f3719b == sleepClassifyEvent.f3719b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3718a), Integer.valueOf(this.f3719b)});
    }

    public final String toString() {
        int i3 = this.f3718a;
        int length = String.valueOf(i3).length();
        int i6 = this.f3719b;
        int length2 = String.valueOf(i6).length();
        int i7 = this.f3720c;
        int length3 = String.valueOf(i7).length();
        int i8 = this.f3721d;
        StringBuilder sb = new StringBuilder(length + 6 + length2 + 8 + length3 + 7 + String.valueOf(i8).length());
        sb.append(i3);
        sb.append(" Conf:");
        sb.append(i6);
        sb.append(" Motion:");
        sb.append(i7);
        sb.append(" Light:");
        sb.append(i8);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        m.d(parcel);
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3718a);
        e.X(parcel, 2, 4);
        parcel.writeInt(this.f3719b);
        e.X(parcel, 3, 4);
        parcel.writeInt(this.f3720c);
        e.X(parcel, 4, 4);
        parcel.writeInt(this.f3721d);
        e.X(parcel, 5, 4);
        parcel.writeInt(this.f3722e);
        e.X(parcel, 6, 4);
        parcel.writeInt(this.f);
        e.X(parcel, 7, 4);
        parcel.writeInt(this.f3723g);
        e.X(parcel, 8, 4);
        parcel.writeInt(this.f3724h ? 1 : 0);
        e.X(parcel, 9, 4);
        parcel.writeInt(this.f3725i);
        e.V(parcel, iT);
    }
}
