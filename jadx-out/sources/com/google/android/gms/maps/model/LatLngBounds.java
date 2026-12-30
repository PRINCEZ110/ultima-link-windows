package com.google.android.gms.maps.model;

import a0.u;
import android.os.Parcel;
import android.os.Parcelable;
import c3.m;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public final class LatLngBounds extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new d(19);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LatLng f3819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LatLng f3820b;

    public LatLngBounds(LatLng latLng, LatLng latLng2) {
        m.e(latLng, "southwest must not be null.");
        m.e(latLng2, "northeast must not be null.");
        double d3 = latLng2.f3817a;
        double d7 = latLng.f3817a;
        m.b(d3 >= d7, "southern latitude exceeds northern latitude (%s > %s)", Double.valueOf(d7), Double.valueOf(d3));
        this.f3819a = latLng;
        this.f3820b = latLng2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLngBounds)) {
            return false;
        }
        LatLngBounds latLngBounds = (LatLngBounds) obj;
        return this.f3819a.equals(latLngBounds.f3819a) && this.f3820b.equals(latLngBounds.f3820b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3819a, this.f3820b});
    }

    public final String toString() {
        u uVar = new u(this);
        uVar.l(this.f3819a, "southwest");
        uVar.l(this.f3820b, "northeast");
        return uVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.O(parcel, 2, this.f3819a, i3);
        e.O(parcel, 3, this.f3820b, i3);
        e.V(parcel, iT);
    }
}
