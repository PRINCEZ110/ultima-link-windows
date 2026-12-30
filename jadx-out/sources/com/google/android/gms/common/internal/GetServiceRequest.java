package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import androidx.databinding.n;
import c3.a;
import c3.d;
import c3.w;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class GetServiceRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GetServiceRequest> CREATOR = new n(13);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Scope[] f3439o = new Scope[0];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Feature[] f3440p = new Feature[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f3444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IBinder f3445e;
    public Scope[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bundle f3446g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Account f3447h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Feature[] f3448i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Feature[] f3449j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f3450k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3451l;
    public boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f3452n;

    public GetServiceRequest(int i3, int i6, int i7, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, Feature[] featureArr, Feature[] featureArr2, boolean z4, int i8, boolean z6, String str2) {
        Scope[] scopeArr2 = scopeArr == null ? f3439o : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        Feature[] featureArr3 = f3440p;
        Feature[] featureArr4 = featureArr == null ? featureArr3 : featureArr;
        featureArr3 = featureArr2 != null ? featureArr2 : featureArr3;
        this.f3441a = i3;
        this.f3442b = i6;
        this.f3443c = i7;
        if ("com.google.android.gms".equals(str)) {
            this.f3444d = "com.google.android.gms";
        } else {
            this.f3444d = str;
        }
        if (i3 < 2) {
            Account account2 = null;
            if (iBinder != null) {
                int i9 = a.f2810b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                IInterface wVar = iInterfaceQueryLocalInterface instanceof d ? (d) iInterfaceQueryLocalInterface : new w(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 3);
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    try {
                        w wVar2 = (w) wVar;
                        Parcel parcelA = wVar2.a(wVar2.f(), 2);
                        Account account3 = (Account) q3.a.a(parcelA, Account.CREATOR);
                        parcelA.recycle();
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        account2 = account3;
                    } catch (RemoteException unused) {
                        Log.w("AccountAccessor", "Remote account accessor probably died");
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    }
                } catch (Throwable th) {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    throw th;
                }
            }
            this.f3447h = account2;
        } else {
            this.f3445e = iBinder;
            this.f3447h = account;
        }
        this.f = scopeArr2;
        this.f3446g = bundle2;
        this.f3448i = featureArr4;
        this.f3449j = featureArr3;
        this.f3450k = z4;
        this.f3451l = i8;
        this.m = z6;
        this.f3452n = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        n.a(this, parcel, i3);
    }
}
