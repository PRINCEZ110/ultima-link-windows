package z2;

import a0.t;
import a0.u;
import a0.v;
import a3.n;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.TypedValue;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.s0;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f11135c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f11136d = new b();

    public static AlertDialog d(Activity activity, int i3, c3.h hVar, DialogInterface.OnCancelListener onCancelListener) {
        if (i3 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(c3.g.c(activity, i3));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String strB = c3.g.b(activity, i3);
        if (strB != null) {
            builder.setPositiveButton(strB, hVar);
        }
        String strD = c3.g.d(activity, i3);
        if (strD != null) {
            builder.setTitle(strD);
        }
        Log.w("GoogleApiAvailability", n.e(i3, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void e(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof FragmentActivity) {
                s0 supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
                f fVar = new f();
                c3.m.e(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                fVar.f11145a = alertDialog;
                if (onCancelListener != null) {
                    fVar.f11146b = onCancelListener;
                }
                fVar.show(supportFragmentManager, str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        a aVar = new a();
        c3.m.e(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        aVar.f11132a = alertDialog;
        if (onCancelListener != null) {
            aVar.f11133b = onCancelListener;
        }
        aVar.show(fragmentManager, str);
    }

    public final void c(GoogleApiActivity googleApiActivity, int i3, GoogleApiActivity googleApiActivity2) {
        AlertDialog alertDialogD = d(googleApiActivity, i3, new c3.h(super.a(googleApiActivity, i3, "d"), googleApiActivity, 0), googleApiActivity2);
        if (alertDialogD == null) {
            return;
        }
        e(googleApiActivity, alertDialogD, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Context context, int i3, PendingIntent pendingIntent) {
        int i6;
        Log.w("GoogleApiAvailability", n.f(i3, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i3 == 18) {
            new g(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i3 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strF = i3 == 6 ? c3.g.f(context, "common_google_play_services_resolution_required_title") : c3.g.d(context, i3);
        if (strF == null) {
            strF = context.getResources().getString(com.yscoco.kanha.R.string.common_google_play_services_notification_ticker);
        }
        String strE = (i3 == 6 || i3 == 19) ? c3.g.e(context, "common_google_play_services_resolution_required_text", c3.g.a(context)) : c3.g.c(context, i3);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        c3.m.d(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        v vVar = new v(context);
        vVar.f49k = true;
        vVar.f52o.flags |= 16;
        vVar.f44e = v.b(strF);
        u uVar = new u(0, false);
        uVar.f39c = v.b(strE);
        vVar.c(uVar);
        if (m2.a.B(context)) {
            vVar.f52o.icon = context.getApplicationInfo().icon;
            vVar.f46h = 2;
            if (m2.a.C(context)) {
                vVar.f41b.add(new t(resources.getString(com.yscoco.kanha.R.string.common_open_on_phone), pendingIntent));
            } else {
                vVar.f45g = pendingIntent;
            }
        } else {
            vVar.f52o.icon = R.drawable.stat_sys_warning;
            vVar.f52o.tickerText = v.b(resources.getString(com.yscoco.kanha.R.string.common_google_play_services_notification_ticker));
            vVar.f52o.when = System.currentTimeMillis();
            vVar.f45g = pendingIntent;
            vVar.f = v.b(strE);
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 26) {
            if (i7 < 26) {
                throw new IllegalStateException();
            }
            synchronized (f11135c) {
            }
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
            String string = context.getResources().getString(com.yscoco.kanha.R.string.common_google_play_services_notification_channel_name);
            if (notificationChannel == null) {
                notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
            } else if (!string.contentEquals(notificationChannel.getName())) {
                notificationChannel.setName(string);
                notificationManager.createNotificationChannel(notificationChannel);
            }
            vVar.m = "com.google.android.gms.availability";
        }
        Notification notificationA = vVar.a();
        if (i3 == 1 || i3 == 2 || i3 == 3) {
            d.f11139a.set(false);
            i6 = 10436;
        } else {
            i6 = 39789;
        }
        notificationManager.notify(i6, notificationA);
    }

    public final void g(Activity activity, a3.e eVar, int i3, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogD = d(activity, i3, new c3.h(super.a(activity, i3, "d"), eVar, 1), onCancelListener);
        if (alertDialogD == null) {
            return;
        }
        e(activity, alertDialogD, "GooglePlayServicesErrorDialog", onCancelListener);
    }
}
