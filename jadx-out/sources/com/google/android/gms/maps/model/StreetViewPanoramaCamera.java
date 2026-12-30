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
public class StreetViewPanoramaCamera extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<StreetViewPanoramaCamera> CREATOR = new d(23);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f3875c;

    public StreetViewPanoramaCamera(float f, float f3, float f7) {
        boolean z4 = false;
        if (f3 >= -90.0f && f3 <= 90.0f) {
            z4 = true;
        }
        m.a("Tilt needs to be between -90 and 90 inclusive: " + f3, z4);
        this.f3873a = ((double) f) <= 0.0d ? 0.0f : f;
        this.f3874b = 0.0f + f3;
        this.f3875c = (((double) f7) <= 0.0d ? (f7 % 360.0f) + 360.0f : f7) % 360.0f;
        new StreetViewPanoramaOrientation(f3, f7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaCamera)) {
            return false;
        }
        StreetViewPanoramaCamera streetViewPanoramaCamera = (StreetViewPanoramaCamera) obj;
        return Float.floatToIntBits(this.f3873a) == Float.floatToIntBits(streetViewPanoramaCamera.f3873a) && Float.floatToIntBits(this.f3874b) == Float.floatToIntBits(streetViewPanoramaCamera.f3874b) && Float.floatToIntBits(this.f3875c) == Float.floatToIntBits(streetViewPanoramaCamera.f3875c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f3873a), Float.valueOf(this.f3874b), Float.valueOf(this.f3875c)});
    }

    public final String toString() {
        u uVar = new u(this);
        uVar.l(Float.valueOf(this.f3873a), "zoom");
        uVar.l(Float.valueOf(this.f3874b), "tilt");
        uVar.l(Float.valueOf(this.f3875c), "bearing");
        return uVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 2, 4);
        parcel.writeFloat(this.f3873a);
        e.X(parcel, 3, 4);
        parcel.writeFloat(this.f3874b);
        e.X(parcel, 4, 4);
        parcel.writeFloat(this.f3875c);
        e.V(parcel, iT);
    }
}
