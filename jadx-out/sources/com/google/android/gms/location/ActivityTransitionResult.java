package com.google.android.gms.location;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import c3.m;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public class ActivityTransitionResult extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ActivityTransitionResult> CREATOR = new e(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f3663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f3664b;

    public ActivityTransitionResult(ArrayList arrayList, Bundle bundle) {
        this.f3664b = null;
        m.e(arrayList, "transitionEvents list can't be null.");
        if (!arrayList.isEmpty()) {
            for (int i3 = 1; i3 < arrayList.size(); i3++) {
                int i6 = i3 - 1;
                m.b(((ActivityTransitionEvent) arrayList.get(i3)).f3657c >= ((ActivityTransitionEvent) arrayList.get(i6)).f3657c, "Transition out of order: ts1=%d, ts2=%d", Long.valueOf(((ActivityTransitionEvent) arrayList.get(i3)).f3657c), Long.valueOf(((ActivityTransitionEvent) arrayList.get(i6)).f3657c));
            }
        }
        this.f3663a = Collections.unmodifiableList(arrayList);
        this.f3664b = bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f3663a.equals(((ActivityTransitionResult) obj).f3663a);
    }

    public final int hashCode() {
        return this.f3663a.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        m.d(parcel);
        int iT = o3.e.T(parcel, 20293);
        o3.e.S(parcel, 1, this.f3663a);
        o3.e.J(parcel, 2, this.f3664b);
        o3.e.V(parcel, iT);
    }
}
