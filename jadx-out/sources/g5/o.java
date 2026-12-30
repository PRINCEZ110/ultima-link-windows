package g5;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Environment;

/* JADX INFO: loaded from: classes.dex */
public class o extends n {
    @Override // g5.l, g5.k, g5.j, g5.h
    public Intent e(Context context, String str) {
        if (!u.f(str, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
            return super.e(context, str);
        }
        Intent intent = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
        intent.setData(u.i(context));
        if (!u.a(context, intent)) {
            intent = new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION");
        }
        return !u.a(context, intent) ? h.b(context) : intent;
    }

    @Override // g5.n, g5.m, g5.l, g5.k, g5.j, g5.h
    public boolean k(Context context, String str) {
        return u.f(str, "android.permission.MANAGE_EXTERNAL_STORAGE") ? Environment.isExternalStorageManager() : super.k(context, str);
    }

    @Override // g5.n, g5.m, g5.l, g5.k
    public boolean q(Activity activity, String str) {
        if (u.f(str, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
            return false;
        }
        return super.q(activity, str);
    }
}
