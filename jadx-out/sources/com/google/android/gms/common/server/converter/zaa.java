package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.n;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public final class zaa extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zaa> CREATOR = new n(24);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StringToIntConverter f3507b;

    public zaa(int i3, StringToIntConverter stringToIntConverter) {
        this.f3506a = i3;
        this.f3507b = stringToIntConverter;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3506a);
        e.O(parcel, 2, this.f3507b, i3);
        e.V(parcel, iT);
    }

    public zaa(StringToIntConverter stringToIntConverter) {
        this.f3506a = 1;
        this.f3507b = stringToIntConverter;
    }
}
