package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public final class LatLng extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<LatLng> CREATOR = new e(19);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f3817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f3818b;

    public LatLng(double d3, double d7) {
        if (d7 < -180.0d || d7 >= 180.0d) {
            this.f3818b = ((((d7 - 180.0d) % 360.0d) + 360.0d) % 360.0d) - 180.0d;
        } else {
            this.f3818b = d7;
        }
        this.f3817a = Math.max(-90.0d, Math.min(90.0d, d3));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLng)) {
            return false;
        }
        LatLng latLng = (LatLng) obj;
        return Double.doubleToLongBits(this.f3817a) == Double.doubleToLongBits(latLng.f3817a) && Double.doubleToLongBits(this.f3818b) == Double.doubleToLongBits(latLng.f3818b);
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f3817a);
        long j2 = jDoubleToLongBits ^ (jDoubleToLongBits >>> 32);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f3818b);
        return ((((int) j2) + 31) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
    }

    public final String toString() {
        return "lat/lng: (" + this.f3817a + "," + this.f3818b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.X(parcel, 2, 8);
        parcel.writeDouble(this.f3817a);
        o3.e.X(parcel, 3, 8);
        parcel.writeDouble(this.f3818b);
        o3.e.V(parcel, iT);
    }
}
