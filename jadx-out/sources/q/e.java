package q;

/* JADX INFO: loaded from: classes.dex */
public final class e extends no.nordicsemi.android.support.v18.scanner.b {
    @Override // no.nordicsemi.android.support.v18.scanner.b
    public final void R(f fVar, f fVar2) {
        fVar.f9890b = fVar2;
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    public final void S(f fVar, Thread thread) {
        fVar.f9889a = thread;
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    public final boolean c(g gVar, c cVar) {
        c cVar2 = c.f9881b;
        synchronized (gVar) {
            try {
                if (gVar.f9895b != cVar) {
                    return false;
                }
                gVar.f9895b = cVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    public final boolean d(g gVar, Object obj, Object obj2) {
        synchronized (gVar) {
            try {
                if (gVar.f9894a != obj) {
                    return false;
                }
                gVar.f9894a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    public final boolean e(g gVar, f fVar, f fVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f9896c != fVar) {
                    return false;
                }
                gVar.f9896c = fVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
