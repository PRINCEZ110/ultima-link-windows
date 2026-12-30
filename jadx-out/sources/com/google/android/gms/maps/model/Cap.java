package com.google.android.gms.maps.model;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import c3.m;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public class Cap extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Cap> CREATOR = new e(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t4.b f3788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Float f3789c;

    public Cap(int i3, t4.b bVar, Float f) {
        boolean z4 = true;
        boolean z6 = f != null && f.floatValue() > 0.0f;
        if (i3 == 3) {
            z4 = bVar != null && z6;
            i3 = 3;
        }
        m.a("Invalid Cap: type=" + i3 + " bitmapDescriptor=" + bVar + " bitmapRefWidth=" + f, z4);
        this.f3787a = i3;
        this.f3788b = bVar;
        this.f3789c = f;
    }

    public final Cap R() {
        int i3 = this.f3787a;
        if (i3 == 0) {
            return new ButtCap();
        }
        if (i3 == 1) {
            return new SquareCap(1, null, null);
        }
        if (i3 == 2) {
            return new RoundCap(2, null, null);
        }
        if (i3 != 3) {
            Log.w("Cap", "Unknown Cap type: " + i3);
            return this;
        }
        t4.b bVar = this.f3788b;
        m.f("bitmapDescriptor must not be null", bVar != null);
        Float f = this.f3789c;
        m.f("bitmapRefWidth must not be null", f != null);
        return new CustomCap(bVar, f.floatValue());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Cap)) {
            return false;
        }
        Cap cap = (Cap) obj;
        return this.f3787a == cap.f3787a && m.g(this.f3788b, cap.f3788b) && m.g(this.f3789c, cap.f3789c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3787a), this.f3788b, this.f3789c});
    }

    public String toString() {
        return n.l(new StringBuilder("[Cap: type="), this.f3787a, "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.X(parcel, 2, 4);
        parcel.writeInt(this.f3787a);
        t4.b bVar = this.f3788b;
        o3.e.L(parcel, 3, bVar == null ? null : ((n3.b) bVar.f10355a).asBinder());
        o3.e.K(parcel, 4, this.f3789c);
        o3.e.V(parcel, iT);
    }
}
