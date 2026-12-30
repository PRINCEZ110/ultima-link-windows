package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d1 f2088b;

    public /* synthetic */ b1(d1 d1Var, int i3) {
        this.f2087a = i3;
        this.f2088b = d1Var;
    }

    public final int a(View view) {
        int right;
        int i3;
        switch (this.f2087a) {
            case 0:
                e1 e1Var = (e1) view.getLayoutParams();
                right = view.getRight() + ((e1) view.getLayoutParams()).f2139b.right;
                i3 = ((ViewGroup.MarginLayoutParams) e1Var).rightMargin;
                break;
            default:
                e1 e1Var2 = (e1) view.getLayoutParams();
                right = view.getBottom() + ((e1) view.getLayoutParams()).f2139b.bottom;
                i3 = ((ViewGroup.MarginLayoutParams) e1Var2).bottomMargin;
                break;
        }
        return right + i3;
    }

    public final int b(View view) {
        int left;
        int i3;
        switch (this.f2087a) {
            case 0:
                e1 e1Var = (e1) view.getLayoutParams();
                left = view.getLeft() - ((e1) view.getLayoutParams()).f2139b.left;
                i3 = ((ViewGroup.MarginLayoutParams) e1Var).leftMargin;
                break;
            default:
                e1 e1Var2 = (e1) view.getLayoutParams();
                left = view.getTop() - ((e1) view.getLayoutParams()).f2139b.top;
                i3 = ((ViewGroup.MarginLayoutParams) e1Var2).topMargin;
                break;
        }
        return left - i3;
    }

    public final int c() {
        int i3;
        int iC;
        switch (this.f2087a) {
            case 0:
                d1 d1Var = this.f2088b;
                i3 = d1Var.f2124n;
                iC = d1Var.C();
                break;
            default:
                d1 d1Var2 = this.f2088b;
                i3 = d1Var2.f2125o;
                iC = d1Var2.A();
                break;
        }
        return i3 - iC;
    }

    public final int d() {
        switch (this.f2087a) {
            case 0:
                return this.f2088b.B();
            default:
                return this.f2088b.D();
        }
    }
}
