package j;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class d0 extends k implements SubMenu {
    public final m A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final k f8724z;

    public d0(Context context, k kVar, m mVar) {
        super(context);
        this.f8724z = kVar;
        this.A = mVar;
    }

    @Override // j.k
    public final boolean d(m mVar) {
        return this.f8724z.d(mVar);
    }

    @Override // j.k
    public final boolean e(k kVar, MenuItem menuItem) {
        return super.e(kVar, menuItem) || this.f8724z.e(kVar, menuItem);
    }

    @Override // j.k
    public final boolean f(m mVar) {
        return this.f8724z.f(mVar);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // j.k
    public final String j() {
        m mVar = this.A;
        int i3 = mVar != null ? mVar.f8786a : 0;
        if (i3 == 0) {
            return null;
        }
        return a3.n.e(i3, "android:menu:actionviewstates:");
    }

    @Override // j.k
    public final k k() {
        return this.f8724z.k();
    }

    @Override // j.k
    public final boolean m() {
        return this.f8724z.m();
    }

    @Override // j.k
    public final boolean n() {
        return this.f8724z.n();
    }

    @Override // j.k
    public final boolean o() {
        return this.f8724z.o();
    }

    @Override // j.k, android.view.Menu
    public final void setGroupDividerEnabled(boolean z4) {
        this.f8724z.setGroupDividerEnabled(z4);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        w(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        w(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        w(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.A.setIcon(drawable);
        return this;
    }

    @Override // j.k, android.view.Menu
    public final void setQwertyMode(boolean z4) {
        this.f8724z.setQwertyMode(z4);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i3) {
        w(0, null, i3, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i3) {
        w(i3, null, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i3) {
        this.A.setIcon(i3);
        return this;
    }
}
