package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o3.e;
import v3.a;

/* JADX INFO: loaded from: classes.dex */
public class ConnectionTelemetryConfiguration extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ConnectionTelemetryConfiguration> CREATOR = new a(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RootTelemetryConfiguration f3434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f3437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3438e;
    public final int[] f;

    public ConnectionTelemetryConfiguration(RootTelemetryConfiguration rootTelemetryConfiguration, boolean z4, boolean z6, int[] iArr, int i3, int[] iArr2) {
        this.f3434a = rootTelemetryConfiguration;
        this.f3435b = z4;
        this.f3436c = z6;
        this.f3437d = iArr;
        this.f3438e = i3;
        this.f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.O(parcel, 1, this.f3434a, i3);
        e.X(parcel, 2, 4);
        parcel.writeInt(this.f3435b ? 1 : 0);
        e.X(parcel, 3, 4);
        parcel.writeInt(this.f3436c ? 1 : 0);
        e.M(parcel, 4, this.f3437d);
        e.X(parcel, 5, 4);
        parcel.writeInt(this.f3438e);
        e.M(parcel, 6, this.f);
        e.V(parcel, iT);
    }
}
