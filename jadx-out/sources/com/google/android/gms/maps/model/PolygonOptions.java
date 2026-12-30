package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public final class PolygonOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PolygonOptions> CREATOR = new v3.a(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f3851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f3852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f3853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3855e;
    public final float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f3856g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3857h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3858i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3859j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f3860k;

    public PolygonOptions(ArrayList arrayList, ArrayList arrayList2, float f, int i3, int i6, float f3, boolean z4, boolean z6, boolean z7, int i7, ArrayList arrayList3) {
        this.f3851a = arrayList;
        this.f3852b = arrayList2;
        this.f3853c = f;
        this.f3854d = i3;
        this.f3855e = i6;
        this.f = f3;
        this.f3856g = z4;
        this.f3857h = z6;
        this.f3858i = z7;
        this.f3859j = i7;
        this.f3860k = arrayList3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.S(parcel, 2, this.f3851a);
        int iT2 = e.T(parcel, 3);
        parcel.writeList(this.f3852b);
        e.V(parcel, iT2);
        e.X(parcel, 4, 4);
        parcel.writeFloat(this.f3853c);
        e.X(parcel, 5, 4);
        parcel.writeInt(this.f3854d);
        e.X(parcel, 6, 4);
        parcel.writeInt(this.f3855e);
        e.X(parcel, 7, 4);
        parcel.writeFloat(this.f);
        e.X(parcel, 8, 4);
        parcel.writeInt(this.f3856g ? 1 : 0);
        e.X(parcel, 9, 4);
        parcel.writeInt(this.f3857h ? 1 : 0);
        e.X(parcel, 10, 4);
        parcel.writeInt(this.f3858i ? 1 : 0);
        e.X(parcel, 11, 4);
        parcel.writeInt(this.f3859j);
        e.S(parcel, 12, this.f3860k);
        e.V(parcel, iT);
    }
}
