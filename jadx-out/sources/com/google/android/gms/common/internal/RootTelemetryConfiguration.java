package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o3.e;
import v3.a;

/* JADX INFO: loaded from: classes.dex */
public class RootTelemetryConfiguration extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RootTelemetryConfiguration> CREATOR = new a(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3465e;

    public RootTelemetryConfiguration(int i3, int i6, int i7, boolean z4, boolean z6) {
        this.f3461a = i3;
        this.f3462b = z4;
        this.f3463c = z6;
        this.f3464d = i6;
        this.f3465e = i7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3461a);
        e.X(parcel, 2, 4);
        parcel.writeInt(this.f3462b ? 1 : 0);
        e.X(parcel, 3, 4);
        parcel.writeInt(this.f3463c ? 1 : 0);
        e.X(parcel, 4, 4);
        parcel.writeInt(this.f3464d);
        e.X(parcel, 5, 4);
        parcel.writeInt(this.f3465e);
        e.V(parcel, iT);
    }
}
