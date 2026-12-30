package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzl> CREATOR = new v3.a(19);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Status f3622a;

    public zzl(Status status) {
        this.f3622a = status;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.O(parcel, 1, this.f3622a, i3);
        o3.e.V(parcel, iT);
    }
}
