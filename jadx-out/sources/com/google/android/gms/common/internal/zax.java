package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.n;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public final class zax extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zax> CREATOR = new n(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Scope[] f3480d;

    public zax(int i3, int i6, int i7, Scope[] scopeArr) {
        this.f3477a = i3;
        this.f3478b = i6;
        this.f3479c = i7;
        this.f3480d = scopeArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3477a);
        e.X(parcel, 2, 4);
        parcel.writeInt(this.f3478b);
        e.X(parcel, 3, 4);
        parcel.writeInt(this.f3479c);
        e.R(parcel, 4, this.f3480d, i3);
        e.V(parcel, iT);
    }
}
