package v0;

import a3.l;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class d extends m2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f10629h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s0.d f10630i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final l f10631j = new l(17, this);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ DrawerLayout f10632k;

    public d(DrawerLayout drawerLayout, int i3) {
        this.f10632k = drawerLayout;
        this.f10629h = i3;
    }

    @Override // m2.a
    public final void F(int i3, int i6) {
        int i7 = i3 & 1;
        DrawerLayout drawerLayout = this.f10632k;
        View viewD = i7 == 1 ? drawerLayout.d(3) : drawerLayout.d(5);
        if (viewD == null || drawerLayout.f(viewD) != 0) {
            return;
        }
        this.f10630i.b(viewD, i6);
    }

    @Override // m2.a
    public final void G() {
        this.f10632k.postDelayed(this.f10631j, 160L);
    }

    @Override // m2.a
    public final void J(View view, int i3) {
        ((c) view.getLayoutParams()).f10627c = false;
        int i6 = this.f10629h == 3 ? 5 : 3;
        DrawerLayout drawerLayout = this.f10632k;
        View viewD = drawerLayout.d(i6);
        if (viewD != null) {
            drawerLayout.b(viewD);
        }
    }

    @Override // m2.a
    public final void K(int i3) {
        int i6;
        int size;
        int size2;
        View rootView;
        int size3;
        View view = this.f10630i.f10123t;
        DrawerLayout drawerLayout = this.f10632k;
        int i7 = drawerLayout.f1554g.f10106a;
        int i8 = drawerLayout.f1555h.f10106a;
        if (i7 == 1 || i8 == 1) {
            i6 = 1;
        } else {
            i6 = 2;
            if (i7 != 2 && i8 != 2) {
                i6 = 0;
            }
        }
        if (view != null && i3 == 0) {
            float f = ((c) view.getLayoutParams()).f10626b;
            if (f == 0.0f) {
                c cVar = (c) view.getLayoutParams();
                if ((cVar.f10628d & 1) == 1) {
                    cVar.f10628d = 0;
                    ArrayList arrayList = drawerLayout.f1565s;
                    if (arrayList != null && (size3 = arrayList.size() - 1) >= 0) {
                        drawerLayout.f1565s.get(size3).getClass();
                        throw new ClassCastException();
                    }
                    drawerLayout.p(view, false);
                    drawerLayout.o(view);
                    if (drawerLayout.hasWindowFocus() && (rootView = drawerLayout.getRootView()) != null) {
                        rootView.sendAccessibilityEvent(32);
                    }
                }
            } else if (f == 1.0f) {
                c cVar2 = (c) view.getLayoutParams();
                if ((cVar2.f10628d & 1) == 0) {
                    cVar2.f10628d = 1;
                    ArrayList arrayList2 = drawerLayout.f1565s;
                    if (arrayList2 != null && (size2 = arrayList2.size() - 1) >= 0) {
                        drawerLayout.f1565s.get(size2).getClass();
                        throw new ClassCastException();
                    }
                    drawerLayout.p(view, true);
                    drawerLayout.o(view);
                    if (drawerLayout.hasWindowFocus()) {
                        drawerLayout.sendAccessibilityEvent(32);
                    }
                }
            }
        }
        if (i6 != drawerLayout.f1558k) {
            drawerLayout.f1558k = i6;
            ArrayList arrayList3 = drawerLayout.f1565s;
            if (arrayList3 == null || (size = arrayList3.size() - 1) < 0) {
                return;
            }
            drawerLayout.f1565s.get(size).getClass();
            throw new ClassCastException();
        }
    }

    @Override // m2.a
    public final void L(View view, int i3, int i6) {
        int width = view.getWidth();
        DrawerLayout drawerLayout = this.f10632k;
        float width2 = (drawerLayout.a(view, 3) ? i3 + width : drawerLayout.getWidth() - i3) / width;
        drawerLayout.n(view, width2);
        view.setVisibility(width2 == 0.0f ? 4 : 0);
        drawerLayout.invalidate();
    }

    @Override // m2.a
    public final void M(View view, float f, float f3) {
        int i3;
        int[] iArr = DrawerLayout.C;
        float f7 = ((c) view.getLayoutParams()).f10626b;
        int width = view.getWidth();
        DrawerLayout drawerLayout = this.f10632k;
        if (drawerLayout.a(view, 3)) {
            i3 = (f > 0.0f || (f == 0.0f && f7 > 0.5f)) ? 0 : -width;
        } else {
            int width2 = drawerLayout.getWidth();
            if (f < 0.0f || (f == 0.0f && f7 > 0.5f)) {
                width2 -= width;
            }
            i3 = width2;
        }
        this.f10630i.q(i3, view.getTop());
        drawerLayout.invalidate();
    }

    @Override // m2.a
    public final boolean Q(View view, int i3) {
        if (!DrawerLayout.k(view)) {
            return false;
        }
        int i6 = this.f10629h;
        DrawerLayout drawerLayout = this.f10632k;
        return drawerLayout.a(view, i6) && drawerLayout.f(view) == 0;
    }

    @Override // m2.a
    public final int e(View view, int i3) {
        DrawerLayout drawerLayout = this.f10632k;
        if (drawerLayout.a(view, 3)) {
            return Math.max(-view.getWidth(), Math.min(i3, 0));
        }
        int width = drawerLayout.getWidth();
        return Math.max(width - view.getWidth(), Math.min(i3, width));
    }

    @Override // m2.a
    public final int f(View view, int i3) {
        return view.getTop();
    }

    @Override // m2.a
    public final int y(View view) {
        if (DrawerLayout.k(view)) {
            return view.getWidth();
        }
        return 0;
    }
}
