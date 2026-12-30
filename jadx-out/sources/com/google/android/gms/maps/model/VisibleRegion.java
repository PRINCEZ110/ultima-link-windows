package com.google.android.gms.maps.model;

import a0.u;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public final class VisibleRegion extends AbstractSafeParcelable {
    public static final Parcelable.Creator<VisibleRegion> CREATOR = new d(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LatLng f3900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LatLng f3901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LatLng f3902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LatLng f3903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LatLngBounds f3904e;

    public VisibleRegion(LatLng latLng, LatLng latLng2, LatLng latLng3, LatLng latLng4, LatLngBounds latLngBounds) {
        this.f3900a = latLng;
        this.f3901b = latLng2;
        this.f3902c = latLng3;
        this.f3903d = latLng4;
        this.f3904e = latLngBounds;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VisibleRegion)) {
            return false;
        }
        VisibleRegion visibleRegion = (VisibleRegion) obj;
        return this.f3900a.equals(visibleRegion.f3900a) && this.f3901b.equals(visibleRegion.f3901b) && this.f3902c.equals(visibleRegion.f3902c) && this.f3903d.equals(visibleRegion.f3903d) && this.f3904e.equals(visibleRegion.f3904e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3900a, this.f3901b, this.f3902c, this.f3903d, this.f3904e});
    }

    public final String toString() {
        u uVar = new u(this);
        uVar.l(this.f3900a, "nearLeft");
        uVar.l(this.f3901b, "nearRight");
        uVar.l(this.f3902c, "farLeft");
        uVar.l(this.f3903d, "farRight");
        uVar.l(this.f3904e, "latLngBounds");
        return uVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.O(parcel, 2, this.f3900a, i3);
        e.O(parcel, 3, this.f3901b, i3);
        e.O(parcel, 4, this.f3902c, i3);
        e.O(parcel, 5, this.f3903d, i3);
        e.O(parcel, 6, this.f3904e, i3);
        e.V(parcel, iT);
    }
}
