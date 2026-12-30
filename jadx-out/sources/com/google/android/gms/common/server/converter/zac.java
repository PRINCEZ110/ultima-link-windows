package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.n;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public final class zac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zac> CREATOR = new n(25);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3510c;

    public zac(int i3, String str, int i6) {
        this.f3508a = i3;
        this.f3509b = str;
        this.f3510c = i6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3508a);
        e.P(parcel, 2, this.f3509b);
        e.X(parcel, 3, 4);
        parcel.writeInt(this.f3510c);
        e.V(parcel, iT);
    }

    public zac(String str, int i3) {
        this.f3508a = 1;
        this.f3509b = str;
        this.f3510c = i3;
    }
}
