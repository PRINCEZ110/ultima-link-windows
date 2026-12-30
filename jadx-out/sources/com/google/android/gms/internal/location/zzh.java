package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import c3.m;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.jieli.bluetooth.impl.rcsp.translation.TranslationImpl;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzh> CREATOR;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List f3613d = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final DeviceOrientationRequest f3614e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DeviceOrientationRequest f3615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f3616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3617c;

    static {
        new StringBuilder(String.valueOf(TranslationImpl.f5667k).length() + com.umeng.ccg.c.f7652c).append("Invalid interval: 20000 should be greater than or equal to 0. Note: Long.MAX_VALUE is not a valid interval.");
        f3614e = new DeviceOrientationRequest(TranslationImpl.f5667k, false);
        CREATOR = new v3.a(18);
    }

    public zzh(DeviceOrientationRequest deviceOrientationRequest, List list, String str) {
        this.f3615a = deviceOrientationRequest;
        this.f3616b = list;
        this.f3617c = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzh)) {
            return false;
        }
        zzh zzhVar = (zzh) obj;
        return m.g(this.f3615a, zzhVar.f3615a) && m.g(this.f3616b, zzhVar.f3616b) && m.g(this.f3617c, zzhVar.f3617c);
    }

    public final int hashCode() {
        return this.f3615a.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f3615a);
        String strValueOf2 = String.valueOf(this.f3616b);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        String str = this.f3617c;
        StringBuilder sb = new StringBuilder(length + 68 + length2 + 7 + String.valueOf(str).length() + 2);
        sb.append("DeviceOrientationRequestInternal[deviceOrientationRequest=");
        sb.append(strValueOf);
        sb.append(", clients=");
        sb.append(strValueOf2);
        sb.append(", tag='");
        sb.append(str);
        sb.append("']");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.O(parcel, 1, this.f3615a, i3);
        o3.e.S(parcel, 2, this.f3616b);
        o3.e.P(parcel, 3, this.f3617c);
        o3.e.V(parcel, iT);
    }
}
