package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.n;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.yscoco.lib.util.LicenseUtil;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class zzek extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzek> CREATOR = new n(17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final short f3597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f3598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f3599e;
    public final float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3600g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3601h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3602i;

    public zzek(String str, int i3, short s4, double d3, double d7, float f, long j2, int i6, int i7) {
        if (str == null || str.length() > 100) {
            throw new IllegalArgumentException("requestId is null or too long: ".concat(String.valueOf(str)));
        }
        if (f <= 0.0f) {
            StringBuilder sb = new StringBuilder(String.valueOf(f).length() + 16);
            sb.append("invalid radius: ");
            sb.append(f);
            throw new IllegalArgumentException(sb.toString());
        }
        if (d3 > 90.0d || d3 < -90.0d) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(d3).length() + 18);
            sb2.append("invalid latitude: ");
            sb2.append(d3);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (d7 > 180.0d || d7 < -180.0d) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(d7).length() + 19);
            sb3.append("invalid longitude: ");
            sb3.append(d7);
            throw new IllegalArgumentException(sb3.toString());
        }
        int i8 = i3 & 7;
        if (i8 == 0) {
            StringBuilder sb4 = new StringBuilder(String.valueOf(i3).length() + 35);
            sb4.append("No supported transition specified: ");
            sb4.append(i3);
            throw new IllegalArgumentException(sb4.toString());
        }
        this.f3597c = s4;
        this.f3595a = str;
        this.f3598d = d3;
        this.f3599e = d7;
        this.f = f;
        this.f3596b = j2;
        this.f3600g = i8;
        this.f3601h = i6;
        this.f3602i = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzek) {
            zzek zzekVar = (zzek) obj;
            if (this.f == zzekVar.f && this.f3598d == zzekVar.f3598d && this.f3599e == zzekVar.f3599e && this.f3597c == zzekVar.f3597c && this.f3600g == zzekVar.f3600g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f3598d);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f3599e);
        return ((((Float.floatToIntBits(this.f) + ((((((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31)) * 31) + this.f3597c) * 31) + this.f3600g;
    }

    public final String toString() {
        String str;
        Locale locale = Locale.US;
        short s4 = this.f3597c;
        if (s4 != -1) {
            str = s4 != 1 ? "UNKNOWN" : "CIRCLE";
        } else {
            str = "INVALID";
        }
        return String.format(locale, "Geofence[%s id:%s transitions:%d %.6f, %.6f %.0fm, resp=%ds, dwell=%dms, @%d]", str, this.f3595a.replaceAll("\\p{C}", "?"), Integer.valueOf(this.f3600g), Double.valueOf(this.f3598d), Double.valueOf(this.f3599e), Float.valueOf(this.f), Integer.valueOf(this.f3601h / LicenseUtil.VALIDATE_LINE), Integer.valueOf(this.f3602i), Long.valueOf(this.f3596b));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.P(parcel, 1, this.f3595a);
        o3.e.X(parcel, 2, 8);
        parcel.writeLong(this.f3596b);
        o3.e.X(parcel, 3, 4);
        parcel.writeInt(this.f3597c);
        o3.e.X(parcel, 4, 8);
        parcel.writeDouble(this.f3598d);
        o3.e.X(parcel, 5, 8);
        parcel.writeDouble(this.f3599e);
        o3.e.X(parcel, 6, 4);
        parcel.writeFloat(this.f);
        o3.e.X(parcel, 7, 4);
        parcel.writeInt(this.f3600g);
        o3.e.X(parcel, 8, 4);
        parcel.writeInt(this.f3601h);
        o3.e.X(parcel, 9, 4);
        parcel.writeInt(this.f3602i);
        o3.e.V(parcel, iT);
    }
}
