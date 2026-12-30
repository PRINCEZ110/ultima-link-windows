package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o3.e;
import v3.a;

/* JADX INFO: loaded from: classes.dex */
public final class zam extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zam> CREATOR = new a(25);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FastJsonResponse$Field f3532c;

    public zam(int i3, String str, FastJsonResponse$Field fastJsonResponse$Field) {
        this.f3530a = i3;
        this.f3531b = str;
        this.f3532c = fastJsonResponse$Field;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3530a);
        e.P(parcel, 2, this.f3531b);
        e.O(parcel, 3, this.f3532c, i3);
        e.V(parcel, iT);
    }

    public zam(String str, FastJsonResponse$Field fastJsonResponse$Field) {
        this.f3530a = 1;
        this.f3531b = str;
        this.f3532c = fastJsonResponse$Field;
    }
}
