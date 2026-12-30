package com.google.android.gms.maps.model;

import a0.u;
import android.os.Parcel;
import android.os.Parcelable;
import c3.m;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public class StreetViewPanoramaOrientation extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StreetViewPanoramaOrientation> CREATOR = new d(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3882b;

    public StreetViewPanoramaOrientation(float f, float f3) {
        boolean z4 = false;
        if (f >= -90.0f && f <= 90.0f) {
            z4 = true;
        }
        m.a("Tilt needs to be between -90 and 90 inclusive: " + f, z4);
        this.f3881a = f + 0.0f;
        this.f3882b = (((double) f3) <= 0.0d ? (f3 % 360.0f) + 360.0f : f3) % 360.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaOrientation)) {
            return false;
        }
        StreetViewPanoramaOrientation streetViewPanoramaOrientation = (StreetViewPanoramaOrientation) obj;
        return Float.floatToIntBits(this.f3881a) == Float.floatToIntBits(streetViewPanoramaOrientation.f3881a) && Float.floatToIntBits(this.f3882b) == Float.floatToIntBits(streetViewPanoramaOrientation.f3882b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f3881a), Float.valueOf(this.f3882b)});
    }

    public final String toString() {
        u uVar = new u(this);
        uVar.l(Float.valueOf(this.f3881a), "tilt");
        uVar.l(Float.valueOf(this.f3882b), "bearing");
        return uVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 2, 4);
        parcel.writeFloat(this.f3881a);
        e.X(parcel, 3, 4);
        parcel.writeFloat(this.f3882b);
        e.V(parcel, iT);
    }
}
