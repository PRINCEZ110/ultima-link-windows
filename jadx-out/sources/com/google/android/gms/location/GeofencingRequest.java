package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public class GeofencingRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GeofencingRequest> CREATOR = new d(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f3682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3684c;

    public GeofencingRequest(int i3, String str, ArrayList arrayList) {
        this.f3682a = arrayList;
        this.f3683b = i3;
        this.f3684c = str;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f3682a);
        int length = strValueOf.length();
        int i3 = this.f3683b;
        StringBuilder sb = new StringBuilder(length + 45 + String.valueOf(i3).length() + 1);
        sb.append("GeofencingRequest[geofences=");
        sb.append(strValueOf);
        sb.append(", initialTrigger=");
        sb.append(i3);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.S(parcel, 1, this.f3682a);
        e.X(parcel, 2, 4);
        parcel.writeInt(this.f3683b);
        e.P(parcel, 4, this.f3684c);
        e.V(parcel, iT);
    }
}
