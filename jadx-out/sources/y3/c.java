package y3;

import c3.m;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f10894a = new j();

    public final void a(Exception exc) {
        j jVar = this.f10894a;
        jVar.getClass();
        m.e(exc, "Exception must not be null");
        synchronized (jVar.f10904a) {
            try {
                if (jVar.f10906c) {
                    return;
                }
                jVar.f10906c = true;
                jVar.f = exc;
                jVar.f10905b.b(jVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
