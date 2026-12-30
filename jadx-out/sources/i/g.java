package i;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import j.a0;

/* JADX INFO: loaded from: classes.dex */
public final class g extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f8598b;

    public g(Context context, b bVar) {
        this.f8597a = context;
        this.f8598b = bVar;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f8598b.a();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f8598b.b();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new a0(this.f8597a, this.f8598b.c());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f8598b.d();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f8598b.e();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f8598b.f8585a;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f8598b.f();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f8598b.f8586b;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f8598b.g();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f8598b.h();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f8598b.i(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f8598b.m(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f8598b.f8585a = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f8598b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z4) {
        this.f8598b.p(z4);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i3) {
        this.f8598b.l(i3);
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i3) {
        this.f8598b.n(i3);
    }
}
