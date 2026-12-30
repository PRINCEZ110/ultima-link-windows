package com.google.android.gms.maps.model;

import a0.u;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public class StreetViewPanoramaLink extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StreetViewPanoramaLink> CREATOR = new e(23);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3877b;

    public StreetViewPanoramaLink(String str, float f) {
        this.f3876a = str;
        this.f3877b = (((double) f) <= 0.0d ? (f % 360.0f) + 360.0f : f) % 360.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaLink)) {
            return false;
        }
        StreetViewPanoramaLink streetViewPanoramaLink = (StreetViewPanoramaLink) obj;
        return this.f3876a.equals(streetViewPanoramaLink.f3876a) && Float.floatToIntBits(this.f3877b) == Float.floatToIntBits(streetViewPanoramaLink.f3877b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3876a, Float.valueOf(this.f3877b)});
    }

    public final String toString() {
        u uVar = new u(this);
        uVar.l(this.f3876a, "panoId");
        uVar.l(Float.valueOf(this.f3877b), "bearing");
        return uVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.P(parcel, 2, this.f3876a);
        o3.e.X(parcel, 3, 4);
        parcel.writeFloat(this.f3877b);
        o3.e.V(parcel, iT);
    }
}
