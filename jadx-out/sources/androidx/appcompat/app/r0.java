package androidx.appcompat.app;

import android.content.Context;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.t3;
import androidx.appcompat.widget.z3;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n0.a1;

/* JADX INFO: loaded from: classes.dex */
public final class r0 extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z3 f403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Window.Callback f404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p0 f405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f407e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f408g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a3.l f409h = new a3.l(4, this);

    public r0(Toolbar toolbar, CharSequence charSequence, z zVar) {
        p0 p0Var = new p0(this);
        z3 z3Var = new z3(toolbar, false);
        this.f403a = z3Var;
        zVar.getClass();
        this.f404b = zVar;
        z3Var.f1031k = zVar;
        toolbar.setOnMenuItemClickListener(p0Var);
        if (!z3Var.f1027g) {
            z3Var.f1028h = charSequence;
            if ((z3Var.f1023b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (z3Var.f1027g) {
                    a1.q(toolbar.getRootView(), charSequence);
                }
            }
        }
        this.f405c = new p0(this);
    }

    @Override // androidx.appcompat.app.a
    public final boolean a() {
        androidx.appcompat.widget.m mVar;
        ActionMenuView actionMenuView = this.f403a.f1022a.f693a;
        return (actionMenuView == null || (mVar = actionMenuView.f544t) == null || !mVar.d()) ? false : true;
    }

    @Override // androidx.appcompat.app.a
    public final boolean b() {
        j.m mVar;
        t3 t3Var = this.f403a.f1022a.M;
        if (t3Var == null || (mVar = t3Var.f949b) == null) {
            return false;
        }
        if (t3Var == null) {
            mVar = null;
        }
        if (mVar == null) {
            return true;
        }
        mVar.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public final void c(boolean z4) {
        if (z4 == this.f) {
            return;
        }
        this.f = z4;
        ArrayList arrayList = this.f408g;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // androidx.appcompat.app.a
    public final int d() {
        return this.f403a.f1023b;
    }

    @Override // androidx.appcompat.app.a
    public final Context e() {
        return this.f403a.f1022a.getContext();
    }

    @Override // androidx.appcompat.app.a
    public final boolean f() {
        z3 z3Var = this.f403a;
        Toolbar toolbar = z3Var.f1022a;
        a3.l lVar = this.f409h;
        toolbar.removeCallbacks(lVar);
        Toolbar toolbar2 = z3Var.f1022a;
        WeakHashMap weakHashMap = a1.f9068a;
        n0.i0.m(toolbar2, lVar);
        return true;
    }

    @Override // androidx.appcompat.app.a
    public final void h() {
        this.f403a.f1022a.removeCallbacks(this.f409h);
    }

    @Override // androidx.appcompat.app.a
    public final boolean i(int i3, KeyEvent keyEvent) {
        Menu menuP = p();
        if (menuP == null) {
            return false;
        }
        menuP.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return menuP.performShortcut(i3, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public final boolean j(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            k();
        }
        return true;
    }

    @Override // androidx.appcompat.app.a
    public final boolean k() {
        return this.f403a.f1022a.v();
    }

    @Override // androidx.appcompat.app.a
    public final void l(boolean z4) {
    }

    @Override // androidx.appcompat.app.a
    public final void m(boolean z4) {
    }

    @Override // androidx.appcompat.app.a
    public final void n(CharSequence charSequence) {
        z3 z3Var = this.f403a;
        if (z3Var.f1027g) {
            return;
        }
        Toolbar toolbar = z3Var.f1022a;
        z3Var.f1028h = charSequence;
        if ((z3Var.f1023b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (z3Var.f1027g) {
                a1.q(toolbar.getRootView(), charSequence);
            }
        }
    }

    public final Menu p() {
        boolean z4 = this.f407e;
        z3 z3Var = this.f403a;
        if (!z4) {
            q0 q0Var = new q0(this);
            a2.b bVar = new a2.b(3, this);
            Toolbar toolbar = z3Var.f1022a;
            toolbar.N = q0Var;
            toolbar.O = bVar;
            ActionMenuView actionMenuView = toolbar.f693a;
            if (actionMenuView != null) {
                actionMenuView.f545u = q0Var;
                actionMenuView.f546v = bVar;
            }
            this.f407e = true;
        }
        return z3Var.f1022a.getMenu();
    }

    @Override // androidx.appcompat.app.a
    public final void g() {
    }
}
