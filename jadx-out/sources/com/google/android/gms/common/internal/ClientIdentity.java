package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import c3.m;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o3.e;
import v3.a;

/* JADX INFO: loaded from: classes.dex */
public class ClientIdentity extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ClientIdentity> CREATOR = new a(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3433b;

    public ClientIdentity(int i3, String str) {
        this.f3432a = i3;
        this.f3433b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClientIdentity)) {
            return false;
        }
        ClientIdentity clientIdentity = (ClientIdentity) obj;
        return clientIdentity.f3432a == this.f3432a && m.g(clientIdentity.f3433b, this.f3433b);
    }

    public final int hashCode() {
        return this.f3432a;
    }

    public final String toString() {
        return this.f3432a + ":" + this.f3433b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3432a);
        e.P(parcel, 2, this.f3433b);
        e.V(parcel, iT);
    }
}
