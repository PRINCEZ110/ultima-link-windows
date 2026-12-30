package com.umeng.analytics.process;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f7611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ConcurrentHashMap<String, a> f7612b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f7613c;

    private c() {
    }

    public static c a(Context context) {
        if (f7611a == null) {
            synchronized (c.class) {
                try {
                    if (f7611a == null) {
                        f7611a = new c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        c cVar = f7611a;
        cVar.f7613c = context;
        return cVar;
    }

    private a c(String str) {
        if (this.f7612b.get(str) != null) {
            return this.f7612b.get(str);
        }
        a aVarA = a.a(this.f7613c, str);
        this.f7612b.put(str, aVarA);
        return aVarA;
    }

    public synchronized void b(String str) {
        c(str).b();
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AtomicInteger f7614a = new AtomicInteger();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SQLiteOpenHelper f7615b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private SQLiteDatabase f7616c;

        private a() {
        }

        public static a a(Context context, String str) {
            Context appContext = UMGlobalContext.getAppContext(context);
            a aVar = new a();
            aVar.f7615b = b.a(appContext, str);
            return aVar;
        }

        public synchronized void b() {
            try {
                if (this.f7614a.decrementAndGet() == 0) {
                    this.f7616c.close();
                }
            } catch (Throwable unused) {
            }
        }

        public synchronized SQLiteDatabase a() {
            try {
                if (this.f7614a.incrementAndGet() == 1) {
                    this.f7616c = this.f7615b.getWritableDatabase();
                }
            } catch (Throwable th) {
                throw th;
            }
            return this.f7616c;
        }
    }

    public synchronized SQLiteDatabase a(String str) {
        return c(str).a();
    }
}
