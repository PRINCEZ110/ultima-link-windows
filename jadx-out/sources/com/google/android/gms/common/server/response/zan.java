package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.n;
import c3.m;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public final class zan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zan> CREATOR = new n(26);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f3534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3535c;

    public zan(int i3, String str, ArrayList arrayList) {
        this.f3533a = i3;
        HashMap map = new HashMap();
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            zal zalVar = (zal) arrayList.get(i6);
            String str2 = zalVar.f3528b;
            ArrayList arrayList2 = zalVar.f3529c;
            HashMap map2 = new HashMap();
            m.d(arrayList2);
            int size2 = arrayList2.size();
            for (int i7 = 0; i7 < size2; i7++) {
                zam zamVar = (zam) arrayList2.get(i7);
                map2.put(zamVar.f3531b, zamVar.f3532c);
            }
            map.put(str2, map2);
        }
        this.f3534b = map;
        m.d(str);
        this.f3535c = str;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            Map map3 = (Map) map.get((String) it.next());
            Iterator it2 = map3.keySet().iterator();
            while (it2.hasNext()) {
                ((FastJsonResponse$Field) map3.get((String) it2.next())).f3519j = this;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        HashMap map = this.f3534b;
        for (String str : map.keySet()) {
            sb.append(str);
            sb.append(":\n");
            Map map2 = (Map) map.get(str);
            for (String str2 : map2.keySet()) {
                sb.append("  ");
                sb.append(str2);
                sb.append(": ");
                sb.append(map2.get(str2));
            }
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3533a);
        ArrayList arrayList = new ArrayList();
        HashMap map = this.f3534b;
        for (String str : map.keySet()) {
            arrayList.add(new zal((Map) map.get(str), str));
        }
        e.S(parcel, 2, arrayList);
        e.P(parcel, 3, this.f3535c);
        e.V(parcel, iT);
    }
}
