package g5;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class m extends l {
    @Override // g5.l, g5.k, g5.j, g5.h
    public boolean k(Context context, String str) {
        return u.f(str, "android.permission.ACCEPT_HANDOVER") ? u.d(context, str) : super.k(context, str);
    }

    @Override // g5.l, g5.k
    public boolean q(Activity activity, String str) {
        if (u.f(str, "android.permission.ACCEPT_HANDOVER")) {
            return (activity.checkSelfPermission(str) == 0 || u.m(activity, str)) ? false : true;
        }
        return super.q(activity, str);
    }
}
