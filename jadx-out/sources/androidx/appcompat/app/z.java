package androidx.appcompat.app;

import android.content.Context;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class z implements Window.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Window.Callback f456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p0 f457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f460e;
    public final /* synthetic */ g0 f;

    public z(g0 g0Var, Window.Callback callback) {
        this.f = g0Var;
        if (callback == null) {
            throw new IllegalArgumentException("Window callback may not be null");
        }
        this.f456a = callback;
    }

    public final void a(Window.Callback callback) {
        try {
            this.f458c = true;
            callback.onContentChanged();
        } finally {
            this.f458c = false;
        }
    }

    public final boolean b(int i3, Menu menu) {
        return this.f456a.onMenuOpened(i3, menu);
    }

    public final void c(int i3, Menu menu) {
        this.f456a.onPanelClosed(i3, menu);
    }

    public final void d(List list, Menu menu, int i3) {
        i.m.a(this.f456a, list, menu, i3);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f456a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z4 = this.f459d;
        Window.Callback callback = this.f456a;
        if (z4) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        return this.f.w(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        if (!this.f456a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            g0 g0Var = this.f;
            g0Var.C();
            a aVar = g0Var.f327o;
            if (aVar == null || !aVar.i(keyCode, keyEvent)) {
                f0 f0Var = g0Var.M;
                if (f0Var == null || !g0Var.H(f0Var, keyEvent.getKeyCode(), keyEvent)) {
                    if (g0Var.M == null) {
                        f0 f0VarB = g0Var.B(0);
                        g0Var.I(f0VarB, keyEvent);
                        boolean zH = g0Var.H(f0VarB, keyEvent.getKeyCode(), keyEvent);
                        f0VarB.f307k = false;
                        if (zH) {
                        }
                    }
                    return false;
                }
                f0 f0Var2 = g0Var.M;
                if (f0Var2 != null) {
                    f0Var2.f308l = true;
                    return true;
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f456a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f456a.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f456a.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.f456a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.f456a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.f456a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.f458c) {
            this.f456a.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i3, Menu menu) {
        if (i3 != 0 || (menu instanceof j.k)) {
            return this.f456a.onCreatePanelMenu(i3, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i3) {
        p0 p0Var = this.f457b;
        if (p0Var != null) {
            View view = i3 == 0 ? new View(p0Var.f390a.f403a.f1022a.getContext()) : null;
            if (view != null) {
                return view;
            }
        }
        return this.f456a.onCreatePanelView(i3);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f456a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i3, MenuItem menuItem) {
        return this.f456a.onMenuItemSelected(i3, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i3, Menu menu) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        b(i3, menu);
        g0 g0Var = this.f;
        if (i3 == 108) {
            g0Var.C();
            a aVar = g0Var.f327o;
            if (aVar != null) {
                aVar.c(true);
            }
        } else {
            g0Var.getClass();
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i3, Menu menu) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        if (this.f460e) {
            this.f456a.onPanelClosed(i3, menu);
            return;
        }
        c(i3, menu);
        g0 g0Var = this.f;
        if (i3 == 108) {
            g0Var.C();
            a aVar = g0Var.f327o;
            if (aVar != null) {
                aVar.c(false);
                return;
            }
            return;
        }
        if (i3 == 0) {
            f0 f0VarB = g0Var.B(i3);
            if (f0VarB.m) {
                g0Var.u(f0VarB, false);
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z4) {
        i.n.a(this.f456a, z4);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i3, View view, Menu menu) {
        j.k kVar = menu instanceof j.k ? (j.k) menu : null;
        if (i3 == 0 && kVar == null) {
            return false;
        }
        if (kVar != null) {
            kVar.f8782x = true;
        }
        p0 p0Var = this.f457b;
        if (p0Var != null && i3 == 0) {
            r0 r0Var = p0Var.f390a;
            if (!r0Var.f406d) {
                r0Var.f403a.f1032l = true;
                r0Var.f406d = true;
            }
        }
        boolean zOnPreparePanel = this.f456a.onPreparePanel(i3, view, menu);
        if (kVar != null) {
            kVar.f8782x = false;
        }
        return zOnPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i3) {
        j.k kVar = this.f.B(0).f304h;
        if (kVar != null) {
            d(list, kVar, i3);
        } else {
            d(list, menu, i3);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return i.l.a(this.f456a, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f456a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z4) {
        this.f456a.onWindowFocusChanged(z4);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.f456a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i3) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        if (i3 != 0) {
            return i.l.b(this.f456a, callback, i3);
        }
        g0 g0Var = this.f;
        Context context = g0Var.f324k;
        androidx.emoji2.text.u uVar = new androidx.emoji2.text.u();
        uVar.f1626b = context;
        uVar.f1625a = callback;
        uVar.f1627c = new ArrayList();
        uVar.f1628d = new p.k();
        i.b bVarO = g0Var.o(uVar);
        if (bVarO != null) {
            return uVar.g(bVarO);
        }
        return null;
    }
}
