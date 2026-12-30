package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public final class Tile extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Tile> CREATOR = new d(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f3894c;

    public Tile(int i3, int i6, byte[] bArr) {
        this.f3892a = i3;
        this.f3893b = i6;
        this.f3894c = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 2, 4);
        parcel.writeInt(this.f3892a);
        e.X(parcel, 3, 4);
        parcel.writeInt(this.f3893b);
        byte[] bArr = this.f3894c;
        if (bArr != null) {
            int iT2 = e.T(parcel, 4);
            parcel.writeByteArray(bArr);
            e.V(parcel, iT2);
        }
        e.V(parcel, iT);
    }
}
