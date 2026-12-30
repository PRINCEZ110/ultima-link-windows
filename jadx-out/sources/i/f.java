package i;

import a0.u;
import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class f extends b implements j.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f8592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContextView f8593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public u f8594e;
    public WeakReference f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8595g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j.k f8596h;

    @Override // i.b
    public final void a() {
        if (this.f8595g) {
            return;
        }
        this.f8595g = true;
        this.f8594e.e(this);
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
        return this.f8596h;
    }

    @Override // i.b
    public final MenuInflater d() {
        return new j(this.f8593d.getContext());
    }

    @Override // i.b
    public final CharSequence e() {
        return this.f8593d.getSubtitle();
    }

    @Override // i.b
    public final CharSequence f() {
        return this.f8593d.getTitle();
    }

    @Override // i.b
    public final void g() {
        this.f8594e.j(this, this.f8596h);
    }

    @Override // i.b
    public final boolean h() {
        return this.f8593d.f513s;
    }

    @Override // i.b
    public final void i(View view) {
        this.f8593d.setCustomView(view);
        this.f = view != null ? new WeakReference(view) : null;
    }

    @Override // j.i
    public final void j(j.k kVar) {
        g();
        androidx.appcompat.widget.m mVar = this.f8593d.f500d;
        if (mVar != null) {
            mVar.n();
        }
    }

    @Override // j.i
    public final boolean k(j.k kVar, MenuItem menuItem) {
        return ((a) this.f8594e.f38b).b(this, menuItem);
    }

    @Override // i.b
    public final void l(int i3) {
        m(this.f8592c.getString(i3));
    }

    @Override // i.b
    public final void m(CharSequence charSequence) {
        this.f8593d.setSubtitle(charSequence);
    }

    @Override // i.b
    public final void n(int i3) {
        o(this.f8592c.getString(i3));
    }

    @Override // i.b
    public final void o(CharSequence charSequence) {
        this.f8593d.setTitle(charSequence);
    }

    @Override // i.b
    public final void p(boolean z4) {
        this.f8586b = z4;
        this.f8593d.setTitleOptional(z4);
    }
}
