package com.google.android.gms.location;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import c3.m;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.location.zze;
import java.util.Arrays;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public final class zzad extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzad> CREATOR = new e(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zze f3734b;

    public zzad(boolean z4, zze zzeVar) {
        this.f3733a = z4;
        this.f3734b = zzeVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzad)) {
            return false;
        }
        zzad zzadVar = (zzad) obj;
        return this.f3733a == zzadVar.f3733a && m.g(this.f3734b, zzadVar.f3734b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f3733a)});
    }

    public final String toString() {
        StringBuilder sbQ = n.q("LocationAvailabilityRequest[");
        if (this.f3733a) {
            sbQ.append("bypass, ");
        }
        zze zzeVar = this.f3734b;
        if (zzeVar != null) {
            sbQ.append("impersonation=");
            sbQ.append(zzeVar);
            sbQ.append(", ");
        }
        sbQ.setLength(sbQ.length() - 2);
        sbQ.append(']');
        return sbQ.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.X(parcel, 1, 4);
        parcel.writeInt(this.f3733a ? 1 : 0);
        o3.e.O(parcel, 2, this.f3734b, i3);
        o3.e.V(parcel, iT);
    }
}
