package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.n;
import c3.m;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public class ApiFeatureRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ApiFeatureRequest> CREATOR = new n(23);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f3496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3499d;

    public ApiFeatureRequest(ArrayList arrayList, boolean z4, String str, String str2) {
        m.d(arrayList);
        this.f3496a = arrayList;
        this.f3497b = z4;
        this.f3498c = str;
        this.f3499d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ApiFeatureRequest)) {
            return false;
        }
        ApiFeatureRequest apiFeatureRequest = (ApiFeatureRequest) obj;
        return this.f3497b == apiFeatureRequest.f3497b && m.g(this.f3496a, apiFeatureRequest.f3496a) && m.g(this.f3498c, apiFeatureRequest.f3498c) && m.g(this.f3499d, apiFeatureRequest.f3499d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f3497b), this.f3496a, this.f3498c, this.f3499d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.S(parcel, 1, this.f3496a);
        e.X(parcel, 2, 4);
        parcel.writeInt(this.f3497b ? 1 : 0);
        e.P(parcel, 3, this.f3498c);
        e.P(parcel, 4, this.f3499d);
        e.V(parcel, iT);
    }
}
