package com.blankj.utilcode.util;

import android.app.NotificationChannel;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f3186b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public NotificationChannel f3187a;

    static {
        String packageName = b.c().getPackageName();
        String packageName2 = b.c().getPackageName();
        i iVar = new i();
        if (Build.VERSION.SDK_INT >= 26) {
            iVar.f3187a = h.a(packageName, packageName2);
        }
        f3186b = iVar;
    }
}
