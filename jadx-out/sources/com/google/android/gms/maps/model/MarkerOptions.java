package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import n3.d;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public class MarkerOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MarkerOptions> CREATOR = new e(20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LatLng f3822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f3824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public t4.b f3825d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3827g;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f3833n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View f3835p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3836q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f3837r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f3838s;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f3826e = 0.5f;
    public float f = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3828h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3829i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f3830j = 0.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f3831k = 0.5f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f3832l = 0.0f;
    public float m = 1.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3834o = 0;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.O(parcel, 2, this.f3822a, i3);
        o3.e.P(parcel, 3, this.f3823b);
        o3.e.P(parcel, 4, this.f3824c);
        t4.b bVar = this.f3825d;
        o3.e.L(parcel, 5, bVar == null ? null : ((n3.b) bVar.f10355a).asBinder());
        float f = this.f3826e;
        o3.e.X(parcel, 6, 4);
        parcel.writeFloat(f);
        float f3 = this.f;
        o3.e.X(parcel, 7, 4);
        parcel.writeFloat(f3);
        boolean z4 = this.f3827g;
        o3.e.X(parcel, 8, 4);
        parcel.writeInt(z4 ? 1 : 0);
        boolean z6 = this.f3828h;
        o3.e.X(parcel, 9, 4);
        parcel.writeInt(z6 ? 1 : 0);
        boolean z7 = this.f3829i;
        o3.e.X(parcel, 10, 4);
        parcel.writeInt(z7 ? 1 : 0);
        float f7 = this.f3830j;
        o3.e.X(parcel, 11, 4);
        parcel.writeFloat(f7);
        float f8 = this.f3831k;
        o3.e.X(parcel, 12, 4);
        parcel.writeFloat(f8);
        float f9 = this.f3832l;
        o3.e.X(parcel, 13, 4);
        parcel.writeFloat(f9);
        float f10 = this.m;
        o3.e.X(parcel, 14, 4);
        parcel.writeFloat(f10);
        float f11 = this.f3833n;
        o3.e.X(parcel, 15, 4);
        parcel.writeFloat(f11);
        int i6 = this.f3834o;
        o3.e.X(parcel, 17, 4);
        parcel.writeInt(i6);
        o3.e.L(parcel, 18, new d(this.f3835p));
        int i7 = this.f3836q;
        o3.e.X(parcel, 19, 4);
        parcel.writeInt(i7);
        o3.e.P(parcel, 20, this.f3837r);
        float f12 = this.f3838s;
        o3.e.X(parcel, 21, 4);
        parcel.writeFloat(f12);
        o3.e.V(parcel, iT);
    }
}
