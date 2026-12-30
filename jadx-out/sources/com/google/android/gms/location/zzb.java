package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import c3.m;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public final class zzb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzb> CREATOR = new d(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WorkSource f3745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f3747e;
    public final boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3748g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f3749h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3750i;

    public zzb(long j2, boolean z4, WorkSource workSource, String str, int[] iArr, boolean z6, String str2, long j5, String str3) {
        this.f3743a = j2;
        this.f3744b = z4;
        this.f3745c = workSource;
        this.f3746d = str;
        this.f3747e = iArr;
        this.f = z6;
        this.f3748g = str2;
        this.f3749h = j5;
        this.f3750i = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        m.d(parcel);
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 8);
        parcel.writeLong(this.f3743a);
        e.X(parcel, 2, 4);
        parcel.writeInt(this.f3744b ? 1 : 0);
        e.O(parcel, 3, this.f3745c, i3);
        e.P(parcel, 4, this.f3746d);
        e.M(parcel, 5, this.f3747e);
        e.X(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        e.P(parcel, 7, this.f3748g);
        e.X(parcel, 8, 8);
        parcel.writeLong(this.f3749h);
        e.P(parcel, 9, this.f3750i);
        e.V(parcel, iT);
    }
}
