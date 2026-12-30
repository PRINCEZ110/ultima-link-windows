package d1;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8305a;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f8305a) {
            case 0:
                runnable.run();
                break;
            default:
                k.a.x0().f8855g.f8858h.execute(runnable);
                break;
        }
    }
}
