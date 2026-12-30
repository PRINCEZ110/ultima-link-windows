package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s3.e;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class GoogleSignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new e(24);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3365e;
    public final Uri f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f3366g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f3367h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3368i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f3369j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f3370k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f3371l;
    public final HashSet m = new HashSet();

    public GoogleSignInAccount(int i3, String str, String str2, String str3, String str4, Uri uri, String str5, long j2, String str6, ArrayList arrayList, String str7, String str8) {
        this.f3361a = i3;
        this.f3362b = str;
        this.f3363c = str2;
        this.f3364d = str3;
        this.f3365e = str4;
        this.f = uri;
        this.f3366g = str5;
        this.f3367h = j2;
        this.f3368i = str6;
        this.f3369j = arrayList;
        this.f3370k = str7;
        this.f3371l = str8;
    }

    public static GoogleSignInAccount R(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j2 = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i3 = 0; i3 < length; i3++) {
            hashSet.add(new Scope(1, jSONArray.getString(i3)));
        }
        String strOptString2 = jSONObject.optString("id");
        String strOptString3 = jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null;
        String strOptString4 = jSONObject.has("email") ? jSONObject.optString("email") : null;
        String strOptString5 = jSONObject.has("displayName") ? jSONObject.optString("displayName") : null;
        String strOptString6 = jSONObject.has("givenName") ? jSONObject.optString("givenName") : null;
        String strOptString7 = jSONObject.has("familyName") ? jSONObject.optString("familyName") : null;
        String string = jSONObject.getString("obfuscatedIdentifier");
        if (TextUtils.isEmpty(string)) {
            throw new IllegalArgumentException("Given String is empty or null");
        }
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(3, strOptString2, strOptString3, strOptString4, strOptString5, uri, null, j2, string, new ArrayList(hashSet), strOptString6, strOptString7);
        googleSignInAccount.f3366g = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        if (!googleSignInAccount.f3368i.equals(this.f3368i)) {
            return false;
        }
        HashSet hashSet = new HashSet(googleSignInAccount.f3369j);
        hashSet.addAll(googleSignInAccount.m);
        HashSet hashSet2 = new HashSet(this.f3369j);
        hashSet2.addAll(this.m);
        return hashSet.equals(hashSet2);
    }

    public final int hashCode() {
        int iHashCode = this.f3368i.hashCode() + 527;
        HashSet hashSet = new HashSet(this.f3369j);
        hashSet.addAll(this.m);
        return (iHashCode * 31) + hashSet.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.X(parcel, 1, 4);
        parcel.writeInt(this.f3361a);
        o3.e.P(parcel, 2, this.f3362b);
        o3.e.P(parcel, 3, this.f3363c);
        o3.e.P(parcel, 4, this.f3364d);
        o3.e.P(parcel, 5, this.f3365e);
        o3.e.O(parcel, 6, this.f, i3);
        o3.e.P(parcel, 7, this.f3366g);
        o3.e.X(parcel, 8, 8);
        parcel.writeLong(this.f3367h);
        o3.e.P(parcel, 9, this.f3368i);
        o3.e.S(parcel, 10, this.f3369j);
        o3.e.P(parcel, 11, this.f3370k);
        o3.e.P(parcel, 12, this.f3371l);
        o3.e.V(parcel, iT);
    }
}
