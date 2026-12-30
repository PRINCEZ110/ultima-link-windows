package c3;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Uri f2860d = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2863c;

    public s(String str, boolean z4) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Given String is empty or null");
        }
        this.f2861a = str;
        if (TextUtils.isEmpty("com.google.android.gms")) {
            throw new IllegalArgumentException("Given String is empty or null");
        }
        this.f2862b = "com.google.android.gms";
        this.f2863c = z4;
    }

    public final Intent a(Context context) {
        Bundle bundleCall;
        Intent intent = null;
        String str = this.f2861a;
        if (str == null) {
            return new Intent().setComponent(null);
        }
        if (this.f2863c) {
            Bundle bundle = new Bundle();
            bundle.putString("serviceActionBundleKey", str);
            try {
                bundleCall = context.getContentResolver().call(f2860d, "serviceIntentCall", (String) null, bundle);
            } catch (IllegalArgumentException e7) {
                Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e7.toString()));
                bundleCall = null;
            }
            intent = bundleCall != null ? (Intent) bundleCall.getParcelable("serviceResponseIntentKey") : null;
            if (intent == null) {
                Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(str)));
            }
        }
        return intent == null ? new Intent(str).setPackage(this.f2862b) : intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return m.g(this.f2861a, sVar.f2861a) && m.g(this.f2862b, sVar.f2862b) && m.g(null, null) && this.f2863c == sVar.f2863c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2861a, this.f2862b, null, 4225, Boolean.valueOf(this.f2863c)});
    }

    public final String toString() {
        String str = this.f2861a;
        if (str != null) {
            return str;
        }
        m.d(null);
        throw null;
    }
}
