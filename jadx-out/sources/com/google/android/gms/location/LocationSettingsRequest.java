package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public final class LocationSettingsRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LocationSettingsRequest> CREATOR = new d(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f3708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3710c;

    public LocationSettingsRequest(ArrayList arrayList, boolean z4, boolean z6) {
        this.f3708a = arrayList;
        this.f3709b = z4;
        this.f3710c = z6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.S(parcel, 1, Collections.unmodifiableList(this.f3708a));
        e.X(parcel, 2, 4);
        parcel.writeInt(this.f3709b ? 1 : 0);
        e.X(parcel, 3, 4);
        parcel.writeInt(this.f3710c ? 1 : 0);
        e.V(parcel, iT);
    }
}
