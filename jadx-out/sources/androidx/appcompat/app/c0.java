package androidx.appcompat.app;

import android.content.Context;
import android.content.IntentFilter;
import android.view.MenuItem;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f283b;

    public c0(Context context) {
        this.f282a = context;
    }

    public void c() {
        b0 b0Var = (b0) this.f282a;
        if (b0Var != null) {
            try {
                ((g0) this.f283b).f324k.unregisterReceiver(b0Var);
            } catch (IllegalArgumentException unused) {
            }
            this.f282a = null;
        }
    }

    public abstract IntentFilter d();

    public abstract int e();

    public MenuItem f(MenuItem menuItem) {
        if (!(menuItem instanceof g0.a)) {
            return menuItem;
        }
        g0.a aVar = (g0.a) menuItem;
        if (((p.k) this.f283b) == null) {
            this.f283b = new p.k();
        }
        MenuItem menuItem2 = (MenuItem) ((p.k) this.f283b).getOrDefault(aVar, null);
        if (menuItem2 != null) {
            return menuItem2;
        }
        j.r rVar = new j.r((Context) this.f282a, aVar);
        ((p.k) this.f283b).put(aVar, rVar);
        return rVar;
    }

    public abstract void g();

    public void h() {
        c();
        IntentFilter intentFilterD = d();
        if (intentFilterD.countActions() == 0) {
            return;
        }
        if (((b0) this.f282a) == null) {
            this.f282a = new b0(this);
        }
        ((g0) this.f283b).f324k.registerReceiver((b0) this.f282a, intentFilterD);
    }

    public c0(g0 g0Var) {
        this.f283b = g0Var;
    }
}
