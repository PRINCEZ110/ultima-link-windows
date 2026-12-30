package com.google.android.gms.maps.model;

import a0.u;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public class StreetViewPanoramaLocation extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StreetViewPanoramaLocation> CREATOR = new d(24);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StreetViewPanoramaLink[] f3878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LatLng f3879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3880c;

    public StreetViewPanoramaLocation(StreetViewPanoramaLink[] streetViewPanoramaLinkArr, LatLng latLng, String str) {
        this.f3878a = streetViewPanoramaLinkArr;
        this.f3879b = latLng;
        this.f3880c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaLocation)) {
            return false;
        }
        StreetViewPanoramaLocation streetViewPanoramaLocation = (StreetViewPanoramaLocation) obj;
        return this.f3880c.equals(streetViewPanoramaLocation.f3880c) && this.f3879b.equals(streetViewPanoramaLocation.f3879b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3879b, this.f3880c});
    }

    public final String toString() {
        u uVar = new u(this);
        uVar.l(this.f3880c, "panoId");
        uVar.l(this.f3879b.toString(), "position");
        return uVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.R(parcel, 2, this.f3878a, i3);
        e.O(parcel, 3, this.f3879b, i3);
        e.P(parcel, 4, this.f3880c);
        e.V(parcel, iT);
    }
}
