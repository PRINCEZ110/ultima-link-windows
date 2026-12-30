package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class zzem extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzem> CREATOR = new v3.a(17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzex f3603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PendingIntent f3604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3605c;

    public zzem(ArrayList arrayList, PendingIntent pendingIntent, String str) {
        zzex zzexVarG;
        if (arrayList == null) {
            i iVar = zzex.f3609b;
            zzexVarG = zzey.f3610e;
        } else {
            zzexVarG = zzex.g(arrayList);
        }
        this.f3603a = zzexVarG;
        this.f3604b = pendingIntent;
        this.f3605c = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.Q(parcel, 1, this.f3603a);
        o3.e.O(parcel, 2, this.f3604b, i3);
        o3.e.P(parcel, 3, this.f3605c);
        o3.e.V(parcel, iT);
    }
}
