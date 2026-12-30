package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import androidx.databinding.n;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zze extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zze> CREATOR = new n(18);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final zzex f3582e;
    public final zze f;

    static {
        Process.myUid();
        Process.myPid();
    }

    public zze(int i3, String str, String str2, String str3, ArrayList arrayList, zze zzeVar) {
        s5.d.e(str, "packageName");
        if (zzeVar != null && zzeVar.f != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f3578a = i3;
        this.f3579b = str;
        this.f3580c = str2;
        if (str3 == null) {
            str3 = zzeVar != null ? zzeVar.f3581d : null;
        }
        this.f3581d = str3;
        List list = arrayList;
        if (arrayList == null) {
            zzex zzexVar = zzeVar != null ? zzeVar.f3582e : null;
            list = zzexVar;
            if (zzexVar == null) {
                i iVar = zzex.f3609b;
                zzex zzexVar2 = zzey.f3610e;
                s5.d.d(zzexVar2, "of(...)");
                list = zzexVar2;
            }
        }
        zzex zzexVarG = zzex.g(list);
        s5.d.d(zzexVarG, "copyOf(...)");
        this.f3582e = zzexVarG;
        this.f = zzeVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zze)) {
            return false;
        }
        zze zzeVar = (zze) obj;
        return this.f3578a == zzeVar.f3578a && s5.d.a(this.f3579b, zzeVar.f3579b) && s5.d.a(this.f3580c, zzeVar.f3580c) && s5.d.a(this.f3581d, zzeVar.f3581d) && s5.d.a(this.f, zzeVar.f) && s5.d.a(this.f3582e, zzeVar.f3582e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3578a), this.f3579b, this.f3580c, this.f3581d, this.f});
    }

    public final String toString() {
        String str = this.f3579b;
        int length = str.length() + 18;
        String str2 = this.f3580c;
        StringBuilder sb = new StringBuilder(length + (str2 != null ? str2.length() : 0));
        sb.append(this.f3578a);
        sb.append("/");
        sb.append(str);
        if (str2 != null) {
            sb.append("[");
            if (v5.g.y0(str2, str)) {
                sb.append((CharSequence) str2, str.length(), str2.length());
            } else {
                sb.append(str2);
            }
            sb.append("]");
        }
        String str3 = this.f3581d;
        if (str3 != null) {
            sb.append("/");
            sb.append(Integer.toHexString(str3.hashCode()));
        }
        String string = sb.toString();
        s5.d.d(string, "toString(...)");
        return string;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        s5.d.e(parcel, "dest");
        int iT = o3.e.T(parcel, 20293);
        o3.e.X(parcel, 1, 4);
        parcel.writeInt(this.f3578a);
        o3.e.P(parcel, 3, this.f3579b);
        o3.e.P(parcel, 4, this.f3580c);
        o3.e.P(parcel, 6, this.f3581d);
        o3.e.O(parcel, 7, this.f, i3);
        o3.e.S(parcel, 8, this.f3582e);
        o3.e.V(parcel, iT);
    }
}
