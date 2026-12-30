package j;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.e0;
import androidx.appcompat.widget.l2;
import androidx.appcompat.widget.u1;
import com.yscoco.kanha.R;
import java.util.WeakHashMap;
import n0.a1;
import n0.j0;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends s implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f8704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f8705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f8706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8707e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f8708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l2 f8709h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PopupWindow.OnDismissListener f8712k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f8713l;
    public View m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public w f8714n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ViewTreeObserver f8715o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f8716p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f8717q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f8718r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f8720t;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.appcompat.widget.t f8710i = new androidx.appcompat.widget.t(5, this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.material.search.b f8711j = new com.google.android.material.search.b(3, this);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8719s = 0;

    public c0(Context context, k kVar, View view, int i3, boolean z4) {
        this.f8704b = context;
        this.f8705c = kVar;
        this.f8707e = z4;
        this.f8706d = new h(kVar, LayoutInflater.from(context), z4, R.layout.abc_popup_menu_item_layout);
        this.f8708g = i3;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f8713l = view;
        this.f8709h = new l2(context, null, i3, 0);
        kVar.b(this, context);
    }

    @Override // j.x
    public final void a(k kVar, boolean z4) {
        if (kVar != this.f8705c) {
            return;
        }
        dismiss();
        w wVar = this.f8714n;
        if (wVar != null) {
            wVar.a(kVar, z4);
        }
    }

    @Override // j.b0
    public final boolean b() {
        return !this.f8716p && this.f8709h.f799z.isShowing();
    }

    @Override // j.b0
    public final void d() {
        View view;
        if (b()) {
            return;
        }
        if (this.f8716p || (view = this.f8713l) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.m = view;
        l2 l2Var = this.f8709h;
        e0 e0Var = l2Var.f799z;
        e0 e0Var2 = l2Var.f799z;
        e0Var.setOnDismissListener(this);
        l2Var.f789p = this;
        l2Var.f798y = true;
        e0Var2.setFocusable(true);
        View view2 = this.m;
        boolean z4 = this.f8715o == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f8715o = viewTreeObserver;
        if (z4) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f8710i);
        }
        view2.addOnAttachStateChangeListener(this.f8711j);
        l2Var.f788o = view2;
        l2Var.f786l = this.f8719s;
        boolean z6 = this.f8717q;
        Context context = this.f8704b;
        h hVar = this.f8706d;
        if (!z6) {
            this.f8718r = s.o(hVar, context, this.f);
            this.f8717q = true;
        }
        l2Var.r(this.f8718r);
        e0Var2.setInputMethodMode(2);
        Rect rect = this.f8819a;
        l2Var.f797x = rect != null ? new Rect(rect) : null;
        l2Var.d();
        u1 u1Var = l2Var.f778c;
        u1Var.setOnKeyListener(this);
        if (this.f8720t) {
            k kVar = this.f8705c;
            if (kVar.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) u1Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(kVar.m);
                }
                frameLayout.setEnabled(false);
                u1Var.addHeaderView(frameLayout, null, false);
            }
        }
        l2Var.q(hVar);
        l2Var.d();
    }

    @Override // j.b0
    public final void dismiss() {
        if (b()) {
            this.f8709h.dismiss();
        }
    }

    @Override // j.x
    public final void f(boolean z4) {
        this.f8717q = false;
        h hVar = this.f8706d;
        if (hVar != null) {
            hVar.notifyDataSetChanged();
        }
    }

    @Override // j.b0
    public final u1 g() {
        return this.f8709h.f778c;
    }

    @Override // j.x
    public final boolean i() {
        return false;
    }

    @Override // j.x
    public final Parcelable j() {
        return null;
    }

    @Override // j.x
    public final void l(w wVar) {
        this.f8714n = wVar;
    }

    @Override // j.x
    public final boolean m(d0 d0Var) {
        boolean z4;
        if (d0Var.hasVisibleItems()) {
            v vVar = new v(this.f8704b, d0Var, this.m, this.f8707e, this.f8708g, 0);
            w wVar = this.f8714n;
            vVar.f8827h = wVar;
            s sVar = vVar.f8828i;
            if (sVar != null) {
                sVar.l(wVar);
            }
            int size = d0Var.f.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    z4 = false;
                    break;
                }
                MenuItem item = d0Var.getItem(i3);
                if (item.isVisible() && item.getIcon() != null) {
                    z4 = true;
                    break;
                }
                i3++;
            }
            vVar.f8826g = z4;
            s sVar2 = vVar.f8828i;
            if (sVar2 != null) {
                sVar2.q(z4);
            }
            vVar.f8829j = this.f8712k;
            this.f8712k = null;
            this.f8705c.c(false);
            l2 l2Var = this.f8709h;
            int width = l2Var.f;
            int iO = l2Var.o();
            int i6 = this.f8719s;
            View view = this.f8713l;
            WeakHashMap weakHashMap = a1.f9068a;
            if ((Gravity.getAbsoluteGravity(i6, j0.d(view)) & 7) == 5) {
                width += this.f8713l.getWidth();
            }
            if (!vVar.b()) {
                if (vVar.f8825e != null) {
                    vVar.d(width, iO, true, true);
                }
            }
            w wVar2 = this.f8714n;
            if (wVar2 != null) {
                wVar2.e(d0Var);
            }
            return true;
        }
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f8716p = true;
        this.f8705c.c(true);
        ViewTreeObserver viewTreeObserver = this.f8715o;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f8715o = this.m.getViewTreeObserver();
            }
            this.f8715o.removeGlobalOnLayoutListener(this.f8710i);
            this.f8715o = null;
        }
        this.m.removeOnAttachStateChangeListener(this.f8711j);
        PopupWindow.OnDismissListener onDismissListener = this.f8712k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i3 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // j.s
    public final void p(View view) {
        this.f8713l = view;
    }

    @Override // j.s
    public final void q(boolean z4) {
        this.f8706d.f8757c = z4;
    }

    @Override // j.s
    public final void r(int i3) {
        this.f8719s = i3;
    }

    @Override // j.s
    public final void s(int i3) {
        this.f8709h.f = i3;
    }

    @Override // j.s
    public final void t(PopupWindow.OnDismissListener onDismissListener) {
        this.f8712k = onDismissListener;
    }

    @Override // j.s
    public final void u(boolean z4) {
        this.f8720t = z4;
    }

    @Override // j.s
    public final void v(int i3) {
        this.f8709h.j(i3);
    }

    @Override // j.x
    public final void e(Parcelable parcelable) {
    }

    @Override // j.s
    public final void n(k kVar) {
    }
}
