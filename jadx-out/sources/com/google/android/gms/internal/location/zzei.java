package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import s3.m;
import s3.n;
import s3.o;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class zzei extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzei> CREATOR = new v3.a(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zzeg f3590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f3591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s3.l f3592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PendingIntent f3593e;
    public final k f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3594g;

    public zzei(int i3, zzeg zzegVar, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, IBinder iBinder3, String str) {
        o mVar;
        s3.l jVar;
        this.f3589a = i3;
        this.f3590b = zzegVar;
        k kVar = null;
        if (iBinder != null) {
            int i6 = n.f10139b;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationListener");
            mVar = iInterfaceQueryLocalInterface instanceof o ? (o) iInterfaceQueryLocalInterface : new m(iBinder, "com.google.android.gms.location.ILocationListener", 0);
        } else {
            mVar = null;
        }
        this.f3591c = mVar;
        this.f3593e = pendingIntent;
        if (iBinder2 != null) {
            int i7 = s3.k.f10138b;
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
            jVar = iInterfaceQueryLocalInterface2 instanceof s3.l ? (s3.l) iInterfaceQueryLocalInterface2 : new s3.j(iBinder2, "com.google.android.gms.location.ILocationCallback", 0);
        } else {
            jVar = null;
        }
        this.f3592d = jVar;
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface3 = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            kVar = iInterfaceQueryLocalInterface3 instanceof k ? (k) iInterfaceQueryLocalInterface3 : new k(iBinder3);
        }
        this.f = kVar;
        this.f3594g = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.X(parcel, 1, 4);
        parcel.writeInt(this.f3589a);
        o3.e.O(parcel, 2, this.f3590b, i3);
        IInterface iInterface = this.f3591c;
        o3.e.L(parcel, 3, iInterface == null ? null : ((a) iInterface).f3563b);
        o3.e.O(parcel, 4, this.f3593e, i3);
        IInterface iInterface2 = this.f3592d;
        o3.e.L(parcel, 5, iInterface2 == null ? null : ((a) iInterface2).f3563b);
        k kVar = this.f;
        o3.e.L(parcel, 6, kVar != null ? kVar.f3563b : null);
        o3.e.P(parcel, 8, this.f3594g);
        o3.e.V(parcel, iT);
    }
}
