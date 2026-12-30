package com.google.android.gms.common.data;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import c3.m;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o3.e;
import v3.a;

/* JADX INFO: loaded from: classes.dex */
public class BitmapTeleporter extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<BitmapTeleporter> CREATOR = new a(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ParcelFileDescriptor f3417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3418c;

    public BitmapTeleporter(int i3, ParcelFileDescriptor parcelFileDescriptor, int i6) {
        this.f3416a = i3;
        this.f3417b = parcelFileDescriptor;
        this.f3418c = i6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        if (this.f3417b == null) {
            m.d(null);
            throw null;
        }
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3416a);
        e.O(parcel, 2, this.f3417b, i3 | 1);
        e.X(parcel, 3, 4);
        parcel.writeInt(this.f3418c);
        e.V(parcel, iT);
        this.f3417b = null;
    }
}
