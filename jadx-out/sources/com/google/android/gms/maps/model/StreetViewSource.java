package com.google.android.gms.maps.model;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public final class StreetViewSource extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StreetViewSource> CREATOR = new e(13);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final StreetViewSource f3883b = new StreetViewSource(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3884a;

    public StreetViewSource(int i3) {
        this.f3884a = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StreetViewSource) && this.f3884a == ((StreetViewSource) obj).f3884a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3884a)});
    }

    public final String toString() {
        String strF;
        int i3 = this.f3884a;
        if (i3 != 0) {
            strF = i3 != 1 ? n.f(i3, "UNKNOWN(", ")") : "OUTDOOR";
        } else {
            strF = "DEFAULT";
        }
        return "StreetViewSource:".concat(strF);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.X(parcel, 2, 4);
        parcel.writeInt(this.f3884a);
        o3.e.V(parcel, iT);
    }
}
