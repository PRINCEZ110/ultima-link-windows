package androidx.appcompat.app;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import n0.e2;
import n0.g2;

/* JADX INFO: loaded from: classes.dex */
public final class q0 implements j.w, com.google.android.material.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f400b;

    public /* synthetic */ q0(Object obj) {
        this.f400b = obj;
    }

    @Override // j.w
    public void a(j.k kVar, boolean z4) {
        androidx.appcompat.widget.m mVar;
        r0 r0Var = (r0) this.f400b;
        if (this.f399a) {
            return;
        }
        this.f399a = true;
        ActionMenuView actionMenuView = r0Var.f403a.f1022a.f693a;
        if (actionMenuView != null && (mVar = actionMenuView.f544t) != null) {
            mVar.d();
            androidx.appcompat.widget.g gVar = mVar.f873u;
            if (gVar != null && gVar.b()) {
                gVar.f8828i.dismiss();
            }
        }
        r0Var.f404b.onPanelClosed(108, kVar);
        this.f399a = false;
    }

    public boolean b() {
        return this.f399a;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0039  */
    public boolean c(CharSequence charSequence, int i3) {
        if (charSequence == null || i3 < 0 || charSequence.length() - i3 < 0) {
            throw new IllegalArgumentException();
        }
        l0.f fVar = (l0.f) this.f400b;
        if (fVar == null) {
            return b();
        }
        fVar.getClass();
        char c2 = 0;
        c2 = 2;
        for (int i6 = 0; i6 < i3 && c2 == 2; i6++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i6));
            q0 q0Var = l0.g.f8924a;
            if (directionality == 0) {
                c2 = 1;
                continue;
            } else if (directionality != 1 && directionality != 2) {
                switch (directionality) {
                    case 14:
                    case 15:
                        c2 = 1;
                        continue;
                    case 16:
                    case 17:
                        break;
                    default:
                        c2 = 2;
                        continue;
                }
            }
        }
        if (c2 == 0) {
            return true;
        }
        if (c2 != 1) {
            return b();
        }
        return false;
    }

    @Override // j.w
    public boolean e(j.k kVar) {
        ((r0) this.f400b).f404b.onMenuOpened(108, kVar);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007b  */
    @Override // com.google.android.material.internal.f0
    public g2 t(View view, g2 g2Var, com.google.android.material.internal.g0 g0Var) {
        boolean z4;
        e2 e2Var = g2Var.f9096a;
        e0.c cVarF = e2Var.f(7);
        e0.c cVarF2 = e2Var.f(32);
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f400b;
        int i3 = cVarF.f8374b;
        int i6 = cVarF.f8375c;
        int i7 = cVarF.f8373a;
        bottomSheetBehavior.f4093w = i3;
        boolean zL = com.google.android.material.internal.d0.l(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        boolean z6 = bottomSheetBehavior.f4085o;
        if (z6) {
            int iA = g2Var.a();
            bottomSheetBehavior.f4092v = iA;
            paddingBottom = iA + g0Var.f4512d;
        }
        if (bottomSheetBehavior.f4086p) {
            paddingLeft = (zL ? g0Var.f4511c : g0Var.f4509a) + i7;
        }
        if (bottomSheetBehavior.f4087q) {
            paddingRight = (zL ? g0Var.f4509a : g0Var.f4511c) + i6;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        boolean z7 = true;
        if (!bottomSheetBehavior.f4089s || marginLayoutParams.leftMargin == i7) {
            z4 = false;
        } else {
            marginLayoutParams.leftMargin = i7;
            z4 = true;
        }
        if (bottomSheetBehavior.f4090t && marginLayoutParams.rightMargin != i6) {
            marginLayoutParams.rightMargin = i6;
            z4 = true;
        }
        if (bottomSheetBehavior.f4091u) {
            int i8 = marginLayoutParams.topMargin;
            int i9 = cVarF.f8374b;
            if (i8 != i9) {
                marginLayoutParams.topMargin = i9;
            } else {
                z7 = z4;
            }
        } else {
            z7 = z4;
        }
        if (z7) {
            view.setLayoutParams(marginLayoutParams);
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        boolean z8 = this.f399a;
        if (z8) {
            bottomSheetBehavior.m = cVarF2.f8376d;
        }
        if (!z6 && !z8) {
            return g2Var;
        }
        bottomSheetBehavior.K();
        return g2Var;
    }

    public /* synthetic */ q0(Object obj, boolean z4) {
        this.f400b = obj;
        this.f399a = z4;
    }

    public q0(l0.f fVar, boolean z4) {
        this(fVar);
        this.f399a = z4;
    }
}
