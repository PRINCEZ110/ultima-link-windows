package g5;

import android.app.Activity;
import android.app.AlarmManager;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public class p extends o {
    @Override // g5.o, g5.l, g5.k, g5.j, g5.h
    public Intent e(Context context, String str) {
        if (!u.f(str, "android.permission.SCHEDULE_EXACT_ALARM")) {
            return super.e(context, str);
        }
        Intent intent = new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
        intent.setData(u.i(context));
        return !u.a(context, intent) ? h.b(context) : intent;
    }

    @Override // g5.o, g5.n, g5.m, g5.l, g5.k, g5.j, g5.h
    public boolean k(Context context, String str) {
        if (u.f(str, "android.permission.SCHEDULE_EXACT_ALARM")) {
            return ((AlarmManager) context.getSystemService(AlarmManager.class)).canScheduleExactAlarms();
        }
        return (u.f(str, "android.permission.BLUETOOTH_SCAN") || u.f(str, "android.permission.BLUETOOTH_CONNECT") || u.f(str, "android.permission.BLUETOOTH_ADVERTISE")) ? u.d(context, str) : super.k(context, str);
    }

    @Override // g5.o, g5.n, g5.m, g5.l, g5.k
    public boolean q(Activity activity, String str) {
        if (!u.f(str, "android.permission.SCHEDULE_EXACT_ALARM")) {
            if (u.f(str, "android.permission.BLUETOOTH_SCAN") || u.f(str, "android.permission.BLUETOOTH_CONNECT") || u.f(str, "android.permission.BLUETOOTH_ADVERTISE")) {
                if (activity.checkSelfPermission(str) != 0 && !u.m(activity, str)) {
                    return true;
                }
            } else {
                if (activity.getApplicationInfo().targetSdkVersion < 31 || !u.f(str, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                    return super.q(activity, str);
                }
                if (activity.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0 || activity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    if (activity.checkSelfPermission(str) != 0 && !u.m(activity, str)) {
                        return true;
                    }
                } else if (!u.m(activity, "android.permission.ACCESS_FINE_LOCATION") && !u.m(activity, "android.permission.ACCESS_COARSE_LOCATION")) {
                    return true;
                }
            }
        }
        return false;
    }
}
