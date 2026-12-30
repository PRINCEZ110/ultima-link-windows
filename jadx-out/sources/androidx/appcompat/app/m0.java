package androidx.appcompat.app;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class m0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Runnable f385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f387e;

    public m0(Executor executor) {
        this.f383a = 1;
        s5.d.e(executor, "executor");
        this.f387e = executor;
        this.f384b = new ArrayDeque();
        this.f386d = new Object();
    }

    public final void a() {
        switch (this.f383a) {
            case 0:
                synchronized (this.f386d) {
                    try {
                        Runnable runnable = (Runnable) this.f384b.poll();
                        this.f385c = runnable;
                        if (runnable != null) {
                            ((n0) this.f387e).execute(runnable);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                synchronized (this.f386d) {
                    Object objPoll = this.f384b.poll();
                    Runnable runnable2 = (Runnable) objPoll;
                    this.f385c = runnable2;
                    if (objPoll != null) {
                        this.f387e.execute(runnable2);
                    }
                    break;
                }
                return;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f383a) {
            case 0:
                synchronized (this.f386d) {
                    try {
                        this.f384b.add(new l0(0, this, runnable));
                        if (this.f385c == null) {
                            a();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                s5.d.e(runnable, "command");
                synchronized (this.f386d) {
                    this.f384b.offer(new l0(runnable, this));
                    if (this.f385c == null) {
                        a();
                    }
                    break;
                }
                return;
        }
    }

    public m0(n0 n0Var) {
        this.f383a = 0;
        this.f386d = new Object();
        this.f384b = new ArrayDeque();
        this.f387e = n0Var;
    }
}
