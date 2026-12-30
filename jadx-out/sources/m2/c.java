package m2;

import android.content.Intent;
import com.google.gson.Gson;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f9049a;

    public c(Intent intent) {
        byte[] bArrX;
        String stringExtra = intent.getStringExtra("codeLocator_shell_args");
        if (stringExtra == null) {
            return;
        }
        try {
            Gson gson = o2.c.f9395a;
            String str = null;
            try {
                try {
                    bArrX = no.nordicsemi.android.support.v18.scanner.b.x(stringExtra.getBytes("US-ASCII"));
                } catch (Throwable unused) {
                    bArrX = null;
                }
                str = new String(bArrX, "UTF-8");
            } catch (Throwable unused2) {
            }
            this.f9049a = (HashMap) gson.fromJson(str, new b().getType());
        } catch (Throwable unused3) {
        }
    }

    public final boolean a(String str) {
        HashMap map = this.f9049a;
        if (map == null || !map.containsKey(str)) {
            return false;
        }
        try {
            return Boolean.valueOf((String) map.get(str)).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public final String b(String str) {
        HashMap map = this.f9049a;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return (String) map.get(str);
    }

    public final String toString() {
        return "SmartArgs{args=" + this.f9049a + '}';
    }
}
