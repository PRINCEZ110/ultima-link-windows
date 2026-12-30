package androidx.lifecycle;

import android.os.Looper;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object f1964k = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l.f f1966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f1969e;
    public volatile Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1970g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1971h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1972i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a3.l f1973j;

    public x(int i3) {
        this.f1965a = new Object();
        this.f1966b = new l.f();
        this.f1967c = 0;
        this.f = f1964k;
        this.f1973j = new a3.l(9, this);
        this.f1969e = null;
        this.f1970g = 0;
    }

    public static void a(String str) {
        k.a.x0().f8855g.getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(a3.n.i("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(w wVar) {
        if (wVar.f1961b) {
            if (!wVar.f()) {
                wVar.c(false);
                return;
            }
            int i3 = wVar.f1962c;
            int i6 = this.f1970g;
            if (i3 >= i6) {
                return;
            }
            wVar.f1962c = i6;
            wVar.f1960a.onChanged(this.f1969e);
        }
    }

    public final void c(w wVar) {
        if (this.f1971h) {
            this.f1972i = true;
            return;
        }
        this.f1971h = true;
        do {
            this.f1972i = false;
            if (wVar != null) {
                b(wVar);
                wVar = null;
            } else {
                l.f fVar = this.f1966b;
                fVar.getClass();
                l.d dVar = new l.d(fVar);
                fVar.f8907c.put(dVar, Boolean.FALSE);
                while (dVar.hasNext()) {
                    b((w) ((Map.Entry) dVar.next()).getValue());
                    if (this.f1972i) {
                        break;
                    }
                }
            }
        } while (this.f1972i);
        this.f1971h = false;
    }

    public final Object d() {
        Object obj = this.f1969e;
        if (obj != f1964k) {
            return obj;
        }
        return null;
    }

    public final void e(r rVar, z zVar) {
        Object obj;
        a("observe");
        if (((t) rVar.getLifecycle()).f1953c == Lifecycle$State.f1889a) {
            return;
        }
        LiveData$LifecycleBoundObserver liveData$LifecycleBoundObserver = new LiveData$LifecycleBoundObserver(this, rVar, zVar);
        l.f fVar = this.f1966b;
        l.c cVarA = fVar.a(zVar);
        if (cVarA != null) {
            obj = cVarA.f8899b;
        } else {
            l.c cVar = new l.c(zVar, liveData$LifecycleBoundObserver);
            fVar.f8908d++;
            l.c cVar2 = fVar.f8906b;
            if (cVar2 == null) {
                fVar.f8905a = cVar;
                fVar.f8906b = cVar;
            } else {
                cVar2.f8900c = cVar;
                cVar.f8901d = cVar2;
                fVar.f8906b = cVar;
            }
            obj = null;
        }
        w wVar = (w) obj;
        if (wVar != null && !wVar.e(rVar)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (wVar != null) {
            return;
        }
        rVar.getLifecycle().a(liveData$LifecycleBoundObserver);
    }

    public final void f(z zVar) {
        Object obj;
        a("observeForever");
        v vVar = new v(this, zVar);
        l.f fVar = this.f1966b;
        l.c cVarA = fVar.a(zVar);
        if (cVarA != null) {
            obj = cVarA.f8899b;
        } else {
            l.c cVar = new l.c(zVar, vVar);
            fVar.f8908d++;
            l.c cVar2 = fVar.f8906b;
            if (cVar2 == null) {
                fVar.f8905a = cVar;
                fVar.f8906b = cVar;
            } else {
                cVar2.f8900c = cVar;
                cVar.f8901d = cVar2;
                fVar.f8906b = cVar;
            }
            obj = null;
        }
        w wVar = (w) obj;
        if (wVar instanceof LiveData$LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (wVar != null) {
            return;
        }
        vVar.c(true);
    }

    public void g() {
    }

    public void h() {
    }

    public void i(Object obj) {
        boolean z4;
        synchronized (this.f1965a) {
            z4 = this.f == f1964k;
            this.f = obj;
        }
        if (z4) {
            k.a.x0().y0(this.f1973j);
        }
    }

    public final void j(z zVar) {
        a("removeObserver");
        w wVar = (w) this.f1966b.b(zVar);
        if (wVar == null) {
            return;
        }
        wVar.d();
        wVar.c(false);
    }

    public void k(Object obj) {
        a("setValue");
        this.f1970g++;
        this.f1969e = obj;
        c(null);
    }

    public x() {
        this.f1965a = new Object();
        this.f1966b = new l.f();
        this.f1967c = 0;
        Object obj = f1964k;
        this.f = obj;
        this.f1973j = new a3.l(9, this);
        this.f1969e = obj;
        this.f1970g = -1;
    }
}
