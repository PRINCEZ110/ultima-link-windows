package com.google.android.gms.common.server;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o3.e;
import v3.a;

/* JADX INFO: loaded from: classes.dex */
public class FavaDiagnosticsEntity extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<FavaDiagnosticsEntity> CREATOR = new a(23);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3502c;

    public FavaDiagnosticsEntity(int i3, String str, int i6) {
        this.f3500a = i3;
        this.f3501b = str;
        this.f3502c = i6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3500a);
        e.P(parcel, 2, this.f3501b);
        e.X(parcel, 3, 4);
        parcel.writeInt(this.f3502c);
        e.V(parcel, iT);
    }
}
