package com.google.android.gms.common;

import a0.u;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public class Feature extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Feature> CREATOR = new e(28);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3391c;

    public Feature(int i3, String str, long j2) {
        this.f3389a = str;
        this.f3390b = i3;
        this.f3391c = j2;
    }

    public final long R() {
        long j2 = this.f3391c;
        return j2 == -1 ? this.f3390b : j2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            String str = feature.f3389a;
            String str2 = this.f3389a;
            if (((str2 != null && str2.equals(str)) || (str2 == null && str == null)) && R() == feature.R()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3389a, Long.valueOf(R())});
    }

    public final String toString() {
        u uVar = new u(this);
        uVar.l(this.f3389a, "name");
        uVar.l(Long.valueOf(R()), "version");
        return uVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.P(parcel, 1, this.f3389a);
        o3.e.X(parcel, 2, 4);
        parcel.writeInt(this.f3390b);
        long jR = R();
        o3.e.X(parcel, 3, 8);
        parcel.writeLong(jR);
        o3.e.V(parcel, iT);
    }

    public Feature(String str, long j2) {
        this.f3389a = str;
        this.f3391c = j2;
        this.f3390b = -1;
    }
}
