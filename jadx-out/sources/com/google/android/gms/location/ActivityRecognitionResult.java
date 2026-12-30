package com.google.android.gms.location;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import c3.m;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public class ActivityRecognitionResult extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<ActivityRecognitionResult> CREATOR = new e(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f3648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f3649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f3650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bundle f3652e;

    public static boolean R(Bundle bundle, Bundle bundle2) {
        int length;
        if (bundle == null) {
            return bundle2 == null;
        }
        if (bundle2 == null || bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            if (!bundle2.containsKey(str)) {
                return false;
            }
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if (obj == null) {
                if (obj2 != null) {
                    return false;
                }
            } else if (obj instanceof Bundle) {
                if (!R(bundle.getBundle(str), bundle2.getBundle(str))) {
                    return false;
                }
            } else {
                if (obj.getClass().isArray()) {
                    if (obj2 != null && obj2.getClass().isArray() && (length = Array.getLength(obj)) == Array.getLength(obj2)) {
                        for (int i3 = 0; i3 < length; i3++) {
                            if (m.g(Array.get(obj, i3), Array.get(obj2, i3))) {
                            }
                        }
                    }
                    return false;
                }
                if (!obj.equals(obj2)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ActivityRecognitionResult activityRecognitionResult = (ActivityRecognitionResult) obj;
        return this.f3649b == activityRecognitionResult.f3649b && this.f3650c == activityRecognitionResult.f3650c && this.f3651d == activityRecognitionResult.f3651d && m.g(this.f3648a, activityRecognitionResult.f3648a) && R(this.f3652e, activityRecognitionResult.f3652e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f3649b), Long.valueOf(this.f3650c), Integer.valueOf(this.f3651d), this.f3648a, this.f3652e});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f3648a);
        long j2 = this.f3649b;
        long j5 = this.f3650c;
        int length = strValueOf.length();
        StringBuilder sb = new StringBuilder(length + 59 + String.valueOf(j2).length() + 24 + String.valueOf(j5).length() + 1);
        sb.append("ActivityRecognitionResult [probableActivities=");
        sb.append(strValueOf);
        sb.append(", timeMillis=");
        sb.append(j2);
        sb.append(", elapsedRealtimeMillis=");
        sb.append(j5);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.S(parcel, 1, this.f3648a);
        long j2 = this.f3649b;
        o3.e.X(parcel, 2, 8);
        parcel.writeLong(j2);
        long j5 = this.f3650c;
        o3.e.X(parcel, 3, 8);
        parcel.writeLong(j5);
        int i6 = this.f3651d;
        o3.e.X(parcel, 4, 4);
        parcel.writeInt(i6);
        o3.e.J(parcel, 5, this.f3652e);
        o3.e.V(parcel, iT);
    }
}
