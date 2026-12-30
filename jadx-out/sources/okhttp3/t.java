package okhttp3;

import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import javax.net.SocketFactory;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ProxySelector f9554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l f9555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SocketFactory f9556i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e6.c f9557j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f f9558k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f9559l;
    public final b m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a2.b f9560n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final b f9561o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f9562p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f9563q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f9564r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f9565s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f9566t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f9567u;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f9552d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f9553e = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.emoji2.text.u f9549a = new androidx.emoji2.text.u(5);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f9550b = u.f9568x;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f9551c = u.f9569y;
    public final b f = new b();

    public t() {
        ProxySelector proxySelector = ProxySelector.getDefault();
        this.f9554g = proxySelector;
        if (proxySelector == null) {
            this.f9554g = new d6.a();
        }
        this.f9555h = l.f9519a;
        this.f9556i = SocketFactory.getDefault();
        this.f9557j = e6.c.f8426a;
        this.f9558k = f.f9466c;
        b bVar = b.f9448a;
        this.f9559l = bVar;
        this.m = bVar;
        this.f9560n = new a2.b(24);
        this.f9561o = b.f9449b;
        this.f9562p = true;
        this.f9563q = true;
        this.f9564r = true;
        this.f9565s = 10000;
        this.f9566t = 10000;
        this.f9567u = 10000;
    }
}
