package com.google.android.gms.maps;

import a0.u;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewSource;
import o3.e;
import s3.d;
import u3.f;

/* JADX INFO: loaded from: classes.dex */
public final class StreetViewPanoramaOptions extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<StreetViewPanoramaOptions> CREATOR = new d(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public StreetViewPanoramaCamera f3773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LatLng f3775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f3776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f3777e;
    public Boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Boolean f3778g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Boolean f3779h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f3780i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public StreetViewSource f3781j;

    public final String toString() {
        u uVar = new u(this);
        uVar.l(this.f3774b, "PanoramaId");
        uVar.l(this.f3775c, "Position");
        uVar.l(this.f3776d, "Radius");
        uVar.l(this.f3781j, "Source");
        uVar.l(this.f3773a, "StreetViewPanoramaCamera");
        uVar.l(this.f3777e, "UserNavigationEnabled");
        uVar.l(this.f, "ZoomGesturesEnabled");
        uVar.l(this.f3778g, "PanningGesturesEnabled");
        uVar.l(this.f3779h, "StreetNamesEnabled");
        uVar.l(this.f3780i, "UseViewLifecycleInFragment");
        return uVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.O(parcel, 2, this.f3773a, i3);
        e.P(parcel, 3, this.f3774b);
        e.O(parcel, 4, this.f3775c, i3);
        e.N(parcel, 5, this.f3776d);
        byte bZ = f.Z(this.f3777e);
        e.X(parcel, 6, 4);
        parcel.writeInt(bZ);
        byte bZ2 = f.Z(this.f);
        e.X(parcel, 7, 4);
        parcel.writeInt(bZ2);
        byte bZ3 = f.Z(this.f3778g);
        e.X(parcel, 8, 4);
        parcel.writeInt(bZ3);
        byte bZ4 = f.Z(this.f3779h);
        e.X(parcel, 9, 4);
        parcel.writeInt(bZ4);
        byte bZ5 = f.Z(this.f3780i);
        e.X(parcel, 10, 4);
        parcel.writeInt(bZ5);
        e.O(parcel, 11, this.f3781j, i3);
        e.V(parcel, iT);
    }
}
