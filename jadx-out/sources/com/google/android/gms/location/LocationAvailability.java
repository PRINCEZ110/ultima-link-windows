package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.yscoco.lib.util.LicenseUtil;
import java.util.Arrays;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public final class LocationAvailability extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new d(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final zzal[] f3693e;

    public LocationAvailability(int i3, int i6, int i7, long j2, zzal[] zzalVarArr) {
        this.f3692d = i3 < 1000 ? 0 : LicenseUtil.VALIDATE_LINE;
        this.f3689a = i6;
        this.f3690b = i7;
        this.f3691c = j2;
        this.f3693e = zzalVarArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof LocationAvailability) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.f3689a == locationAvailability.f3689a && this.f3690b == locationAvailability.f3690b && this.f3691c == locationAvailability.f3691c && this.f3692d == locationAvailability.f3692d && Arrays.equals(this.f3693e, locationAvailability.f3693e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3692d)});
    }

    public final String toString() {
        boolean z4 = this.f3692d < 1000;
        StringBuilder sb = new StringBuilder(String.valueOf(z4).length() + 22);
        sb.append("LocationAvailability[");
        sb.append(z4);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3689a);
        e.X(parcel, 2, 4);
        parcel.writeInt(this.f3690b);
        e.X(parcel, 3, 8);
        parcel.writeLong(this.f3691c);
        e.X(parcel, 4, 4);
        int i6 = this.f3692d;
        parcel.writeInt(i6);
        e.R(parcel, 5, this.f3693e, i3);
        int i7 = i6 >= 1000 ? 0 : 1;
        e.X(parcel, 6, 4);
        parcel.writeInt(i7);
        e.V(parcel, iT);
    }
}
