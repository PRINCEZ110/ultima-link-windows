package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public final class GroundOverlayOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GroundOverlayOptions> CREATOR = new e(18);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t4.b f3806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LatLng f3807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f3808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f3809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LatLngBounds f3810e;
    public float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f3811g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3812h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3813i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f3814j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f3815k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3816l;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.L(parcel, 2, ((n3.b) this.f3806a.f10355a).asBinder());
        o3.e.O(parcel, 3, this.f3807b, i3);
        float f = this.f3808c;
        o3.e.X(parcel, 4, 4);
        parcel.writeFloat(f);
        float f3 = this.f3809d;
        o3.e.X(parcel, 5, 4);
        parcel.writeFloat(f3);
        o3.e.O(parcel, 6, this.f3810e, i3);
        float f7 = this.f;
        o3.e.X(parcel, 7, 4);
        parcel.writeFloat(f7);
        float f8 = this.f3811g;
        o3.e.X(parcel, 8, 4);
        parcel.writeFloat(f8);
        boolean z4 = this.f3812h;
        o3.e.X(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        float f9 = this.f3813i;
        o3.e.X(parcel, 10, 4);
        parcel.writeFloat(f9);
        float f10 = this.f3814j;
        o3.e.X(parcel, 11, 4);
        parcel.writeFloat(f10);
        float f11 = this.f3815k;
        o3.e.X(parcel, 12, 4);
        parcel.writeFloat(f11);
        boolean z6 = this.f3816l;
        o3.e.X(parcel, 13, 4);
        parcel.writeInt(z6 ? 1 : 0);
        o3.e.V(parcel, iT);
    }
}
