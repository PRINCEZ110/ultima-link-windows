package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.n;
import c3.m;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.location.LocationRequest;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class zzeg extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzeg> CREATOR = new n(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LocationRequest f3588a;

    public final boolean equals(Object obj) {
        if (obj instanceof zzeg) {
            return m.g(this.f3588a, ((zzeg) obj).f3588a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3588a.hashCode();
    }

    public final String toString() {
        return this.f3588a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.O(parcel, 1, this.f3588a, i3);
        o3.e.V(parcel, iT);
    }
}
