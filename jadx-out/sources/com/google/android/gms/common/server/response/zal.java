package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Map;
import o3.e;
import v3.a;

/* JADX INFO: loaded from: classes.dex */
public final class zal extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zal> CREATOR = new a(26);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f3529c;

    public zal(int i3, String str, ArrayList arrayList) {
        this.f3527a = i3;
        this.f3528b = str;
        this.f3529c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3527a);
        e.P(parcel, 2, this.f3528b);
        e.S(parcel, 3, this.f3529c);
        e.V(parcel, iT);
    }

    public zal(Map map, String str) {
        ArrayList arrayList;
        this.f3527a = 1;
        this.f3528b = str;
        if (map == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (String str2 : map.keySet()) {
                arrayList2.add(new zam(str2, (FastJsonResponse$Field) map.get(str2)));
            }
            arrayList = arrayList2;
        }
        this.f3529c = arrayList;
    }
}
