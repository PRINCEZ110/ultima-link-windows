package com.google.android.gms.location;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import c3.m;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.location.h;
import com.google.android.gms.internal.location.zze;
import java.util.Arrays;
import o3.e;
import s3.b;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public final class CurrentLocationRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CurrentLocationRequest> CREATOR = new d(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3669e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final WorkSource f3670g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zze f3671h;

    public CurrentLocationRequest(long j2, int i3, int i6, long j5, boolean z4, int i7, WorkSource workSource, zze zzeVar) {
        this.f3665a = j2;
        this.f3666b = i3;
        this.f3667c = i6;
        this.f3668d = j5;
        this.f3669e = z4;
        this.f = i7;
        this.f3670g = workSource;
        this.f3671h = zzeVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof CurrentLocationRequest)) {
            return false;
        }
        CurrentLocationRequest currentLocationRequest = (CurrentLocationRequest) obj;
        return this.f3665a == currentLocationRequest.f3665a && this.f3666b == currentLocationRequest.f3666b && this.f3667c == currentLocationRequest.f3667c && this.f3668d == currentLocationRequest.f3668d && this.f3669e == currentLocationRequest.f3669e && this.f == currentLocationRequest.f && m.g(this.f3670g, currentLocationRequest.f3670g) && m.g(this.f3671h, currentLocationRequest.f3671h);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f3665a), Integer.valueOf(this.f3666b), Integer.valueOf(this.f3667c), Long.valueOf(this.f3668d)});
    }

    public final String toString() {
        String str;
        StringBuilder sbQ = n.q("CurrentLocationRequest[");
        sbQ.append(b.a(this.f3667c));
        long j2 = this.f3665a;
        if (j2 != Long.MAX_VALUE) {
            sbQ.append(", maxAge=");
            h.a(j2, sbQ);
        }
        long j5 = this.f3668d;
        if (j5 != Long.MAX_VALUE) {
            sbQ.append(", duration=");
            sbQ.append(j5);
            sbQ.append("ms");
        }
        int i3 = this.f3666b;
        if (i3 != 0) {
            sbQ.append(", ");
            sbQ.append(b.b(i3));
        }
        if (this.f3669e) {
            sbQ.append(", bypass");
        }
        int i6 = this.f;
        if (i6 != 0) {
            sbQ.append(", ");
            if (i6 == 0) {
                str = "THROTTLE_BACKGROUND";
            } else if (i6 == 1) {
                str = "THROTTLE_ALWAYS";
            } else {
                if (i6 != 2) {
                    throw new IllegalArgumentException();
                }
                str = "THROTTLE_NEVER";
            }
            sbQ.append(str);
        }
        WorkSource workSource = this.f3670g;
        if (!l3.b.a(workSource)) {
            sbQ.append(", workSource=");
            sbQ.append(workSource);
        }
        zze zzeVar = this.f3671h;
        if (zzeVar != null) {
            sbQ.append(", impersonation=");
            sbQ.append(zzeVar);
        }
        sbQ.append(']');
        return sbQ.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 8);
        parcel.writeLong(this.f3665a);
        e.X(parcel, 2, 4);
        parcel.writeInt(this.f3666b);
        e.X(parcel, 3, 4);
        parcel.writeInt(this.f3667c);
        e.X(parcel, 4, 8);
        parcel.writeLong(this.f3668d);
        e.X(parcel, 5, 4);
        parcel.writeInt(this.f3669e ? 1 : 0);
        e.O(parcel, 6, this.f3670g, i3);
        e.X(parcel, 7, 4);
        parcel.writeInt(this.f);
        e.O(parcel, 9, this.f3671h, i3);
        e.V(parcel, iT);
    }
}
