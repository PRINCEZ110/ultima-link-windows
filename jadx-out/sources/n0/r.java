package n0;

import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f9129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f9130b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f9131c = new HashMap();

    public r(Runnable runnable) {
        this.f9129a = runnable;
    }

    public final void a() {
        this.f9130b.remove((Object) null);
        q qVar = (q) this.f9131c.remove(null);
        if (qVar != null) {
            qVar.f9126a.b(qVar.f9127b);
            qVar.f9127b = null;
        }
        this.f9129a.run();
    }
}
