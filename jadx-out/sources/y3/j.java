package y3;

import c3.m;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.tasks.DuplicateTaskCompletionException;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.yscoco.kanha.ui.DeviceFindActivity;
import java.lang.ref.WeakReference;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class j extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10904a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f10905b = new h();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f10907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f10908e;
    public Exception f;

    @Override // y3.b
    public final Object a() {
        Object obj;
        synchronized (this.f10904a) {
            try {
                m.f("Task is not yet complete", this.f10906c);
                if (this.f10907d) {
                    throw new CancellationException("Task is already canceled.");
                }
                Exception exc = this.f;
                if (exc != null) {
                    throw new RuntimeExecutionException(exc);
                }
                obj = this.f10908e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // y3.b
    public final boolean b() {
        boolean z4;
        synchronized (this.f10904a) {
            try {
                z4 = false;
                if (this.f10906c && !this.f10907d && this.f == null) {
                    z4 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z4;
    }

    public final j c(DeviceFindActivity deviceFindActivity, com.yscoco.kanha.ui.a aVar) {
        i iVar;
        f fVar = new f(d.f10895a, aVar);
        this.f10905b.a(fVar);
        a3.e eVarB = LifecycleCallback.b(deviceFindActivity);
        synchronized (eVarB) {
            try {
                iVar = (i) eVarB.b(i.class, "TaskOnStopCallback");
                if (iVar == null) {
                    iVar = new i(eVarB);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (iVar.f10903b) {
            iVar.f10903b.add(new WeakReference(fVar));
        }
        g();
        return this;
    }

    public final void d(Exception exc) {
        m.e(exc, "Exception must not be null");
        synchronized (this.f10904a) {
            f();
            this.f10906c = true;
            this.f = exc;
        }
        this.f10905b.b(this);
    }

    public final void e(Object obj) {
        synchronized (this.f10904a) {
            f();
            this.f10906c = true;
            this.f10908e = obj;
        }
        this.f10905b.b(this);
    }

    public final void f() {
        boolean z4;
        Exception exc;
        String strConcat;
        if (this.f10906c) {
            int i3 = DuplicateTaskCompletionException.f3915a;
            synchronized (this.f10904a) {
                z4 = this.f10906c;
            }
            if (!z4) {
                throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
            }
            synchronized (this.f10904a) {
                exc = this.f;
            }
            if (exc != null) {
                strConcat = "failure";
            } else if (b()) {
                strConcat = "result ".concat(String.valueOf(a()));
            } else {
                strConcat = this.f10907d ? "cancellation" : "unknown issue";
            }
        }
    }

    public final void g() {
        synchronized (this.f10904a) {
            try {
                if (this.f10906c) {
                    this.f10905b.b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
