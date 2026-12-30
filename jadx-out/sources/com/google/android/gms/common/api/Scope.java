package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.databinding.n;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class Scope extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new n(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3399b;

    public Scope(int i3, String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("scopeUri must not be null or empty");
        }
        this.f3398a = i3;
        this.f3399b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f3399b.equals(((Scope) obj).f3399b);
    }

    public final int hashCode() {
        return this.f3399b.hashCode();
    }

    public final String toString() {
        return this.f3399b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.X(parcel, 1, 4);
        parcel.writeInt(this.f3398a);
        o3.e.P(parcel, 2, this.f3399b);
        o3.e.V(parcel, iT);
    }
}
