package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public final class LocationSettingsStates extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LocationSettingsStates> CREATOR = new d(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3717e;
    public final boolean f;

    public LocationSettingsStates(boolean z4, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.f3713a = z4;
        this.f3714b = z6;
        this.f3715c = z7;
        this.f3716d = z8;
        this.f3717e = z9;
        this.f = z10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3713a ? 1 : 0);
        e.X(parcel, 2, 4);
        parcel.writeInt(this.f3714b ? 1 : 0);
        e.X(parcel, 3, 4);
        parcel.writeInt(this.f3715c ? 1 : 0);
        e.X(parcel, 4, 4);
        parcel.writeInt(this.f3716d ? 1 : 0);
        e.X(parcel, 5, 4);
        parcel.writeInt(this.f3717e ? 1 : 0);
        e.X(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        e.V(parcel, iT);
    }
}
