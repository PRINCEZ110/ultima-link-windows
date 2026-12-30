package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.n;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public class ModuleAvailabilityResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ModuleAvailabilityResponse> CREATOR = new n(21);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3487b;

    public ModuleAvailabilityResponse(int i3, boolean z4) {
        this.f3486a = z4;
        this.f3487b = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3486a ? 1 : 0);
        e.X(parcel, 2, 4);
        parcel.writeInt(this.f3487b);
        e.V(parcel, iT);
    }
}
