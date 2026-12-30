package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.n;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public final class zzk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzk> CREATOR = new n(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bundle f3482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Feature[] f3483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ConnectionTelemetryConfiguration f3485d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.J(parcel, 1, this.f3482a);
        e.R(parcel, 2, this.f3483b, i3);
        int i6 = this.f3484c;
        e.X(parcel, 3, 4);
        parcel.writeInt(i6);
        e.O(parcel, 4, this.f3485d, i3);
        e.V(parcel, iT);
    }
}
