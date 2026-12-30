package com.google.android.gms.common;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public final class zzo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzo> CREATOR = new d(29);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f3552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3553e;
    public final boolean f;

    public zzo(String str, boolean z4, boolean z6, IBinder iBinder, boolean z7, boolean z8) {
        this.f3549a = str;
        this.f3550b = z4;
        this.f3551c = z6;
        this.f3552d = (Context) n3.d.h(n3.d.g(iBinder));
        this.f3553e = z7;
        this.f = z8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.P(parcel, 1, this.f3549a);
        e.X(parcel, 2, 4);
        parcel.writeInt(this.f3550b ? 1 : 0);
        e.X(parcel, 3, 4);
        parcel.writeInt(this.f3551c ? 1 : 0);
        e.L(parcel, 4, new n3.d(this.f3552d));
        e.X(parcel, 5, 4);
        parcel.writeInt(this.f3553e ? 1 : 0);
        e.X(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        e.V(parcel, iT);
    }
}
