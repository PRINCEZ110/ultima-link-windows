package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public final class DeviceOrientationRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<DeviceOrientationRequest> CREATOR = new e(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3681b;

    public DeviceOrientationRequest(long j2, boolean z4) {
        this.f3680a = j2;
        this.f3681b = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceOrientationRequest)) {
            return false;
        }
        DeviceOrientationRequest deviceOrientationRequest = (DeviceOrientationRequest) obj;
        return this.f3680a == deviceOrientationRequest.f3680a && this.f3681b == deviceOrientationRequest.f3681b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f3680a), Boolean.valueOf(this.f3681b)});
    }

    public final String toString() {
        long j2 = this.f3680a;
        int length = String.valueOf(j2).length();
        String str = true != this.f3681b ? "" : ", withVelocity";
        StringBuilder sb = new StringBuilder(str.length() + length + 46 + 1);
        sb.append("DeviceOrientationRequest[samplingPeriodMicros=");
        sb.append(j2);
        sb.append(str);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.X(parcel, 2, 8);
        parcel.writeLong(this.f3680a);
        o3.e.X(parcel, 6, 4);
        parcel.writeInt(this.f3681b ? 1 : 0);
        o3.e.V(parcel, iT);
    }
}
