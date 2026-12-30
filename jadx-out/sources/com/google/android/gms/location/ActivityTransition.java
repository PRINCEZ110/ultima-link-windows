package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import c3.m;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public class ActivityTransition extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ActivityTransition> CREATOR = new d(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3654b;

    public ActivityTransition(int i3, int i6) {
        this.f3653a = i3;
        this.f3654b = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityTransition)) {
            return false;
        }
        ActivityTransition activityTransition = (ActivityTransition) obj;
        return this.f3653a == activityTransition.f3653a && this.f3654b == activityTransition.f3654b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3653a), Integer.valueOf(this.f3654b)});
    }

    public final String toString() {
        int i3 = this.f3653a;
        int length = String.valueOf(i3).length();
        int i6 = this.f3654b;
        StringBuilder sb = new StringBuilder(length + 52 + String.valueOf(i6).length() + 1);
        sb.append("ActivityTransition [mActivityType=");
        sb.append(i3);
        sb.append(", mTransitionType=");
        sb.append(i6);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        m.d(parcel);
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3653a);
        e.X(parcel, 2, 4);
        parcel.writeInt(this.f3654b);
        e.V(parcel, iT);
    }
}
