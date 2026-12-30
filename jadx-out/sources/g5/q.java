package g5;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public final class q extends p {
    @Override // g5.p, g5.o, g5.l, g5.k, g5.j, g5.h
    public final Intent e(Context context, String str) {
        return u.f(str, "android.permission.POST_NOTIFICATIONS") ? h.d(context) : super.e(context, str);
    }

    @Override // g5.p, g5.o, g5.n, g5.m, g5.l, g5.k, g5.j, g5.h
    public final boolean k(Context context, String str) {
        if (u.f(str, "android.permission.BODY_SENSORS_BACKGROUND")) {
            return u.d(context, "android.permission.BODY_SENSORS") && context.checkSelfPermission("android.permission.BODY_SENSORS_BACKGROUND") == 0;
        }
        if (u.f(str, "android.permission.POST_NOTIFICATIONS") || u.f(str, "android.permission.NEARBY_WIFI_DEVICES") || u.f(str, "android.permission.READ_MEDIA_IMAGES") || u.f(str, "android.permission.READ_MEDIA_VIDEO") || u.f(str, "android.permission.READ_MEDIA_AUDIO")) {
            return u.d(context, str);
        }
        if (context.getApplicationInfo().targetSdkVersion >= 33) {
            if (u.f(str, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                return true;
            }
            if (u.f(str, "android.permission.READ_EXTERNAL_STORAGE")) {
                return context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 && context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0;
            }
        }
        return super.k(context, str);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a7 A[RETURN] */
    @Override // g5.p, g5.o, g5.n, g5.m, g5.l, g5.k
    public final boolean q(Activity activity, String str) {
        if (u.f(str, "android.permission.BODY_SENSORS_BACKGROUND")) {
            if (activity.checkSelfPermission("android.permission.BODY_SENSORS") != 0) {
                return !u.m(activity, "android.permission.BODY_SENSORS");
            }
            if (activity.checkSelfPermission(str) == 0 || u.m(activity, str)) {
                return false;
            }
            return true;
        }
        if (u.f(str, "android.permission.POST_NOTIFICATIONS") || u.f(str, "android.permission.NEARBY_WIFI_DEVICES") || u.f(str, "android.permission.READ_MEDIA_IMAGES") || u.f(str, "android.permission.READ_MEDIA_VIDEO") || u.f(str, "android.permission.READ_MEDIA_AUDIO")) {
            if (activity.checkSelfPermission(str) == 0 || u.m(activity, str)) {
                return false;
            }
            return true;
        }
        if (activity.getApplicationInfo().targetSdkVersion >= 33) {
            if (!u.f(str, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                if (u.f(str, "android.permission.READ_EXTERNAL_STORAGE")) {
                    if (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 && !u.m(activity, "android.permission.READ_MEDIA_IMAGES") && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0 && !u.m(activity, "android.permission.READ_MEDIA_VIDEO") && activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0 && !u.m(activity, "android.permission.READ_MEDIA_AUDIO")) {
                        return true;
                    }
                }
            }
            return false;
        }
        return super.q(activity, str);
    }
}
