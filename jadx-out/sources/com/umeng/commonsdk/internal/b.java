package com.umeng.commonsdk.internal;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f7862b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f7863a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f7864c;

    private b(Context context) {
        this.f7863a = context;
        this.f7864c = new c(context);
    }

    public static synchronized b a(Context context) {
        try {
            if (f7862b == null) {
                f7862b = new b(context.getApplicationContext());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f7862b;
    }

    public c a() {
        return this.f7864c;
    }
}
