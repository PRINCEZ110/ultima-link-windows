package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import c3.d;
import c3.m;
import c3.w;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o3.e;
import v3.a;

/* JADX INFO: loaded from: classes.dex */
public final class zav extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zav> CREATOR = new a(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IBinder f3473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConnectionResult f3474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3476e;

    public zav(int i3, IBinder iBinder, ConnectionResult connectionResult, boolean z4, boolean z6) {
        this.f3472a = i3;
        this.f3473b = iBinder;
        this.f3474c = connectionResult;
        this.f3475d = z4;
        this.f3476e = z6;
    }

    public final boolean equals(Object obj) {
        Object wVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zav)) {
            return false;
        }
        zav zavVar = (zav) obj;
        if (!this.f3474c.equals(zavVar.f3474c)) {
            return false;
        }
        Object wVar2 = null;
        IBinder iBinder = this.f3473b;
        if (iBinder == null) {
            wVar = null;
        } else {
            int i3 = c3.a.f2810b;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            wVar = iInterfaceQueryLocalInterface instanceof d ? (d) iInterfaceQueryLocalInterface : new w(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 3);
        }
        IBinder iBinder2 = zavVar.f3473b;
        if (iBinder2 != null) {
            int i6 = c3.a.f2810b;
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            wVar2 = iInterfaceQueryLocalInterface2 instanceof d ? (d) iInterfaceQueryLocalInterface2 : new w(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", 3);
        }
        return m.g(wVar, wVar2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3472a);
        e.L(parcel, 2, this.f3473b);
        e.O(parcel, 3, this.f3474c, i3);
        e.X(parcel, 4, 4);
        parcel.writeInt(this.f3475d ? 1 : 0);
        e.X(parcel, 5, 4);
        parcel.writeInt(this.f3476e ? 1 : 0);
        e.V(parcel, iT);
    }
}
