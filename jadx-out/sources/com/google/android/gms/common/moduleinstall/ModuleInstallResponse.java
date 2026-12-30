package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.n;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public class ModuleInstallResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ModuleInstallResponse> CREATOR = new n(22);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3490b;

    public ModuleInstallResponse(int i3, boolean z4) {
        this.f3489a = i3;
        this.f3490b = z4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3489a);
        e.X(parcel, 2, 4);
        parcel.writeInt(this.f3490b ? 1 : 0);
        e.V(parcel, iT);
    }
}
