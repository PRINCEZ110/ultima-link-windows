package com.google.android.gms.maps.model;

import a0.u;
import android.os.Parcel;
import android.os.Parcelable;
import c3.m;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public final class CameraPosition extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<CameraPosition> CREATOR = new e(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LatLng f3783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f3785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f3786d;

    public CameraPosition(LatLng latLng, float f, float f3, float f7) {
        m.e(latLng, "camera target must not be null.");
        boolean z4 = false;
        if (f3 >= 0.0f && f3 <= 90.0f) {
            z4 = true;
        }
        m.b(z4, "Tilt needs to be between 0 and 90 inclusive: %s", Float.valueOf(f3));
        this.f3783a = latLng;
        this.f3784b = f;
        this.f3785c = f3 + 0.0f;
        this.f3786d = (((double) f7) <= 0.0d ? (f7 % 360.0f) + 360.0f : f7) % 360.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraPosition)) {
            return false;
        }
        CameraPosition cameraPosition = (CameraPosition) obj;
        return this.f3783a.equals(cameraPosition.f3783a) && Float.floatToIntBits(this.f3784b) == Float.floatToIntBits(cameraPosition.f3784b) && Float.floatToIntBits(this.f3785c) == Float.floatToIntBits(cameraPosition.f3785c) && Float.floatToIntBits(this.f3786d) == Float.floatToIntBits(cameraPosition.f3786d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3783a, Float.valueOf(this.f3784b), Float.valueOf(this.f3785c), Float.valueOf(this.f3786d)});
    }

    public final String toString() {
        u uVar = new u(this);
        uVar.l(this.f3783a, com.umeng.ccg.a.A);
        uVar.l(Float.valueOf(this.f3784b), "zoom");
        uVar.l(Float.valueOf(this.f3785c), "tilt");
        uVar.l(Float.valueOf(this.f3786d), "bearing");
        return uVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.O(parcel, 2, this.f3783a, i3);
        o3.e.X(parcel, 3, 4);
        parcel.writeFloat(this.f3784b);
        o3.e.X(parcel, 4, 4);
        parcel.writeFloat(this.f3785c);
        o3.e.X(parcel, 5, 4);
        parcel.writeFloat(this.f3786d);
        o3.e.V(parcel, iT);
    }
}
