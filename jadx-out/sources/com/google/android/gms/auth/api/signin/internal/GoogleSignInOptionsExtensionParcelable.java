package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public class GoogleSignInOptionsExtensionParcelable extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GoogleSignInOptionsExtensionParcelable> CREATOR = new e(25);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f3383c;

    public GoogleSignInOptionsExtensionParcelable(int i3, int i6, Bundle bundle) {
        this.f3381a = i3;
        this.f3382b = i6;
        this.f3383c = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.X(parcel, 1, 4);
        parcel.writeInt(this.f3381a);
        o3.e.X(parcel, 2, 4);
        parcel.writeInt(this.f3382b);
        o3.e.J(parcel, 3, this.f3383c);
        o3.e.V(parcel, iT);
    }
}
