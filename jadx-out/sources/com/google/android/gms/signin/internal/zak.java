package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zav;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public final class zak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zak> CREATOR = new e(27);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConnectionResult f3913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zav f3914c;

    public zak(int i3, ConnectionResult connectionResult, zav zavVar) {
        this.f3912a = i3;
        this.f3913b = connectionResult;
        this.f3914c = zavVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.X(parcel, 1, 4);
        parcel.writeInt(this.f3912a);
        o3.e.O(parcel, 2, this.f3913b, i3);
        o3.e.O(parcel, 3, this.f3914c, i3);
        o3.e.V(parcel, iT);
    }
}
