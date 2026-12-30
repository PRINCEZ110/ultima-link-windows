package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public final class zag extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zag> CREATOR = new e(26);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f3908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3909b;

    public zag(String str, ArrayList arrayList) {
        this.f3908a = arrayList;
        this.f3909b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.Q(parcel, 1, this.f3908a);
        o3.e.P(parcel, 2, this.f3909b);
        o3.e.V(parcel, iT);
    }
}
