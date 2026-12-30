package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends androidx.emoji2.text.g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2230d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n0(d1 d1Var, int i3) {
        super(d1Var);
        this.f2230d = i3;
    }

    @Override // androidx.emoji2.text.g
    public final int b(View view) {
        int right;
        int i3;
        switch (this.f2230d) {
            case 0:
                e1 e1Var = (e1) view.getLayoutParams();
                ((d1) this.f1586b).getClass();
                right = view.getRight() + ((e1) view.getLayoutParams()).f2139b.right;
                i3 = ((ViewGroup.MarginLayoutParams) e1Var).rightMargin;
                break;
            default:
                e1 e1Var2 = (e1) view.getLayoutParams();
                ((d1) this.f1586b).getClass();
                right = view.getBottom() + ((e1) view.getLayoutParams()).f2139b.bottom;
                i3 = ((ViewGroup.MarginLayoutParams) e1Var2).bottomMargin;
                break;
        }
        return right + i3;
    }

    @Override // androidx.emoji2.text.g
    public final int c(View view) {
        int measuredWidth;
        int i3;
        switch (this.f2230d) {
            case 0:
                e1 e1Var = (e1) view.getLayoutParams();
                ((d1) this.f1586b).getClass();
                Rect rect = ((e1) view.getLayoutParams()).f2139b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) e1Var).leftMargin;
                i3 = ((ViewGroup.MarginLayoutParams) e1Var).rightMargin;
                break;
            default:
                e1 e1Var2 = (e1) view.getLayoutParams();
                ((d1) this.f1586b).getClass();
                Rect rect2 = ((e1) view.getLayoutParams()).f2139b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) e1Var2).topMargin;
                i3 = ((ViewGroup.MarginLayoutParams) e1Var2).bottomMargin;
                break;
        }
        return measuredWidth + i3;
    }

    @Override // androidx.emoji2.text.g
    public final int d(View view) {
        int measuredHeight;
        int i3;
        switch (this.f2230d) {
            case 0:
                e1 e1Var = (e1) view.getLayoutParams();
                ((d1) this.f1586b).getClass();
                Rect rect = ((e1) view.getLayoutParams()).f2139b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) e1Var).topMargin;
                i3 = ((ViewGroup.MarginLayoutParams) e1Var).bottomMargin;
                break;
            default:
                e1 e1Var2 = (e1) view.getLayoutParams();
                ((d1) this.f1586b).getClass();
                Rect rect2 = ((e1) view.getLayoutParams()).f2139b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) e1Var2).leftMargin;
                i3 = ((ViewGroup.MarginLayoutParams) e1Var2).rightMargin;
                break;
        }
        return measuredHeight + i3;
    }

    @Override // androidx.emoji2.text.g
    public final int e(View view) {
        int left;
        int i3;
        switch (this.f2230d) {
            case 0:
                e1 e1Var = (e1) view.getLayoutParams();
                ((d1) this.f1586b).getClass();
                left = view.getLeft() - ((e1) view.getLayoutParams()).f2139b.left;
                i3 = ((ViewGroup.MarginLayoutParams) e1Var).leftMargin;
                break;
            default:
                e1 e1Var2 = (e1) view.getLayoutParams();
                ((d1) this.f1586b).getClass();
                left = view.getTop() - ((e1) view.getLayoutParams()).f2139b.top;
                i3 = ((ViewGroup.MarginLayoutParams) e1Var2).topMargin;
                break;
        }
        return left - i3;
    }

    @Override // androidx.emoji2.text.g
    public final int f() {
        switch (this.f2230d) {
            case 0:
                return ((d1) this.f1586b).f2124n;
            default:
                return ((d1) this.f1586b).f2125o;
        }
    }

    @Override // androidx.emoji2.text.g
    public final int g() {
        int i3;
        int iC;
        switch (this.f2230d) {
            case 0:
                d1 d1Var = (d1) this.f1586b;
                i3 = d1Var.f2124n;
                iC = d1Var.C();
                break;
            default:
                d1 d1Var2 = (d1) this.f1586b;
                i3 = d1Var2.f2125o;
                iC = d1Var2.A();
                break;
        }
        return i3 - iC;
    }

    @Override // androidx.emoji2.text.g
    public final int h() {
        switch (this.f2230d) {
            case 0:
                return ((d1) this.f1586b).C();
            default:
                return ((d1) this.f1586b).A();
        }
    }

    @Override // androidx.emoji2.text.g
    public final int i() {
        switch (this.f2230d) {
            case 0:
                return ((d1) this.f1586b).f2123l;
            default:
                return ((d1) this.f1586b).m;
        }
    }

    @Override // androidx.emoji2.text.g
    public final int j() {
        switch (this.f2230d) {
            case 0:
                return ((d1) this.f1586b).m;
            default:
                return ((d1) this.f1586b).f2123l;
        }
    }

    @Override // androidx.emoji2.text.g
    public final int k() {
        switch (this.f2230d) {
            case 0:
                return ((d1) this.f1586b).B();
            default:
                return ((d1) this.f1586b).D();
        }
    }

    @Override // androidx.emoji2.text.g
    public final int l() {
        int iB;
        int iC;
        switch (this.f2230d) {
            case 0:
                d1 d1Var = (d1) this.f1586b;
                iB = d1Var.f2124n - d1Var.B();
                iC = d1Var.C();
                break;
            default:
                d1 d1Var2 = (d1) this.f1586b;
                iB = d1Var2.f2125o - d1Var2.D();
                iC = d1Var2.A();
                break;
        }
        return iB - iC;
    }

    @Override // androidx.emoji2.text.g
    public final int m(View view) {
        switch (this.f2230d) {
            case 0:
                d1 d1Var = (d1) this.f1586b;
                Rect rect = (Rect) this.f1587c;
                d1Var.H(view, rect);
                return rect.right;
            default:
                d1 d1Var2 = (d1) this.f1586b;
                Rect rect2 = (Rect) this.f1587c;
                d1Var2.H(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // androidx.emoji2.text.g
    public final int n(View view) {
        switch (this.f2230d) {
            case 0:
                d1 d1Var = (d1) this.f1586b;
                Rect rect = (Rect) this.f1587c;
                d1Var.H(view, rect);
                return rect.left;
            default:
                d1 d1Var2 = (d1) this.f1586b;
                Rect rect2 = (Rect) this.f1587c;
                d1Var2.H(view, rect2);
                return rect2.top;
        }
    }

    @Override // androidx.emoji2.text.g
    public final void o(int i3) {
        switch (this.f2230d) {
            case 0:
                ((d1) this.f1586b).L(i3);
                break;
            default:
                ((d1) this.f1586b).M(i3);
                break;
        }
    }
}
