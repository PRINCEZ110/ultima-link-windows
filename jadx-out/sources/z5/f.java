package z5;

import okhttp3.c0;
import okhttp3.s;
import okio.o;

/* JADX INFO: loaded from: classes.dex */
public final class f extends c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f11206c;

    public f(String str, long j2, o oVar) {
        this.f11204a = str;
        this.f11205b = j2;
        this.f11206c = oVar;
    }

    @Override // okhttp3.c0
    public final long d() {
        return this.f11205b;
    }

    @Override // okhttp3.c0
    public final s m() {
        String str = this.f11204a;
        if (str == null) {
            return null;
        }
        try {
            return s.a(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @Override // okhttp3.c0
    public final okio.f n() {
        return this.f11206c;
    }
}
