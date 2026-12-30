package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public final class StyleSpan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StyleSpan> CREATOR = new e(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StrokeStyle f3890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f3891b;

    public StyleSpan(StrokeStyle strokeStyle, double d3) {
        if (d3 <= 0.0d) {
            throw new IllegalArgumentException("A style must be applied to some segments on a polyline.");
        }
        this.f3890a = strokeStyle;
        this.f3891b = d3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.O(parcel, 2, this.f3890a, i3);
        o3.e.X(parcel, 3, 8);
        parcel.writeDouble(this.f3891b);
        o3.e.V(parcel, iT);
    }
}
