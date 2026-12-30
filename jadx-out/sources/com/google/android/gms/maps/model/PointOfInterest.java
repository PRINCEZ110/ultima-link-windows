package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public final class PointOfInterest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PointOfInterest> CREATOR = new e(21);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LatLng f3848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3850c;

    public PointOfInterest(LatLng latLng, String str, String str2) {
        this.f3848a = latLng;
        this.f3849b = str;
        this.f3850c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.O(parcel, 2, this.f3848a, i3);
        o3.e.P(parcel, 3, this.f3849b);
        o3.e.P(parcel, 4, this.f3850c);
        o3.e.V(parcel, iT);
    }
}
