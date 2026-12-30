package y3;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10900a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayDeque f10901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10902c;

    public final void a(g gVar) {
        synchronized (this.f10900a) {
            try {
                if (this.f10901b == null) {
                    this.f10901b = new ArrayDeque();
                }
                this.f10901b.add(gVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(b bVar) {
        g gVar;
        synchronized (this.f10900a) {
            if (this.f10901b != null && !this.f10902c) {
                this.f10902c = true;
                while (true) {
                    synchronized (this.f10900a) {
                        try {
                            gVar = (g) this.f10901b.poll();
                            if (gVar == null) {
                                this.f10902c = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    gVar.a(bVar);
                }
            }
        }
    }
}
