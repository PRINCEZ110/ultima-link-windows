package com.google.android.gms.signin.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public final class zaa extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zaa> CREATOR = new d(26);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Intent f3907c;

    public zaa(int i3, int i6, Intent intent) {
        this.f3905a = i3;
        this.f3906b = i6;
        this.f3907c = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3905a);
        e.X(parcel, 2, 4);
        parcel.writeInt(this.f3906b);
        e.O(parcel, 3, this.f3907c, i3);
        e.V(parcel, iT);
    }
}
