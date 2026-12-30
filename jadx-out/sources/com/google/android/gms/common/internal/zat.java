package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.n;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public final class zat extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zat> CREATOR = new n(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Account f3469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final GoogleSignInAccount f3471d;

    public zat(int i3, Account account, int i6, GoogleSignInAccount googleSignInAccount) {
        this.f3468a = i3;
        this.f3469b = account;
        this.f3470c = i6;
        this.f3471d = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3468a);
        e.O(parcel, 2, this.f3469b, i3);
        e.X(parcel, 3, 4);
        parcel.writeInt(this.f3470c);
        e.O(parcel, 4, this.f3471d, i3);
        e.V(parcel, iT);
    }
}
