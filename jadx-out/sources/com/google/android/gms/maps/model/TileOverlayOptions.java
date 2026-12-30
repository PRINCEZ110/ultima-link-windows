package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.maps.d;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public final class TileOverlayOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TileOverlayOptions> CREATOR = new e(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f3895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f3897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f3899e;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        d dVar = this.f3895a;
        o3.e.L(parcel, 2, dVar == null ? null : ((com.google.android.gms.internal.location.a) dVar).f3563b);
        boolean z4 = this.f3896b;
        o3.e.X(parcel, 3, 4);
        parcel.writeInt(z4 ? 1 : 0);
        float f = this.f3897c;
        o3.e.X(parcel, 4, 4);
        parcel.writeFloat(f);
        boolean z6 = this.f3898d;
        o3.e.X(parcel, 5, 4);
        parcel.writeInt(z6 ? 1 : 0);
        float f3 = this.f3899e;
        o3.e.X(parcel, 6, 4);
        parcel.writeFloat(f3);
        o3.e.V(parcel, iT);
    }
}
