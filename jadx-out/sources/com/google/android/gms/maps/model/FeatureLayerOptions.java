package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.maps.zzbm;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
public final class FeatureLayerOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<FeatureLayerOptions> CREATOR = new e(17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3801b;

    static {
        int i3 = zzbm.f3636c;
        Object[] objArr = new Object[7];
        objArr[0] = "ADMINISTRATIVE_AREA_LEVEL_1";
        objArr[1] = "ADMINISTRATIVE_AREA_LEVEL_2";
        objArr[2] = "COUNTRY";
        objArr[3] = "LOCALITY";
        objArr[4] = "POSTAL_CODE";
        objArr[5] = "SCHOOL_DISTRICT";
        System.arraycopy(new String[]{"DATASET"}, 0, objArr, 6, 1);
        zzbm.f(7, objArr);
    }

    public FeatureLayerOptions(String str, String str2) {
        this.f3800a = str;
        this.f3801b = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.P(parcel, 1, this.f3800a);
        o3.e.P(parcel, 2, this.f3801b);
        o3.e.V(parcel, iT);
    }
}
