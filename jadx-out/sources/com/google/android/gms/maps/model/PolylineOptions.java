package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public final class PolylineOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PolylineOptions> CREATOR = new d(22);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f3861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f3864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3865e;
    public final boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f3866g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Cap f3867h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Cap f3868i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3869j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f3870k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List f3871l;

    public PolylineOptions(ArrayList arrayList, float f, int i3, float f3, boolean z4, boolean z6, boolean z7, Cap cap, Cap cap2, int i6, ArrayList arrayList2, ArrayList arrayList3) {
        this.f3862b = 10.0f;
        this.f3863c = -16777216;
        this.f3864d = 0.0f;
        this.f3865e = true;
        this.f = false;
        this.f3866g = false;
        this.f3867h = new ButtCap();
        this.f3868i = new ButtCap();
        this.f3869j = 0;
        this.f3870k = null;
        this.f3871l = new ArrayList();
        this.f3861a = arrayList;
        this.f3862b = f;
        this.f3863c = i3;
        this.f3864d = f3;
        this.f3865e = z4;
        this.f = z6;
        this.f3866g = z7;
        if (cap != null) {
            this.f3867h = cap;
        }
        if (cap2 != null) {
            this.f3868i = cap2;
        }
        this.f3869j = i6;
        this.f3870k = arrayList2;
        if (arrayList3 != null) {
            this.f3871l = arrayList3;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.S(parcel, 2, this.f3861a);
        e.X(parcel, 3, 4);
        parcel.writeFloat(this.f3862b);
        e.X(parcel, 4, 4);
        parcel.writeInt(this.f3863c);
        e.X(parcel, 5, 4);
        parcel.writeFloat(this.f3864d);
        e.X(parcel, 6, 4);
        parcel.writeInt(this.f3865e ? 1 : 0);
        e.X(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        e.X(parcel, 8, 4);
        parcel.writeInt(this.f3866g ? 1 : 0);
        e.O(parcel, 9, this.f3867h.R(), i3);
        e.O(parcel, 10, this.f3868i.R(), i3);
        e.X(parcel, 11, 4);
        parcel.writeInt(this.f3869j);
        e.S(parcel, 12, this.f3870k);
        List<StyleSpan> list = this.f3871l;
        ArrayList arrayList = new ArrayList(list.size());
        for (StyleSpan styleSpan : list) {
            StrokeStyle strokeStyle = styleSpan.f3890a;
            float f = strokeStyle.f3885a;
            Pair pair = new Pair(Integer.valueOf(strokeStyle.f3886b), Integer.valueOf(strokeStyle.f3887c));
            arrayList.add(new StyleSpan(new StrokeStyle(this.f3862b, ((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), this.f3865e, strokeStyle.f3889e), styleSpan.f3891b));
        }
        e.S(parcel, 13, arrayList);
        e.V(parcel, iT);
    }
}
