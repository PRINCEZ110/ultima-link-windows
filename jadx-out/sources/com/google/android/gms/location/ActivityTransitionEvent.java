package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import c3.m;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public class ActivityTransitionEvent extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ActivityTransitionEvent> CREATOR = new e(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3657c;

    public ActivityTransitionEvent(int i3, int i6, long j2) {
        boolean z4 = false;
        if (i6 >= 0 && i6 <= 1) {
            z4 = true;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 30);
        sb.append("Transition type ");
        sb.append(i6);
        sb.append(" is not valid.");
        m.a(sb.toString(), z4);
        this.f3655a = i3;
        this.f3656b = i6;
        this.f3657c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityTransitionEvent)) {
            return false;
        }
        ActivityTransitionEvent activityTransitionEvent = (ActivityTransitionEvent) obj;
        return this.f3655a == activityTransitionEvent.f3655a && this.f3656b == activityTransitionEvent.f3656b && this.f3657c == activityTransitionEvent.f3657c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3655a), Integer.valueOf(this.f3656b), Long.valueOf(this.f3657c)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i3 = this.f3655a;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i3).length() + 13);
        sb2.append("ActivityType ");
        sb2.append(i3);
        sb.append(sb2.toString());
        sb.append(" ");
        int i6 = this.f3656b;
        StringBuilder sb3 = new StringBuilder(String.valueOf(i6).length() + 15);
        sb3.append("TransitionType ");
        sb3.append(i6);
        sb.append(sb3.toString());
        sb.append(" ");
        long j2 = this.f3657c;
        StringBuilder sb4 = new StringBuilder(String.valueOf(j2).length() + 21);
        sb4.append("ElapsedRealTimeNanos ");
        sb4.append(j2);
        sb.append(sb4.toString());
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        m.d(parcel);
        int iT = o3.e.T(parcel, 20293);
        o3.e.X(parcel, 1, 4);
        parcel.writeInt(this.f3655a);
        o3.e.X(parcel, 2, 4);
        parcel.writeInt(this.f3656b);
        o3.e.X(parcel, 3, 8);
        parcel.writeLong(this.f3657c);
        o3.e.V(parcel, iT);
    }
}
