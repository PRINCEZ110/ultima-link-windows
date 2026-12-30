package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class zzal extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzal> CREATOR = new e(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3738d;

    public zzal(int i3, int i6, long j2, long j5) {
        this.f3735a = i3;
        this.f3736b = i6;
        this.f3737c = j2;
        this.f3738d = j5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzal) {
            zzal zzalVar = (zzal) obj;
            if (this.f3735a == zzalVar.f3735a && this.f3736b == zzalVar.f3736b && this.f3737c == zzalVar.f3737c && this.f3738d == zzalVar.f3738d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3736b), Integer.valueOf(this.f3735a), Long.valueOf(this.f3738d), Long.valueOf(this.f3737c)});
    }

    public final String toString() {
        int i3 = this.f3735a;
        int length = String.valueOf(i3).length();
        int i6 = this.f3736b;
        int length2 = String.valueOf(i6).length();
        long j2 = this.f3738d;
        int length3 = String.valueOf(j2).length();
        long j5 = this.f3737c;
        StringBuilder sb = new StringBuilder(length + 50 + length2 + 18 + length3 + 17 + String.valueOf(j5).length());
        sb.append("NetworkLocationStatus: Wifi status: ");
        sb.append(i3);
        sb.append(" Cell status: ");
        sb.append(i6);
        sb.append(" elapsed time NS: ");
        sb.append(j2);
        sb.append(" system time ms: ");
        sb.append(j5);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.X(parcel, 1, 4);
        parcel.writeInt(this.f3735a);
        o3.e.X(parcel, 2, 4);
        parcel.writeInt(this.f3736b);
        o3.e.X(parcel, 3, 8);
        parcel.writeLong(this.f3737c);
        o3.e.X(parcel, 4, 8);
        parcel.writeLong(this.f3738d);
        o3.e.V(parcel, iT);
    }
}
