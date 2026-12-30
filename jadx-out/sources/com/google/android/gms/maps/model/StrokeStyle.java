package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public final class StrokeStyle extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StrokeStyle> CREATOR = new d(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final StampStyle f3889e;

    public StrokeStyle(float f, int i3, int i6, boolean z4, StampStyle stampStyle) {
        this.f3885a = f;
        this.f3886b = i3;
        this.f3887c = i6;
        this.f3888d = z4;
        this.f3889e = stampStyle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 2, 4);
        parcel.writeFloat(this.f3885a);
        e.X(parcel, 3, 4);
        parcel.writeInt(this.f3886b);
        e.X(parcel, 4, 4);
        parcel.writeInt(this.f3887c);
        e.X(parcel, 5, 4);
        parcel.writeInt(this.f3888d ? 1 : 0);
        e.O(parcel, 6, this.f3889e, i3);
        e.V(parcel, iT);
    }
}
