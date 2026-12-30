package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import c3.m;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public final class MapStyleOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MapStyleOptions> CREATOR = new d(20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3821a;

    public MapStyleOptions(String str) {
        m.e(str, "json must not be null");
        this.f3821a = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.P(parcel, 2, this.f3821a);
        e.V(parcel, iT);
    }
}
