package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import c3.m;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public class SleepSegmentEvent extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SleepSegmentEvent> CREATOR = new e(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3730e;

    public SleepSegmentEvent(long j2, long j5, int i3, int i6, int i7) {
        m.a("endTimeMillis must be greater than or equal to startTimeMillis", j2 <= j5);
        this.f3726a = j2;
        this.f3727b = j5;
        this.f3728c = i3;
        this.f3729d = i6;
        this.f3730e = i7;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof SleepSegmentEvent) {
            SleepSegmentEvent sleepSegmentEvent = (SleepSegmentEvent) obj;
            if (this.f3726a == sleepSegmentEvent.f3726a && this.f3727b == sleepSegmentEvent.f3727b && this.f3728c == sleepSegmentEvent.f3728c && this.f3729d == sleepSegmentEvent.f3729d && this.f3730e == sleepSegmentEvent.f3730e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f3726a), Long.valueOf(this.f3727b), Integer.valueOf(this.f3728c)});
    }

    public final String toString() {
        long j2 = this.f3726a;
        int length = String.valueOf(j2).length();
        long j5 = this.f3727b;
        int length2 = String.valueOf(j5).length();
        int i3 = this.f3728c;
        StringBuilder sb = new StringBuilder(length + 24 + length2 + 9 + String.valueOf(i3).length());
        sb.append("startMillis=");
        sb.append(j2);
        sb.append(", endMillis=");
        sb.append(j5);
        sb.append(", status=");
        sb.append(i3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        m.d(parcel);
        int iT = o3.e.T(parcel, 20293);
        o3.e.X(parcel, 1, 8);
        parcel.writeLong(this.f3726a);
        o3.e.X(parcel, 2, 8);
        parcel.writeLong(this.f3727b);
        o3.e.X(parcel, 3, 4);
        parcel.writeInt(this.f3728c);
        o3.e.X(parcel, 4, 4);
        parcel.writeInt(this.f3729d);
        o3.e.X(parcel, 5, 4);
        parcel.writeInt(this.f3730e);
        o3.e.V(parcel, iT);
    }
}
