package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public final class LocationSettingsResult extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LocationSettingsResult> CREATOR = new e(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Status f3711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LocationSettingsStates f3712b;

    public LocationSettingsResult(Status status, LocationSettingsStates locationSettingsStates) {
        this.f3711a = status;
        this.f3712b = locationSettingsStates;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.O(parcel, 1, this.f3711a, i3);
        o3.e.O(parcel, 2, this.f3712b, i3);
        o3.e.V(parcel, iT);
    }
}
