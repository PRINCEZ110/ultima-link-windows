package com.blankj.utilcode.util;

import a0.v;
import android.app.Notification;
import android.app.NotificationManager;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static Notification a(i iVar) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            ((NotificationManager) b.c().getSystemService("notification")).createNotificationChannel(iVar.f3187a);
        }
        v vVar = new v(b.c());
        if (i3 >= 26) {
            vVar.m = iVar.f3187a.getId();
        }
        return vVar.a();
    }
}
