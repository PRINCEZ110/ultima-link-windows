package androidx.sqlite.db.framework;

import android.content.Context;
import androidx.room.s;

/* JADX INFO: loaded from: classes.dex */
public final class f implements i1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f2457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k5.a f2458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2459e;

    public f(Context context, String str, s sVar) {
        s5.d.e(context, com.umeng.analytics.pro.f.X);
        s5.d.e(sVar, "callback");
        this.f2455a = context;
        this.f2456b = str;
        this.f2457c = sVar;
        this.f2458d = kotlin.a.a(new r5.a() { // from class: androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$lazyDelegate$1
            {
                super(0);
            }

            @Override // r5.a
            public final Object a() {
                String str2 = this.this$0.f2456b;
                f fVar = this.this$0;
                Context context2 = fVar.f2455a;
                String str3 = fVar.f2456b;
                c cVar = new c();
                cVar.f2446a = null;
                e eVar = new e(context2, str3, cVar, fVar.f2457c);
                eVar.setWriteAheadLoggingEnabled(this.this$0.f2459e);
                return eVar;
            }
        });
    }

    public final i1.a b() {
        return ((e) this.f2458d.getValue()).b(true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        k5.a aVar = this.f2458d;
        if (aVar.a()) {
            ((e) aVar.getValue()).close();
        }
    }
}
