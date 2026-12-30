package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.HashMap;
import o3.e;
import v3.a;

/* JADX INFO: loaded from: classes.dex */
public final class StringToIntConverter extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StringToIntConverter> CREATOR = new a(24);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f3504b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseArray f3505c = new SparseArray();

    public StringToIntConverter(int i3, ArrayList arrayList) {
        this.f3503a = i3;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            zac zacVar = (zac) arrayList.get(i6);
            String str = zacVar.f3509b;
            int i7 = zacVar.f3510c;
            this.f3504b.put(str, Integer.valueOf(i7));
            this.f3505c.put(i7, str);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3503a);
        ArrayList arrayList = new ArrayList();
        HashMap map = this.f3504b;
        for (String str : map.keySet()) {
            arrayList.add(new zac(str, ((Integer) map.get(str)).intValue()));
        }
        e.S(parcel, 2, arrayList);
        e.V(parcel, iT);
    }
}
