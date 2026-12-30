package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import n3.d;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public class StampStyle extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StampStyle> CREATOR = new e(22);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t4.b f3872a;

    public StampStyle(IBinder iBinder) {
        this.f3872a = new t4.b(d.g(iBinder));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.L(parcel, 2, ((n3.b) this.f3872a.f10355a).asBinder());
        o3.e.V(parcel, iT);
    }
}
