package a0;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f40a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f44e;
    public CharSequence f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PendingIntent f45g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f46h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public u f48j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Bundle f50l;
    public String m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f51n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Notification f52o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f53p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f41b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f42c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f43d = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f47i = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f49k = false;

    public v(Context context) {
        Notification notification = new Notification();
        this.f52o = notification;
        this.f40a = context;
        this.m = null;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f46h = 0;
        this.f53p = new ArrayList();
        this.f51n = true;
    }

    public static CharSequence b(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public final Notification a() {
        Bundle bundle;
        w wVar = new w(this);
        v vVar = wVar.f55b;
        u uVar = vVar.f48j;
        Notification.Builder builder = wVar.f54a;
        if (uVar != null) {
            new Notification.BigTextStyle(builder).setBigContentTitle(null).bigText((CharSequence) uVar.f39c);
        }
        Notification notificationBuild = Build.VERSION.SDK_INT >= 26 ? builder.build() : builder.build();
        if (uVar != null) {
            vVar.f48j.getClass();
        }
        if (uVar != null && (bundle = notificationBuild.extras) != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", "androidx.core.app.NotificationCompat$BigTextStyle");
        }
        return notificationBuild;
    }

    public final void c(u uVar) {
        if (this.f48j != uVar) {
            this.f48j = uVar;
            if (((v) uVar.f38b) != this) {
                uVar.f38b = this;
                c(uVar);
            }
        }
    }
}
