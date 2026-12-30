package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class q0 extends g2 implements s0 {
    public CharSequence C;
    public n0 D;
    public final Rect E;
    public int F;
    public final /* synthetic */ AppCompatSpinner G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(AppCompatSpinner appCompatSpinner, Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3, 0);
        this.G = appCompatSpinner;
        this.E = new Rect();
        this.f788o = appCompatSpinner;
        this.f798y = true;
        this.f799z.setFocusable(true);
        this.f789p = new o0(0, this);
    }

    @Override // androidx.appcompat.widget.s0
    public final void h(CharSequence charSequence) {
        this.C = charSequence;
    }

    @Override // androidx.appcompat.widget.s0
    public final void k(int i3) {
        this.F = i3;
    }

    @Override // androidx.appcompat.widget.s0
    public final void n(int i3, int i6) {
        ViewTreeObserver viewTreeObserver;
        e0 e0Var = this.f799z;
        boolean zIsShowing = e0Var.isShowing();
        s();
        e0Var.setInputMethodMode(2);
        d();
        u1 u1Var = this.f778c;
        u1Var.setChoiceMode(1);
        k0.d(u1Var, i3);
        k0.c(u1Var, i6);
        AppCompatSpinner appCompatSpinner = this.G;
        int selectedItemPosition = appCompatSpinner.getSelectedItemPosition();
        u1 u1Var2 = this.f778c;
        if (e0Var.isShowing() && u1Var2 != null) {
            u1Var2.setListSelectionHidden(false);
            u1Var2.setSelection(selectedItemPosition);
            if (u1Var2.getChoiceMode() != 0) {
                u1Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = appCompatSpinner.getViewTreeObserver()) == null) {
            return;
        }
        t tVar = new t(2, this);
        viewTreeObserver.addOnGlobalLayoutListener(tVar);
        e0Var.setOnDismissListener(new p0(this, tVar));
    }

    @Override // androidx.appcompat.widget.s0
    public final CharSequence p() {
        return this.C;
    }

    @Override // androidx.appcompat.widget.g2, androidx.appcompat.widget.s0
    public final void q(ListAdapter listAdapter) {
        super.q(listAdapter);
        this.D = (n0) listAdapter;
    }

    public final void s() {
        int i3;
        AppCompatSpinner appCompatSpinner = this.G;
        Rect rect = appCompatSpinner.f602h;
        e0 e0Var = this.f799z;
        Drawable background = e0Var.getBackground();
        if (background != null) {
            background.getPadding(rect);
            i3 = g4.a(appCompatSpinner) ? rect.right : -rect.left;
        } else {
            i3 = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = appCompatSpinner.getPaddingLeft();
        int paddingRight = appCompatSpinner.getPaddingRight();
        int width = appCompatSpinner.getWidth();
        int i6 = appCompatSpinner.f601g;
        if (i6 == -2) {
            int iA = appCompatSpinner.a(this.D, e0Var.getBackground());
            int i7 = (appCompatSpinner.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (iA > i7) {
                iA = i7;
            }
            r(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i6 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i6);
        }
        this.f = g4.a(appCompatSpinner) ? (((width - paddingRight) - this.f780e) - this.F) + i3 : paddingLeft + this.F + i3;
    }
}
