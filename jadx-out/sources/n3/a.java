package n3;

import android.os.Bundle;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f9246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bundle f9247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinkedList f9248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a2.c f9249d = new a2.c(20, this);

    public abstract void a(a2.c cVar);

    public final void b(int i3) {
        while (!this.f9248c.isEmpty() && ((j) this.f9248c.getLast()).a() >= i3) {
            this.f9248c.removeLast();
        }
    }

    public final void c(Bundle bundle, j jVar) {
        if (this.f9246a != null) {
            jVar.b();
            return;
        }
        if (this.f9248c == null) {
            this.f9248c = new LinkedList();
        }
        this.f9248c.add(jVar);
        if (bundle != null) {
            Bundle bundle2 = this.f9247b;
            if (bundle2 == null) {
                this.f9247b = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        a(this.f9249d);
    }
}
