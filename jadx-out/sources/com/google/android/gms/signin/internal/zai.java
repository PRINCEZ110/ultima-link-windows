package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zat;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public final class zai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zai> CREATOR = new d(27);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zat f3911b;

    public zai(int i3, zat zatVar) {
        this.f3910a = i3;
        this.f3911b = zatVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3910a);
        e.O(parcel, 2, this.f3911b, i3);
        e.V(parcel, iT);
    }
}
