package com.google.android.gms.location;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import c3.m;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.location.h;
import com.google.android.gms.internal.location.zze;
import java.util.Arrays;
import o3.e;
import s3.b;
import v3.a;

/* JADX INFO: loaded from: classes.dex */
public final class LastLocationRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LastLocationRequest> CREATOR = new a(29);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final zze f3688d;

    public LastLocationRequest(long j2, int i3, boolean z4, zze zzeVar) {
        this.f3685a = j2;
        this.f3686b = i3;
        this.f3687c = z4;
        this.f3688d = zzeVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LastLocationRequest)) {
            return false;
        }
        LastLocationRequest lastLocationRequest = (LastLocationRequest) obj;
        return this.f3685a == lastLocationRequest.f3685a && this.f3686b == lastLocationRequest.f3686b && this.f3687c == lastLocationRequest.f3687c && m.g(this.f3688d, lastLocationRequest.f3688d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f3685a), Integer.valueOf(this.f3686b), Boolean.valueOf(this.f3687c)});
    }

    public final String toString() {
        StringBuilder sbQ = n.q("LastLocationRequest[");
        long j2 = this.f3685a;
        if (j2 != Long.MAX_VALUE) {
            sbQ.append("maxAge=");
            h.a(j2, sbQ);
        }
        int i3 = this.f3686b;
        if (i3 != 0) {
            sbQ.append(", ");
            sbQ.append(b.b(i3));
        }
        if (this.f3687c) {
            sbQ.append(", bypass");
        }
        zze zzeVar = this.f3688d;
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
        parcel.writeLong(this.f3685a);
        e.X(parcel, 2, 4);
        parcel.writeInt(this.f3686b);
        e.X(parcel, 3, 4);
        parcel.writeInt(this.f3687c ? 1 : 0);
        e.O(parcel, 5, this.f3688d, i3);
        e.V(parcel, iT);
    }
}
