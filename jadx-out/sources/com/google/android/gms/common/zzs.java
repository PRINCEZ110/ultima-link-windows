package com.google.android.gms.common;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import c3.k;
import c3.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import n3.b;
import n3.d;
import o3.e;
import z2.i;
import z2.j;
import z2.m;

/* JADX INFO: loaded from: classes.dex */
public final class zzs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzs> CREATOR = new m(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f3559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3561d;

    public zzs(String str, IBinder iBinder, boolean z4, boolean z6) {
        this.f3558a = str;
        j jVar = null;
        if (iBinder != null) {
            try {
                int i3 = i.f11152c;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
                b bVarE = (iInterfaceQueryLocalInterface instanceof k ? (k) iInterfaceQueryLocalInterface : new x(iBinder, "com.google.android.gms.common.internal.ICertData", 3)).e();
                byte[] bArr = bVarE == null ? null : (byte[]) d.h(bVarE);
                if (bArr != null) {
                    jVar = new j(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e7) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e7);
            }
        }
        this.f3559b = jVar;
        this.f3560c = z4;
        this.f3561d = z6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.P(parcel, 1, this.f3558a);
        j jVar = this.f3559b;
        if (jVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            jVar = null;
        }
        e.L(parcel, 2, jVar);
        e.X(parcel, 3, 4);
        parcel.writeInt(this.f3560c ? 1 : 0);
        e.X(parcel, 4, 4);
        parcel.writeInt(this.f3561d ? 1 : 0);
        e.V(parcel, iT);
    }
}
