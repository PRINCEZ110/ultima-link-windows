package androidx.appcompat.app;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class w0 extends i.b implements j.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j.k f428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a0.u f429e;
    public WeakReference f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x0 f430g;

    public w0(x0 x0Var, Context context, a0.u uVar) {
        this.f430g = x0Var;
        this.f427c = context;
        this.f429e = uVar;
        j.k kVar = new j.k(context);
        kVar.f8771l = 1;
        this.f428d = kVar;
        kVar.f8765e = this;
    }

    @Override // i.b
    public final void a() {
        x0 x0Var = this.f430g;
        if (x0Var.f441i != this) {
            return;
        }
        if (x0Var.f447p) {
            x0Var.f442j = this;
            x0Var.f443k = this.f429e;
        } else {
            this.f429e.e(this);
        }
        this.f429e = null;
        x0Var.p(false);
        ActionBarContextView actionBarContextView = x0Var.f;
        if (actionBarContextView.f506k == null) {
            actionBarContextView.e();
        }
        x0Var.f436c.setHideOnContentScrollEnabled(x0Var.f452u);
        x0Var.f441i = null;
    }

    @Override // i.b
    public final View b() {
        WeakReference weakReference = this.f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // i.b
    public final j.k c() {
        return this.f428d;
    }

    @Override // i.b
    public final MenuInflater d() {
        return new i.j(this.f427c);
    }

    @Override // i.b
    public final CharSequence e() {
        return this.f430g.f.getSubtitle();
    }

    @Override // i.b
    public final CharSequence f() {
        return this.f430g.f.getTitle();
    }

    @Override // i.b
    public final void g() {
        if (this.f430g.f441i != this) {
            return;
        }
        j.k kVar = this.f428d;
        kVar.y();
        try {
            this.f429e.j(this, kVar);
        } finally {
            kVar.x();
        }
    }

    @Override // i.b
    public final boolean h() {
        return this.f430g.f.f513s;
    }

    @Override // i.b
    public final void i(View view) {
        this.f430g.f.setCustomView(view);
        this.f = new WeakReference(view);
    }

    @Override // j.i
    public final void j(j.k kVar) {
        if (this.f429e == null) {
            return;
        }
        g();
        androidx.appcompat.widget.m mVar = this.f430g.f.f500d;
        if (mVar != null) {
            mVar.n();
        }
    }

    @Override // j.i
    public final boolean k(j.k kVar, MenuItem menuItem) {
        a0.u uVar = this.f429e;
        if (uVar != null) {
            return ((i.a) uVar.f38b).b(this, menuItem);
        }
        return false;
    }

    @Override // i.b
    public final void l(int i3) {
        m(this.f430g.f434a.getResources().getString(i3));
    }

    @Override // i.b
    public final void m(CharSequence charSequence) {
        this.f430g.f.setSubtitle(charSequence);
    }

    @Override // i.b
    public final void n(int i3) {
        o(this.f430g.f434a.getResources().getString(i3));
    }

    @Override // i.b
    public final void o(CharSequence charSequence) {
        this.f430g.f.setTitle(charSequence);
    }

    @Override // i.b
    public final void p(boolean z4) {
        this.f8586b = z4;
        this.f430g.f.setTitleOptional(z4);
    }
}
