package com.google.android.gms.location;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import c3.m;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.location.h;
import com.google.android.gms.internal.location.zze;
import java.util.Arrays;
import o3.e;
import s3.b;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public final class LocationRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = new d(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f3698e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f3699g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3700h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f3701i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3702j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f3703k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f3704l;
    public final WorkSource m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final zze f3705n;

    public LocationRequest(int i3, long j2, long j5, long j6, long j7, long j8, int i6, float f, boolean z4, long j9, int i7, int i8, boolean z6, WorkSource workSource, zze zzeVar) {
        this.f3694a = i3;
        if (i3 == 105) {
            this.f3695b = Long.MAX_VALUE;
        } else {
            this.f3695b = j2;
        }
        this.f3696c = j5;
        this.f3697d = j6;
        this.f3698e = j7 == Long.MAX_VALUE ? j8 : Math.min(Math.max(1L, j7 - SystemClock.elapsedRealtime()), j8);
        this.f = i6;
        this.f3699g = f;
        this.f3700h = z4;
        this.f3701i = j9 != -1 ? j9 : j2;
        this.f3702j = i7;
        this.f3703k = i8;
        this.f3704l = z6;
        this.m = workSource;
        this.f3705n = zzeVar;
    }

    public static String S(long j2) {
        String string;
        if (j2 == Long.MAX_VALUE) {
            return "∞";
        }
        StringBuilder sb = h.f3573b;
        synchronized (sb) {
            sb.setLength(0);
            h.a(j2, sb);
            string = sb.toString();
        }
        return string;
    }

    public final boolean R() {
        long j2 = this.f3697d;
        return j2 > 0 && (j2 >> 1) >= this.f3695b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LocationRequest)) {
            return false;
        }
        LocationRequest locationRequest = (LocationRequest) obj;
        int i3 = locationRequest.f3694a;
        int i6 = this.f3694a;
        if (i6 != i3) {
            return false;
        }
        if ((i6 == 105 || this.f3695b == locationRequest.f3695b) && this.f3696c == locationRequest.f3696c && R() == locationRequest.R()) {
            return (!R() || this.f3697d == locationRequest.f3697d) && this.f3698e == locationRequest.f3698e && this.f == locationRequest.f && this.f3699g == locationRequest.f3699g && this.f3700h == locationRequest.f3700h && this.f3702j == locationRequest.f3702j && this.f3703k == locationRequest.f3703k && this.f3704l == locationRequest.f3704l && this.m.equals(locationRequest.m) && m.g(this.f3705n, locationRequest.f3705n);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3694a), Long.valueOf(this.f3695b), Long.valueOf(this.f3696c), this.m});
    }

    public final String toString() {
        String str;
        StringBuilder sbQ = n.q("Request[");
        int i3 = this.f3694a;
        long j2 = this.f3697d;
        long j5 = this.f3695b;
        if (i3 == 105) {
            sbQ.append(b.a(i3));
            if (j2 > 0) {
                sbQ.append("/");
                h.a(j2, sbQ);
            }
        } else {
            sbQ.append("@");
            if (R()) {
                h.a(j5, sbQ);
                sbQ.append("/");
                h.a(j2, sbQ);
            } else {
                h.a(j5, sbQ);
            }
            sbQ.append(" ");
            sbQ.append(b.a(i3));
        }
        long j6 = this.f3696c;
        if (i3 == 105 || j6 != j5) {
            sbQ.append(", minUpdateInterval=");
            sbQ.append(S(j6));
        }
        float f = this.f3699g;
        if (f > 0.0d) {
            sbQ.append(", minUpdateDistance=");
            sbQ.append(f);
        }
        long j7 = this.f3701i;
        if (i3 != 105 ? j7 != j5 : j7 != Long.MAX_VALUE) {
            sbQ.append(", maxUpdateAge=");
            sbQ.append(S(j7));
        }
        long j8 = this.f3698e;
        if (j8 != Long.MAX_VALUE) {
            sbQ.append(", duration=");
            h.a(j8, sbQ);
        }
        int i6 = this.f;
        if (i6 != Integer.MAX_VALUE) {
            sbQ.append(", maxUpdates=");
            sbQ.append(i6);
        }
        int i7 = this.f3703k;
        if (i7 != 0) {
            sbQ.append(", ");
            if (i7 == 0) {
                str = "THROTTLE_BACKGROUND";
            } else if (i7 == 1) {
                str = "THROTTLE_ALWAYS";
            } else {
                if (i7 != 2) {
                    throw new IllegalArgumentException();
                }
                str = "THROTTLE_NEVER";
            }
            sbQ.append(str);
        }
        int i8 = this.f3702j;
        if (i8 != 0) {
            sbQ.append(", ");
            sbQ.append(b.b(i8));
        }
        if (this.f3700h) {
            sbQ.append(", waitForAccurateLocation");
        }
        if (this.f3704l) {
            sbQ.append(", bypass");
        }
        WorkSource workSource = this.m;
        if (!l3.b.a(workSource)) {
            sbQ.append(", ");
            sbQ.append(workSource);
        }
        zze zzeVar = this.f3705n;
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
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3694a);
        e.X(parcel, 2, 8);
        parcel.writeLong(this.f3695b);
        e.X(parcel, 3, 8);
        parcel.writeLong(this.f3696c);
        e.X(parcel, 6, 4);
        parcel.writeInt(this.f);
        e.X(parcel, 7, 4);
        parcel.writeFloat(this.f3699g);
        e.X(parcel, 8, 8);
        parcel.writeLong(this.f3697d);
        e.X(parcel, 9, 4);
        parcel.writeInt(this.f3700h ? 1 : 0);
        e.X(parcel, 10, 8);
        parcel.writeLong(this.f3698e);
        e.X(parcel, 11, 8);
        parcel.writeLong(this.f3701i);
        e.X(parcel, 12, 4);
        parcel.writeInt(this.f3702j);
        e.X(parcel, 13, 4);
        parcel.writeInt(this.f3703k);
        e.X(parcel, 15, 4);
        parcel.writeInt(this.f3704l ? 1 : 0);
        e.O(parcel, 16, this.m, i3);
        e.O(parcel, 17, this.f3705n, i3);
        e.V(parcel, iT);
    }
}
