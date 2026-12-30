package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new e(29);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3557d;

    public zzq(int i3, int i6, String str, boolean z4) {
        int i7;
        int i8;
        this.f3554a = z4;
        this.f3555b = str;
        int[] iArr = {1, 2, 3, 4, 5, 6};
        int i9 = 0;
        while (true) {
            i7 = 1;
            if (i9 >= 6) {
                i8 = 1;
                break;
            }
            i8 = iArr[i9];
            int i10 = i8 - 1;
            if (i8 == 0) {
                throw null;
            }
            if (i10 == i3) {
                break;
            } else {
                i9++;
            }
        }
        this.f3556c = i8 - 1;
        int[] iArr2 = {1, 2, 3};
        for (int i11 = 0; i11 < 3; i11++) {
            int i12 = iArr2[i11];
            int i13 = i12 - 1;
            if (i12 == 0) {
                throw null;
            }
            if (i13 == i6) {
                i7 = i12;
                break;
            }
        }
        this.f3557d = i7 - 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.X(parcel, 1, 4);
        parcel.writeInt(this.f3554a ? 1 : 0);
        o3.e.P(parcel, 2, this.f3555b);
        o3.e.X(parcel, 3, 4);
        parcel.writeInt(this.f3556c);
        o3.e.X(parcel, 4, 4);
        parcel.writeInt(this.f3557d);
        o3.e.V(parcel, iT);
    }
}
