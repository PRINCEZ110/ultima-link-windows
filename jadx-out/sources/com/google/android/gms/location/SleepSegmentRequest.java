package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import c3.m;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public class SleepSegmentRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SleepSegmentRequest> CREATOR = new d(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f3731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3732b;

    public SleepSegmentRequest(int i3, ArrayList arrayList) {
        this.f3731a = arrayList;
        this.f3732b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SleepSegmentRequest)) {
            return false;
        }
        SleepSegmentRequest sleepSegmentRequest = (SleepSegmentRequest) obj;
        return m.g(this.f3731a, sleepSegmentRequest.f3731a) && this.f3732b == sleepSegmentRequest.f3732b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3731a, Integer.valueOf(this.f3732b)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        m.d(parcel);
        int iT = e.T(parcel, 20293);
        e.S(parcel, 1, this.f3731a);
        e.X(parcel, 2, 4);
        parcel.writeInt(this.f3732b);
        e.V(parcel, iT);
    }
}
