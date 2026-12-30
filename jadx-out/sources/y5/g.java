package y5;

import java.net.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.l;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final okhttp3.a f11057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t4.b f11058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f11059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f11060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11061e;
    public List f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f11062g;

    public g(okhttp3.a aVar, t4.b bVar, okhttp3.d dVar, l lVar) {
        List list = Collections.EMPTY_LIST;
        this.f11060d = list;
        this.f = list;
        this.f11062g = new ArrayList();
        this.f11057a = aVar;
        this.f11058b = bVar;
        this.f11059c = lVar;
        List<Proxy> listSelect = aVar.f9433g.select(aVar.f9428a.l());
        this.f11060d = (listSelect == null || listSelect.isEmpty()) ? w5.c.k(Proxy.NO_PROXY) : w5.c.j(listSelect);
        this.f11061e = 0;
    }
}
