package com.google.android.gms.common.moduleinstall;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o3.e;
import v3.a;

/* JADX INFO: loaded from: classes.dex */
public class ModuleInstallIntentResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ModuleInstallIntentResponse> CREATOR = new a(21);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PendingIntent f3488a;

    public ModuleInstallIntentResponse(PendingIntent pendingIntent) {
        this.f3488a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.O(parcel, 1, this.f3488a, i3);
        e.V(parcel, iT);
    }
}
