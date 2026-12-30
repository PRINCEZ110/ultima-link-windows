package androidx.recyclerview.widget;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f f2148h = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f2149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z1 f2150b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f2153e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2154g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArrayList f2152d = new CopyOnWriteArrayList();
    public List f = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f2151c = f2148h;

    public g(c cVar, z1 z1Var) {
        this.f2149a = cVar;
        this.f2150b = z1Var;
    }

    public final void a(List list, Runnable runnable) {
        for (e eVar : this.f2152d) {
            ((k0) eVar).f2212a.onCurrentListChanged(list, this.f);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void b(List list, Runnable runnable) {
        int i3 = this.f2154g + 1;
        this.f2154g = i3;
        List list2 = this.f2153e;
        if (list == list2) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        List list3 = this.f;
        c cVar = this.f2149a;
        if (list == null) {
            int size = list2.size();
            this.f2153e = null;
            this.f = Collections.EMPTY_LIST;
            cVar.a(0, size);
            a(list3, runnable);
            return;
        }
        if (list2 != null) {
            ((Executor) this.f2150b.f2348a).execute(new androidx.fragment.app.i1(this, list2, list, i3, runnable));
            return;
        }
        this.f2153e = list;
        this.f = Collections.unmodifiableList(list);
        cVar.c(0, list.size());
        a(list3, runnable);
    }
}
