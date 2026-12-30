package g5;

import android.app.Activity;
import android.content.Context;
import android.os.Environment;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public class n extends m {
    @Override // g5.m, g5.l, g5.k, g5.j, g5.h
    public boolean k(Context context, String str) {
        if (u.f(str, "android.permission.ACCESS_MEDIA_LOCATION")) {
            return s(context) && context.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }
        if (u.f(str, "android.permission.ACCESS_BACKGROUND_LOCATION") || u.f(str, "android.permission.ACTIVITY_RECOGNITION")) {
            return u.d(context, str);
        }
        if (h.h() || !u.f(str, "android.permission.MANAGE_EXTERNAL_STORAGE") || Environment.isExternalStorageLegacy()) {
            return super.k(context, str);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0058 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x006d A[RETURN] */
    @Override // g5.m, g5.l, g5.k
    public boolean q(Activity activity, String str) {
        if (u.f(str, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
            if (activity.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0) {
                return !u.m(activity, "android.permission.ACCESS_FINE_LOCATION");
            }
            if (activity.checkSelfPermission(str) == 0 || u.m(activity, str)) {
                return false;
            }
            return true;
        }
        if (u.f(str, "android.permission.ACCESS_MEDIA_LOCATION")) {
            if (!s(activity) || activity.checkSelfPermission(str) == 0 || u.m(activity, str)) {
                return false;
            }
            return true;
        }
        if (u.f(str, "android.permission.ACTIVITY_RECOGNITION")) {
            if (activity.checkSelfPermission(str) == 0 || u.m(activity, str)) {
                return false;
            }
        } else if (h.h() || !u.f(str, "android.permission.MANAGE_EXTERNAL_STORAGE") || Environment.isExternalStorageLegacy()) {
            return super.q(activity, str);
        }
        return true;
    }

    public final boolean s(Context context) {
        if (h.i() && context.getApplicationInfo().targetSdkVersion >= 33) {
            Handler handler = u.f8531a;
            return context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || k(context, "android.permission.MANAGE_EXTERNAL_STORAGE");
        }
        if (!h.h() || context.getApplicationInfo().targetSdkVersion < 30) {
            return u.d(context, "android.permission.READ_EXTERNAL_STORAGE");
        }
        Handler handler2 = u.f8531a;
        return context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0 || k(context, "android.permission.MANAGE_EXTERNAL_STORAGE");
    }
}
