package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class GoogleSignInOptions extends AbstractSafeParcelable implements b, ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f3373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Account f3374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3376e;
    public final boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3378h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f3379i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f3380j;

    static {
        Scope scope = new Scope(1, "profile");
        new Scope(1, "email");
        Scope scope2 = new Scope(1, "openid");
        Scope scope3 = new Scope(1, "https://www.googleapis.com/auth/games_lite");
        Scope scope4 = new Scope(1, "https://www.googleapis.com/auth/games");
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        hashSet.add(scope2);
        hashSet.add(scope);
        if (hashSet.contains(scope4) && hashSet.contains(scope3)) {
            hashSet.remove(scope3);
        }
        new GoogleSignInOptions(3, new ArrayList(hashSet), null, false, false, false, null, null, map, null);
        HashSet hashSet2 = new HashSet();
        HashMap map2 = new HashMap();
        hashSet2.add(scope3);
        hashSet2.addAll(Arrays.asList(new Scope[0]));
        if (hashSet2.contains(scope4) && hashSet2.contains(scope3)) {
            hashSet2.remove(scope3);
        }
        new GoogleSignInOptions(3, new ArrayList(hashSet2), null, false, false, false, null, null, map2, null);
        CREATOR = new d(25);
    }

    public GoogleSignInOptions(int i3, ArrayList arrayList, Account account, boolean z4, boolean z6, boolean z7, String str, String str2, HashMap map, String str3) {
        this.f3372a = i3;
        this.f3373b = arrayList;
        this.f3374c = account;
        this.f3375d = z4;
        this.f3376e = z6;
        this.f = z7;
        this.f3377g = str;
        this.f3378h = str2;
        this.f3379i = new ArrayList(map.values());
        this.f3380j = str3;
    }

    public final boolean equals(Object obj) {
        String str = this.f3377g;
        ArrayList arrayList = this.f3373b;
        if (obj == null) {
            return false;
        }
        try {
            GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
            ArrayList arrayList2 = googleSignInOptions.f3373b;
            String str2 = googleSignInOptions.f3377g;
            Account account = googleSignInOptions.f3374c;
            if (this.f3379i.isEmpty() && googleSignInOptions.f3379i.isEmpty() && arrayList.size() == new ArrayList(arrayList2).size() && arrayList.containsAll(new ArrayList(arrayList2))) {
                Account account2 = this.f3374c;
                if (account2 == null) {
                    if (account != null) {
                        return false;
                    }
                } else if (!account2.equals(account)) {
                    return false;
                }
                if (TextUtils.isEmpty(str)) {
                    if (!TextUtils.isEmpty(str2)) {
                        return false;
                    }
                } else if (!str.equals(str2)) {
                    return false;
                }
                return this.f == googleSignInOptions.f && this.f3375d == googleSignInOptions.f3375d && this.f3376e == googleSignInOptions.f3376e && TextUtils.equals(this.f3380j, googleSignInOptions.f3380j);
            }
            return false;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public final int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f3373b;
        int size = arrayList2.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(((Scope) arrayList2.get(i3)).f3399b);
        }
        Collections.sort(arrayList);
        int iHashCode = (arrayList.hashCode() + (1 * 31)) * 31;
        Account account = this.f3374c;
        int iHashCode2 = (iHashCode + (account == null ? 0 : account.hashCode())) * 31;
        String str = this.f3377g;
        int iHashCode3 = (((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + (this.f ? 1 : 0)) * 31) + (this.f3375d ? 1 : 0)) * 31) + (this.f3376e ? 1 : 0)) * 31;
        String str2 = this.f3380j;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3372a);
        e.S(parcel, 2, new ArrayList(this.f3373b));
        e.O(parcel, 3, this.f3374c, i3);
        e.X(parcel, 4, 4);
        parcel.writeInt(this.f3375d ? 1 : 0);
        e.X(parcel, 5, 4);
        parcel.writeInt(this.f3376e ? 1 : 0);
        e.X(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        e.P(parcel, 7, this.f3377g);
        e.P(parcel, 8, this.f3378h);
        e.S(parcel, 9, this.f3379i);
        e.P(parcel, 10, this.f3380j);
        e.V(parcel, iT);
    }
}
