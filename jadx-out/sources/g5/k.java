package g5;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
public class k extends j {
    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    @Override // g5.j, g5.h
    public Intent e(Context context, String str) {
        Intent intentE;
        if (u.f(str, "android.permission.WRITE_SETTINGS")) {
            Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
            intent.setData(u.i(context));
            return !u.a(context, intent) ? h.b(context) : intent;
        }
        if (u.f(str, "android.permission.ACCESS_NOTIFICATION_POLICY")) {
            Intent intent2 = new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_DETAIL_SETTINGS");
            intent2.setData(u.i(context));
            if (h.l()) {
                intent2 = new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
            } else {
                String lowerCase = Build.BRAND.toLowerCase();
                String lowerCase2 = Build.MANUFACTURER.toLowerCase();
                String str2 = h.f8514a[0];
                if (lowerCase.contains(str2) || lowerCase2.contains(str2)) {
                    intent2 = new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
                }
            }
            return !u.a(context, intent2) ? h.b(context) : intent2;
        }
        if (u.f(str, "android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS")) {
            Intent intent3 = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
            intent3.setData(u.i(context));
            if (!u.a(context, intent3)) {
                intent3 = new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS");
            }
            return !u.a(context, intent3) ? h.b(context) : intent3;
        }
        if (u.f(str, "android.permission.PACKAGE_USAGE_STATS")) {
            Intent intent4 = new Intent("android.settings.USAGE_ACCESS_SETTINGS");
            if (h.g()) {
                intent4.setData(u.i(context));
            }
            return !u.a(context, intent4) ? h.b(context) : intent4;
        }
        if (u.f(str, "android.permission.SYSTEM_ALERT_WINDOW")) {
            if (h.h() && h.m() && h.n()) {
                Intent intentC = h.c(context);
                intentE = h.b(context);
                if (intentC != null) {
                    w.a(intentC).putExtra("sub_intent_key", intentE);
                    return intentC;
                }
            } else {
                Intent intent5 = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
                intent5.setData(u.i(context));
                if (u.a(context, intent5)) {
                    return intent5;
                }
                intentE = h.b(context);
            }
        } else if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
            if (h.m()) {
                Intent intentC2 = h.n() ? h.c(context) : null;
                intentE = h.b(context);
                if (intentC2 != null) {
                    w.a(intentC2).putExtra("sub_intent_key", intentE);
                    return intentC2;
                }
            } else {
                intentE = h.b(context);
            }
        } else if (u.f(str, "android.permission.NOTIFICATION_SERVICE")) {
            intentE = h.d(context);
        } else {
            intentE = (h.i() || !u.f(str, "android.permission.POST_NOTIFICATIONS")) ? super.e(context, str) : h.d(context);
        }
        return intentE;
    }

    @Override // g5.j, g5.h
    public boolean k(Context context, String str) {
        if (!h.i()) {
            if (u.f(str, "android.permission.POST_NOTIFICATIONS")) {
                return p(context, str);
            }
            if (u.f(str, "android.permission.NEARBY_WIFI_DEVICES")) {
                return u.d(context, "android.permission.ACCESS_FINE_LOCATION");
            }
            if (u.f(str, "android.permission.BODY_SENSORS_BACKGROUND")) {
                return u.d(context, "android.permission.BODY_SENSORS");
            }
            if (u.f(str, "android.permission.READ_MEDIA_IMAGES") || u.f(str, "android.permission.READ_MEDIA_VIDEO") || u.f(str, "android.permission.READ_MEDIA_AUDIO")) {
                return u.d(context, "android.permission.READ_EXTERNAL_STORAGE");
            }
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 31) {
            if (u.f(str, "android.permission.BLUETOOTH_SCAN")) {
                return u.d(context, "android.permission.ACCESS_FINE_LOCATION");
            }
            if (u.f(str, "android.permission.BLUETOOTH_CONNECT") || u.f(str, "android.permission.BLUETOOTH_ADVERTISE")) {
                return true;
            }
        }
        if (!h.h() && u.f(str, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
            return u.d(context, "android.permission.READ_EXTERNAL_STORAGE") && context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
        }
        if (!h.g()) {
            if (u.f(str, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                return u.d(context, "android.permission.ACCESS_FINE_LOCATION");
            }
            if (u.f(str, "android.permission.ACTIVITY_RECOGNITION")) {
                return true;
            }
            if (u.f(str, "android.permission.ACCESS_MEDIA_LOCATION")) {
                return u.d(context, "android.permission.READ_EXTERNAL_STORAGE");
            }
        }
        if (i3 < 28 && u.f(str, "android.permission.ACCEPT_HANDOVER")) {
            return true;
        }
        if (!h.j()) {
            if (u.f(str, "android.permission.ANSWER_PHONE_CALLS")) {
                return true;
            }
            if (u.f(str, "android.permission.READ_PHONE_NUMBERS")) {
                return u.d(context, "android.permission.READ_PHONE_STATE");
            }
        }
        if (u.f(str, "com.android.permission.GET_INSTALLED_APPS") || u.f(str, "android.permission.POST_NOTIFICATIONS")) {
            return p(context, str);
        }
        if (!u.l(str)) {
            return u.d(context, str);
        }
        if (u.f(str, "android.permission.WRITE_SETTINGS")) {
            return Settings.System.canWrite(context);
        }
        if (u.f(str, "android.permission.ACCESS_NOTIFICATION_POLICY")) {
            return ((NotificationManager) context.getSystemService(NotificationManager.class)).isNotificationPolicyAccessGranted();
        }
        return u.f(str, "android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS") ? ((PowerManager) context.getSystemService(PowerManager.class)).isIgnoringBatteryOptimizations(context.getPackageName()) : p(context, str);
    }

    public final boolean p(Context context, String str) {
        if (u.f(str, "android.permission.PACKAGE_USAGE_STATS")) {
            return u.c(context, "android:get_usage_stats");
        }
        if (u.f(str, "android.permission.SYSTEM_ALERT_WINDOW")) {
            return Settings.canDrawOverlays(context);
        }
        if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
            return e.a(context);
        }
        if (u.f(str, "android.permission.NOTIFICATION_SERVICE")) {
            return ((NotificationManager) context.getSystemService(NotificationManager.class)).areNotificationsEnabled();
        }
        return (h.i() || !u.f(str, "android.permission.POST_NOTIFICATIONS")) ? super.k(context, str) : ((NotificationManager) context.getSystemService(NotificationManager.class)).areNotificationsEnabled();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0076  */
    /* JADX WARN: Code duplicated, block: B:41:0x007e  */
    /* JADX WARN: Code duplicated, block: B:47:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x009f  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b3 A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d4 A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:86:0x0101  */
    /* JADX WARN: Code duplicated, block: B:88:0x0109 A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Code duplicated, block: B:89:0x010a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0111  */
    /* JADX WARN: Code duplicated, block: B:94:0x0119  */
    public boolean q(Activity activity, String str) {
        int i3;
        if (h.i()) {
            i3 = Build.VERSION.SDK_INT;
            if (i3 < 31) {
                if (u.f(str, "android.permission.BLUETOOTH_SCAN")) {
                    if (activity.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0 && !u.m(activity, "android.permission.ACCESS_FINE_LOCATION")) {
                    }
                } else if (!u.f(str, "android.permission.BLUETOOTH_CONNECT") && !u.f(str, "android.permission.BLUETOOTH_ADVERTISE")) {
                    if (h.g()) {
                        if (i3 < 28 || !u.f(str, "android.permission.ACCEPT_HANDOVER")) {
                            if (h.j()) {
                                if (!u.f(str, "com.android.permission.GET_INSTALLED_APPS") || u.f(str, "android.permission.POST_NOTIFICATIONS")) {
                                    return r(activity, str);
                                }
                                if (!u.l(str) && activity.checkSelfPermission(str) != 0 && !u.m(activity, str)) {
                                    return true;
                                }
                            } else if (!u.f(str, "android.permission.ANSWER_PHONE_CALLS")) {
                                if (!u.f(str, "android.permission.READ_PHONE_NUMBERS")) {
                                    if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                                    }
                                    return r(activity, str);
                                }
                                if (activity.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0 && !u.m(activity, "android.permission.READ_PHONE_STATE")) {
                                    return true;
                                }
                            }
                        }
                    } else if (u.f(str, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                        if (activity.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0 && !u.m(activity, "android.permission.ACCESS_FINE_LOCATION")) {
                            return true;
                        }
                    } else if (!u.f(str, "android.permission.ACTIVITY_RECOGNITION")) {
                        if (u.f(str, "android.permission.ACCESS_MEDIA_LOCATION")) {
                            if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0 && !u.m(activity, "android.permission.READ_EXTERNAL_STORAGE")) {
                                return true;
                            }
                        } else if (i3 < 28) {
                            if (h.j()) {
                                if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                                }
                                return r(activity, str);
                            }
                            if (!u.f(str, "android.permission.ANSWER_PHONE_CALLS")) {
                                if (!u.f(str, "android.permission.READ_PHONE_NUMBERS")) {
                                    if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                                    }
                                    return r(activity, str);
                                }
                                if (activity.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                                    return false;
                                }
                                return true;
                            }
                        } else {
                            if (h.j()) {
                                if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                                }
                                return r(activity, str);
                            }
                            if (!u.f(str, "android.permission.ANSWER_PHONE_CALLS")) {
                                if (!u.f(str, "android.permission.READ_PHONE_NUMBERS")) {
                                    if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                                    }
                                    return r(activity, str);
                                }
                                if (activity.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                                    return false;
                                }
                                return true;
                            }
                        }
                    }
                }
            } else if (h.g()) {
                if (i3 < 28) {
                    if (h.j()) {
                        if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                        }
                        return r(activity, str);
                    }
                    if (!u.f(str, "android.permission.ANSWER_PHONE_CALLS")) {
                        if (!u.f(str, "android.permission.READ_PHONE_NUMBERS")) {
                            if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                            }
                            return r(activity, str);
                        }
                        if (activity.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                            return false;
                        }
                        return true;
                    }
                } else {
                    if (h.j()) {
                        if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                        }
                        return r(activity, str);
                    }
                    if (!u.f(str, "android.permission.ANSWER_PHONE_CALLS")) {
                        if (!u.f(str, "android.permission.READ_PHONE_NUMBERS")) {
                            if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                            }
                            return r(activity, str);
                        }
                        if (activity.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                            return false;
                        }
                        return true;
                    }
                }
            } else {
                if (u.f(str, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                    if (activity.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
                        return false;
                    }
                    return true;
                }
                if (!u.f(str, "android.permission.ACTIVITY_RECOGNITION")) {
                    if (u.f(str, "android.permission.ACCESS_MEDIA_LOCATION")) {
                        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
                            return false;
                        }
                        return true;
                    }
                    if (i3 < 28) {
                        if (h.j()) {
                            if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                            }
                            return r(activity, str);
                        }
                        if (!u.f(str, "android.permission.ANSWER_PHONE_CALLS")) {
                            if (!u.f(str, "android.permission.READ_PHONE_NUMBERS")) {
                                if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                                }
                                return r(activity, str);
                            }
                            if (activity.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                                return false;
                            }
                            return true;
                        }
                    } else {
                        if (h.j()) {
                            if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                            }
                            return r(activity, str);
                        }
                        if (!u.f(str, "android.permission.ANSWER_PHONE_CALLS")) {
                            if (!u.f(str, "android.permission.READ_PHONE_NUMBERS")) {
                                if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                                }
                                return r(activity, str);
                            }
                            if (activity.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                                return false;
                            }
                            return true;
                        }
                    }
                }
            }
        } else {
            if (u.f(str, "android.permission.POST_NOTIFICATIONS")) {
                return r(activity, str);
            }
            if (u.f(str, "android.permission.NEARBY_WIFI_DEVICES")) {
                if (activity.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0 && !u.m(activity, "android.permission.ACCESS_FINE_LOCATION")) {
                    return true;
                }
            } else if (u.f(str, "android.permission.BODY_SENSORS_BACKGROUND")) {
                if (activity.checkSelfPermission("android.permission.BODY_SENSORS") != 0 && !u.m(activity, "android.permission.BODY_SENSORS")) {
                    return true;
                }
            } else if (!u.f(str, "android.permission.READ_MEDIA_IMAGES") && !u.f(str, "android.permission.READ_MEDIA_VIDEO") && !u.f(str, "android.permission.READ_MEDIA_AUDIO")) {
                i3 = Build.VERSION.SDK_INT;
                if (i3 < 31) {
                    if (u.f(str, "android.permission.BLUETOOTH_SCAN")) {
                        return activity.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0;
                    }
                    if (!u.f(str, "android.permission.BLUETOOTH_CONNECT")) {
                        if (h.g()) {
                            if (i3 < 28) {
                                if (h.j()) {
                                    if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                                    }
                                    return r(activity, str);
                                }
                                if (!u.f(str, "android.permission.ANSWER_PHONE_CALLS")) {
                                    if (!u.f(str, "android.permission.READ_PHONE_NUMBERS")) {
                                        if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                                        }
                                        return r(activity, str);
                                    }
                                    if (activity.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                                        return false;
                                    }
                                    return true;
                                }
                            } else {
                                if (h.j()) {
                                    if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                                    }
                                    return r(activity, str);
                                }
                                if (!u.f(str, "android.permission.ANSWER_PHONE_CALLS")) {
                                    if (!u.f(str, "android.permission.READ_PHONE_NUMBERS")) {
                                        if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                                        }
                                        return r(activity, str);
                                    }
                                    if (activity.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                                        return false;
                                    }
                                    return true;
                                }
                            }
                        } else {
                            if (u.f(str, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                                if (activity.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
                                    return false;
                                }
                                return true;
                            }
                            if (!u.f(str, "android.permission.ACTIVITY_RECOGNITION")) {
                                if (u.f(str, "android.permission.ACCESS_MEDIA_LOCATION")) {
                                    if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
                                        return false;
                                    }
                                    return true;
                                }
                                if (i3 < 28) {
                                    if (h.j()) {
                                        if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                                        }
                                        return r(activity, str);
                                    }
                                    if (!u.f(str, "android.permission.ANSWER_PHONE_CALLS")) {
                                        if (!u.f(str, "android.permission.READ_PHONE_NUMBERS")) {
                                            if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                                            }
                                            return r(activity, str);
                                        }
                                        if (activity.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                                            return false;
                                        }
                                        return true;
                                    }
                                } else {
                                    if (h.j()) {
                                        if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                                        }
                                        return r(activity, str);
                                    }
                                    if (!u.f(str, "android.permission.ANSWER_PHONE_CALLS")) {
                                        if (!u.f(str, "android.permission.READ_PHONE_NUMBERS")) {
                                            if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                                            }
                                            return r(activity, str);
                                        }
                                        if (activity.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                                            return false;
                                        }
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                } else if (h.g()) {
                    if (i3 < 28) {
                        if (h.j()) {
                            if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                            }
                            return r(activity, str);
                        }
                        if (!u.f(str, "android.permission.ANSWER_PHONE_CALLS")) {
                            if (!u.f(str, "android.permission.READ_PHONE_NUMBERS")) {
                                if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                                }
                                return r(activity, str);
                            }
                            if (activity.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                                return false;
                            }
                            return true;
                        }
                    } else {
                        if (h.j()) {
                            if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                            }
                            return r(activity, str);
                        }
                        if (!u.f(str, "android.permission.ANSWER_PHONE_CALLS")) {
                            if (!u.f(str, "android.permission.READ_PHONE_NUMBERS")) {
                                if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                                }
                                return r(activity, str);
                            }
                            if (activity.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                                return false;
                            }
                            return true;
                        }
                    }
                } else {
                    if (u.f(str, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                        if (activity.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
                            return false;
                        }
                        return true;
                    }
                    if (!u.f(str, "android.permission.ACTIVITY_RECOGNITION")) {
                        if (u.f(str, "android.permission.ACCESS_MEDIA_LOCATION")) {
                            if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
                                return false;
                            }
                            return true;
                        }
                        if (i3 < 28) {
                            if (h.j()) {
                                if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                                }
                                return r(activity, str);
                            }
                            if (!u.f(str, "android.permission.ANSWER_PHONE_CALLS")) {
                                if (!u.f(str, "android.permission.READ_PHONE_NUMBERS")) {
                                    if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                                    }
                                    return r(activity, str);
                                }
                                if (activity.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                                    return false;
                                }
                                return true;
                            }
                        } else {
                            if (h.j()) {
                                if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                                }
                                return r(activity, str);
                            }
                            if (!u.f(str, "android.permission.ANSWER_PHONE_CALLS")) {
                                if (!u.f(str, "android.permission.READ_PHONE_NUMBERS")) {
                                    if (u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
                                    }
                                    return r(activity, str);
                                }
                                if (activity.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                                    return false;
                                }
                                return true;
                            }
                        }
                    }
                }
            } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 && !u.m(activity, "android.permission.READ_EXTERNAL_STORAGE")) {
                return true;
            }
        }
        return false;
    }

    public final boolean r(Activity activity, String str) {
        if (u.f(str, "android.permission.PACKAGE_USAGE_STATS") || u.f(str, "android.permission.SYSTEM_ALERT_WINDOW")) {
            return false;
        }
        if (!u.f(str, "com.android.permission.GET_INSTALLED_APPS")) {
            if (u.f(str, "android.permission.NOTIFICATION_SERVICE")) {
                return false;
            }
            if (!h.i() && u.f(str, "android.permission.POST_NOTIFICATIONS")) {
                return false;
            }
            u.f(str, "android.permission.BIND_NOTIFICATION_LISTENER_SERVICE");
            return false;
        }
        if (e.c(activity)) {
            return (activity.checkSelfPermission("com.android.permission.GET_INSTALLED_APPS") == 0 || u.m(activity, "com.android.permission.GET_INSTALLED_APPS")) ? false : true;
        }
        if (!h.m()) {
            return false;
        }
        e.b();
        if (h.n()) {
            return !e.a(activity);
        }
        return false;
    }
}
