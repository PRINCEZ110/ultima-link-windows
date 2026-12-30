package com.umeng.analytics.pro;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SQLiteOpenHelper f7415b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Context f7416d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AtomicInteger f7417a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SQLiteDatabase f7418c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final i f7419a = new i();

        private a() {
        }
    }

    public static i a(Context context) {
        if (f7416d == null && context != null) {
            Context applicationContext = context.getApplicationContext();
            f7416d = applicationContext;
            f7415b = h.a(applicationContext);
        }
        return a.f7419a;
    }

    public synchronized void b() {
        try {
            if (this.f7417a.decrementAndGet() == 0) {
                this.f7418c.close();
            }
        } catch (Throwable unused) {
        }
    }

    private i() {
        this.f7417a = new AtomicInteger();
    }

    public synchronized SQLiteDatabase a() {
        try {
            if (this.f7417a.incrementAndGet() == 1) {
                this.f7418c = f7415b.getWritableDatabase();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f7418c;
    }
}
