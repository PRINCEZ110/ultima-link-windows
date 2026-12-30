package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public final class FeatureStyle extends AbstractSafeParcelable {
    public static final Parcelable.Creator<FeatureStyle> CREATOR = new d(18);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f3802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f3803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Float f3804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Float f3805d;

    public FeatureStyle(Integer num, Integer num2, Float f, Float f3) {
        this.f3802a = num;
        this.f3803b = num2;
        this.f3804c = f;
        this.f3805d = f3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.N(parcel, 1, this.f3802a);
        e.N(parcel, 2, this.f3803b);
        e.K(parcel, 3, this.f3804c);
        e.K(parcel, 4, this.f3805d);
        e.V(parcel, iT);
    }
}
