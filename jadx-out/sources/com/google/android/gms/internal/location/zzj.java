package com.google.android.gms.internal.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.n;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = new n(19);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zzh f3619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s3.i f3620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f3621d;

    public zzj(int i3, zzh zzhVar, IBinder iBinder, IBinder iBinder2) {
        s3.i gVar;
        this.f3618a = i3;
        this.f3619b = zzhVar;
        k kVar = null;
        if (iBinder == null) {
            gVar = null;
        } else {
            int i6 = s3.h.f10137b;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.IDeviceOrientationListener");
            gVar = iInterfaceQueryLocalInterface instanceof s3.i ? (s3.i) iInterfaceQueryLocalInterface : new s3.g(iBinder, "com.google.android.gms.location.IDeviceOrientationListener", 0);
        }
        this.f3620c = gVar;
        if (iBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            kVar = iInterfaceQueryLocalInterface2 instanceof k ? (k) iInterfaceQueryLocalInterface2 : new k(iBinder2);
        }
        this.f3621d = kVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.X(parcel, 1, 4);
        parcel.writeInt(this.f3618a);
        o3.e.O(parcel, 2, this.f3619b, i3);
        IInterface iInterface = this.f3620c;
        o3.e.L(parcel, 3, iInterface == null ? null : ((a) iInterface).f3563b);
        k kVar = this.f3621d;
        o3.e.L(parcel, 4, kVar != null ? kVar.f3563b : null);
        o3.e.V(parcel, iT);
    }
}
