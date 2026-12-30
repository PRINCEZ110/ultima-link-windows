package g5;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public class l extends k {
    @Override // g5.k, g5.j, g5.h
    public Intent e(Context context, String str) {
        if (u.f(str, "android.permission.REQUEST_INSTALL_PACKAGES")) {
            Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
            intent.setData(u.i(context));
            return !u.a(context, intent) ? h.b(context) : intent;
        }
        if (!u.f(str, "android.permission.PICTURE_IN_PICTURE")) {
            return super.e(context, str);
        }
        Intent intent2 = new Intent("android.settings.PICTURE_IN_PICTURE_SETTINGS");
        intent2.setData(u.i(context));
        return !u.a(context, intent2) ? h.b(context) : intent2;
    }

    @Override // g5.k, g5.j, g5.h
    public boolean k(Context context, String str) {
        if (u.f(str, "android.permission.REQUEST_INSTALL_PACKAGES")) {
            return context.getPackageManager().canRequestPackageInstalls();
        }
        if (u.f(str, "android.permission.PICTURE_IN_PICTURE")) {
            return u.c(context, "android:picture_in_picture");
        }
        return (u.f(str, "android.permission.READ_PHONE_NUMBERS") || u.f(str, "android.permission.ANSWER_PHONE_CALLS")) ? u.d(context, str) : super.k(context, str);
    }

    @Override // g5.k
    public boolean q(Activity activity, String str) {
        if (!u.f(str, "android.permission.REQUEST_INSTALL_PACKAGES") && !u.f(str, "android.permission.PICTURE_IN_PICTURE")) {
            if (!u.f(str, "android.permission.READ_PHONE_NUMBERS") && !u.f(str, "android.permission.ANSWER_PHONE_CALLS")) {
                return super.q(activity, str);
            }
            if (activity.checkSelfPermission(str) != 0 && !u.m(activity, str)) {
                return true;
            }
        }
        return false;
    }
}
