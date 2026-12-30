package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.n;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public class TelemetryData extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TelemetryData> CREATOR = new n(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f3467b;

    public TelemetryData(int i3, List list) {
        this.f3466a = i3;
        this.f3467b = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3466a);
        e.S(parcel, 2, this.f3467b);
        e.V(parcel, iT);
    }
}
