package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o3.e;
import v3.a;

/* JADX INFO: loaded from: classes.dex */
public class ModuleInstallStatusUpdate extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ModuleInstallStatusUpdate> CREATOR = new a(22);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f3493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f3494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3495e;

    public ModuleInstallStatusUpdate(int i3, int i6, Long l6, Long l7, int i7) {
        this.f3491a = i3;
        this.f3492b = i6;
        this.f3493c = l6;
        this.f3494d = l7;
        this.f3495e = i7;
        if (l6 != null && l7 != null && l7.longValue() != 0 && l7.longValue() == 0) {
            throw new IllegalArgumentException("Given Long is zero");
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3491a);
        e.X(parcel, 2, 4);
        parcel.writeInt(this.f3492b);
        Long l6 = this.f3493c;
        if (l6 != null) {
            e.X(parcel, 3, 8);
            parcel.writeLong(l6.longValue());
        }
        Long l7 = this.f3494d;
        if (l7 != null) {
            e.X(parcel, 4, 8);
            parcel.writeLong(l7.longValue());
        }
        e.X(parcel, 5, 4);
        parcel.writeInt(this.f3495e);
        e.V(parcel, iT);
    }
}
