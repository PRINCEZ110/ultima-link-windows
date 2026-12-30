package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o3.e;
import v3.a;

/* JADX INFO: loaded from: classes.dex */
public class MethodInvocation extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MethodInvocation> CREATOR = new a(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f3457e;
    public final String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3458g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3459h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3460i;

    public MethodInvocation(int i3, int i6, int i7, long j2, long j5, String str, String str2, int i8, int i9) {
        this.f3453a = i3;
        this.f3454b = i6;
        this.f3455c = i7;
        this.f3456d = j2;
        this.f3457e = j5;
        this.f = str;
        this.f3458g = str2;
        this.f3459h = i8;
        this.f3460i = i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3453a);
        e.X(parcel, 2, 4);
        parcel.writeInt(this.f3454b);
        e.X(parcel, 3, 4);
        parcel.writeInt(this.f3455c);
        e.X(parcel, 4, 8);
        parcel.writeLong(this.f3456d);
        e.X(parcel, 5, 8);
        parcel.writeLong(this.f3457e);
        e.P(parcel, 6, this.f);
        e.P(parcel, 7, this.f3458g);
        e.X(parcel, 8, 4);
        parcel.writeInt(this.f3459h);
        e.X(parcel, 9, 4);
        parcel.writeInt(this.f3460i);
        e.V(parcel, iT);
    }
}
