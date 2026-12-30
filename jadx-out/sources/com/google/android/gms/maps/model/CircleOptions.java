package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public final class CircleOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CircleOptions> CREATOR = new d(17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LatLng f3790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f3791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f3792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3794e;
    public float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3795g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3796h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f3797i;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.O(parcel, 2, this.f3790a, i3);
        double d3 = this.f3791b;
        e.X(parcel, 3, 8);
        parcel.writeDouble(d3);
        float f = this.f3792c;
        e.X(parcel, 4, 4);
        parcel.writeFloat(f);
        int i6 = this.f3793d;
        e.X(parcel, 5, 4);
        parcel.writeInt(i6);
        int i7 = this.f3794e;
        e.X(parcel, 6, 4);
        parcel.writeInt(i7);
        float f3 = this.f;
        e.X(parcel, 7, 4);
        parcel.writeFloat(f3);
        boolean z4 = this.f3795g;
        e.X(parcel, 8, 4);
        parcel.writeInt(z4 ? 1 : 0);
        boolean z6 = this.f3796h;
        e.X(parcel, 9, 4);
        parcel.writeInt(z6 ? 1 : 0);
        e.S(parcel, 10, this.f3797i);
        e.V(parcel, iT);
    }
}
