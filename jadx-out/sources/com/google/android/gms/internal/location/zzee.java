package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzee extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzee> CREATOR = new v3.a(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IBinder f3584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IBinder f3585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PendingIntent f3586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3587e;

    public zzee(int i3, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, String str) {
        this.f3583a = i3;
        this.f3584b = iBinder;
        this.f3585c = iBinder2;
        this.f3586d = pendingIntent;
        this.f3587e = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.X(parcel, 1, 4);
        parcel.writeInt(this.f3583a);
        o3.e.L(parcel, 2, this.f3584b);
        o3.e.L(parcel, 3, this.f3585c);
        o3.e.O(parcel, 4, this.f3586d, i3);
        o3.e.P(parcel, 6, this.f3587e);
        o3.e.V(parcel, iT);
    }
}
