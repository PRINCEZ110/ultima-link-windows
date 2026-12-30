package g5;

import android.app.Activity;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Handler f8531a = new Handler(Looper.getMainLooper());

    public static boolean a(Context context, Intent intent) {
        if (intent == null) {
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        return !(h.i() ? packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(65536L)).isEmpty() : packageManager.queryIntentActivities(intent, 65536).isEmpty());
    }

    public static ArrayList b(Object... objArr) {
        ArrayList arrayList = new ArrayList(objArr != null ? objArr.length : 0);
        if (objArr != null && objArr.length != 0) {
            for (Object obj : objArr) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static boolean c(Context context, String str) {
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        return (h.g() ? appOpsManager.unsafeCheckOpNoThrow(str, context.getApplicationInfo().uid, context.getPackageName()) : appOpsManager.checkOpNoThrow(str, context.getApplicationInfo().uid, context.getPackageName())) == 0;
    }

    public static boolean d(Context context, String str) {
        return context.checkSelfPermission(str) == 0;
    }

    public static boolean e(Collection collection, String str) {
        if (collection.isEmpty()) {
            return false;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (f((String) it.next(), str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean f(String str, String str2) {
        int length = str.length();
        if (length != str2.length()) {
            return false;
        }
        for (int i3 = length - 1; i3 >= 0; i3--) {
            if (str.charAt(i3) != str2.charAt(i3)) {
                return false;
            }
        }
        return true;
    }

    public static Activity g(Context context) {
        while (!(context instanceof Activity)) {
            if (!(context instanceof ContextWrapper) || (context = ((ContextWrapper) context).getBaseContext()) == null) {
                return null;
            }
        }
        return (Activity) context;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0062 A[Catch: InvocationTargetException -> 0x005c, IllegalAccessException -> 0x005e, NoSuchMethodException -> 0x0060, TryCatch #4 {IllegalAccessException -> 0x005e, NoSuchMethodException -> 0x0060, InvocationTargetException -> 0x005c, blocks: (B:3:0x000a, B:6:0x0016, B:10:0x001e, B:12:0x0044, B:14:0x0057, B:21:0x0062, B:23:0x007c), top: B:50:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:23:0x007c A[Catch: InvocationTargetException -> 0x005c, IllegalAccessException -> 0x005e, NoSuchMethodException -> 0x0060, TRY_LEAVE, TryCatch #4 {IllegalAccessException -> 0x005e, NoSuchMethodException -> 0x0060, InvocationTargetException -> 0x005c, blocks: (B:3:0x000a, B:6:0x0016, B:10:0x001e, B:12:0x0044, B:14:0x0057, B:21:0x0062, B:23:0x007c), top: B:50:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:28:0x008c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x008c -> B:29:0x008d). Please report as a decompilation issue!!! */
    public static b2.i h(Context context) {
        int iIntValue;
        Integer num;
        int i3;
        String str = context.getApplicationInfo().sourceDir;
        AssetManager assets = context.getAssets();
        try {
            if (context.getApplicationInfo().targetSdkVersion < 28 || (i3 = Build.VERSION.SDK_INT) < 28 || i3 >= 30) {
                num = (Integer) assets.getClass().getDeclaredMethod("addAssetPath", String.class).invoke(assets, str);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
            } else {
                Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
                declaredMethod.setAccessible(true);
                Method method = (Method) declaredMethod.invoke(AssetManager.class, "findCookieForPath", new Class[]{String.class});
                if (method != null) {
                    method.setAccessible(true);
                    Integer num2 = (Integer) method.invoke(context.getAssets(), str);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        num = (Integer) assets.getClass().getDeclaredMethod("addAssetPath", String.class).invoke(assets, str);
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                    }
                } else {
                    num = (Integer) assets.getClass().getDeclaredMethod("addAssetPath", String.class).invoke(assets, str);
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                }
            }
        } catch (IllegalAccessException e7) {
            e7.printStackTrace();
        } catch (NoSuchMethodException e8) {
            e8.printStackTrace();
        } catch (InvocationTargetException e9) {
            e9.printStackTrace();
        }
        b2.i iVar = null;
        if (iIntValue != 0) {
            try {
                b2.i iVarO = h.o(context, iIntValue);
                try {
                    if (TextUtils.equals(context.getPackageName(), (String) iVarO.f2608b)) {
                        return iVarO;
                    }
                } catch (IOException e10) {
                    e = e10;
                    iVar = iVarO;
                    e.printStackTrace();
                    return iVar;
                } catch (XmlPullParserException e11) {
                    e = e11;
                    iVar = iVarO;
                    e.printStackTrace();
                    return iVar;
                }
            } catch (IOException e12) {
                e = e12;
            } catch (XmlPullParserException e13) {
                e = e13;
            }
        }
        return null;
    }

    public static Uri i(Context context) {
        return Uri.parse("package:" + context.getPackageName());
    }

    public static Intent j(Context context, List list) {
        if (list == null || list.isEmpty()) {
            return h.b(context);
        }
        k kVar = i.f8515a;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (l((String) it.next())) {
                    int size = list.size();
                    if (size == 1) {
                        return i.f8515a.e(context, (String) list.get(0));
                    }
                    if (size != 2) {
                        if (size == 3 && h.h() && e(list, "android.permission.MANAGE_EXTERNAL_STORAGE") && e(list, "android.permission.READ_EXTERNAL_STORAGE") && e(list, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                            return i.f8515a.e(context, "android.permission.MANAGE_EXTERNAL_STORAGE");
                        }
                    } else if (!h.i() && e(list, "android.permission.NOTIFICATION_SERVICE") && e(list, "android.permission.POST_NOTIFICATIONS")) {
                        return i.f8515a.e(context, "android.permission.NOTIFICATION_SERVICE");
                    }
                    return h.b(context);
                }
            }
        }
        if (list.size() != 1) {
            return h.b(context);
        }
        return i.f8515a.e(context, (String) list.get(0));
    }

    public static boolean k(Activity activity) {
        int rotation = h.h() ? activity.getDisplay().getRotation() : activity.getWindowManager().getDefaultDisplay().getRotation();
        return rotation == 2 || rotation == 3;
    }

    public static boolean l(String str) {
        return f(str, "android.permission.MANAGE_EXTERNAL_STORAGE") || f(str, "android.permission.REQUEST_INSTALL_PACKAGES") || f(str, "android.permission.SYSTEM_ALERT_WINDOW") || f(str, "android.permission.WRITE_SETTINGS") || f(str, "android.permission.NOTIFICATION_SERVICE") || f(str, "android.permission.PACKAGE_USAGE_STATS") || f(str, "android.permission.SCHEDULE_EXACT_ALARM") || f(str, "android.permission.BIND_NOTIFICATION_LISTENER_SERVICE") || f(str, "android.permission.ACCESS_NOTIFICATION_POLICY") || f(str, "android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS") || f(str, "android.permission.BIND_VPN_SERVICE") || f(str, "android.permission.PICTURE_IN_PICTURE");
    }

    public static boolean m(Activity activity, String str) {
        if (Build.VERSION.SDK_INT == 31) {
            try {
                return ((Boolean) PackageManager.class.getMethod("shouldShowRequestPermissionRationale", String.class).invoke(activity.getApplication().getPackageManager(), str)).booleanValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e7) {
                e7.printStackTrace();
            }
        }
        return activity.shouldShowRequestPermissionRationale(str);
    }
}
