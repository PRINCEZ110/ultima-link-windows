package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import c3.m;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public class PatternItem extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PatternItem> CREATOR = new d(21);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Float f3840b;

    public PatternItem(int i3, Float f) {
        boolean z4 = true;
        if (i3 != 1 && (f == null || f.floatValue() < 0.0f)) {
            z4 = false;
        }
        m.a("Invalid PatternItem: type=" + i3 + " length=" + f, z4);
        this.f3839a = i3;
        this.f3840b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PatternItem)) {
            return false;
        }
        PatternItem patternItem = (PatternItem) obj;
        return this.f3839a == patternItem.f3839a && m.g(this.f3840b, patternItem.f3840b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3839a), this.f3840b});
    }

    public String toString() {
        return "[PatternItem: type=" + this.f3839a + " length=" + this.f3840b + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 2, 4);
        parcel.writeInt(this.f3839a);
        e.K(parcel, 3, this.f3840b);
        e.V(parcel, iT);
    }
}
