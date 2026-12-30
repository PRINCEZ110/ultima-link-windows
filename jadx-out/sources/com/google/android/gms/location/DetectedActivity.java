package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import c3.m;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public class DetectedActivity extends AbstractSafeParcelable {
    public static final Parcelable.Creator<DetectedActivity> CREATOR = new e(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3673b;

    public DetectedActivity(int i3, int i6) {
        this.f3672a = i3;
        this.f3673b = i6;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof DetectedActivity) {
            DetectedActivity detectedActivity = (DetectedActivity) obj;
            if (this.f3672a == detectedActivity.f3672a && this.f3673b == detectedActivity.f3673b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3672a), Integer.valueOf(this.f3673b)});
    }

    public final String toString() {
        String string;
        int i3 = this.f3672a;
        if (i3 > 22 || i3 < 0) {
            i3 = 4;
        }
        if (i3 == 0) {
            string = "IN_VEHICLE";
        } else if (i3 == 1) {
            string = "ON_BICYCLE";
        } else if (i3 == 2) {
            string = "ON_FOOT";
        } else if (i3 == 3) {
            string = "STILL";
        } else if (i3 == 4) {
            string = "UNKNOWN";
        } else if (i3 == 5) {
            string = "TILTING";
        } else if (i3 == 7) {
            string = "WALKING";
        } else if (i3 == 8) {
            string = "RUNNING";
        } else if (i3 != 16) {
            string = i3 != 17 ? Integer.toString(i3) : "IN_RAIL_VEHICLE";
        } else {
            string = "IN_ROAD_VEHICLE";
        }
        int length = String.valueOf(string).length();
        int i6 = this.f3673b;
        StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + length + 36 + 1);
        sb.append("DetectedActivity [type=");
        sb.append(string);
        sb.append(", confidence=");
        sb.append(i6);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        m.d(parcel);
        int iT = o3.e.T(parcel, 20293);
        o3.e.X(parcel, 1, 4);
        parcel.writeInt(this.f3672a);
        o3.e.X(parcel, 2, 4);
        parcel.writeInt(this.f3673b);
        o3.e.V(parcel, iT);
    }
}
