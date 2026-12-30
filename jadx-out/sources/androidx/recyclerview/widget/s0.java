package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f2287a;

    public /* synthetic */ s0(RecyclerView recyclerView) {
        this.f2287a = recyclerView;
    }

    public void a(a aVar) {
        int i3 = aVar.f2069a;
        RecyclerView recyclerView = this.f2287a;
        if (i3 == 1) {
            recyclerView.m.T(aVar.f2070b, aVar.f2072d);
            return;
        }
        if (i3 == 2) {
            recyclerView.m.W(aVar.f2070b, aVar.f2072d);
        } else if (i3 == 4) {
            recyclerView.m.X(aVar.f2070b, aVar.f2072d);
        } else {
            if (i3 != 8) {
                return;
            }
            recyclerView.m.V(aVar.f2070b, aVar.f2072d);
        }
    }

    public s1 b(int i3) {
        RecyclerView recyclerView = this.f2287a;
        int iE = recyclerView.f2008e.E();
        s1 s1Var = null;
        for (int i6 = 0; i6 < iE; i6++) {
            s1 s1VarJ = RecyclerView.J(recyclerView.f2008e.D(i6));
            if (s1VarJ != null && !s1VarJ.isRemoved() && s1VarJ.mPosition == i3) {
                if (!((ArrayList) recyclerView.f2008e.f424d).contains(s1VarJ.itemView)) {
                    s1Var = s1VarJ;
                    break;
                }
                s1Var = s1VarJ;
            }
        }
        if (s1Var != null) {
            if (!((ArrayList) recyclerView.f2008e.f424d).contains(s1Var.itemView)) {
                return s1Var;
            }
        }
        return null;
    }

    public void c(int i3, int i6, Object obj) {
        int i7;
        int i8;
        RecyclerView recyclerView = this.f2287a;
        int iE = recyclerView.f2008e.E();
        int i9 = i6 + i3;
        for (int i10 = 0; i10 < iE; i10++) {
            View viewD = recyclerView.f2008e.D(i10);
            s1 s1VarJ = RecyclerView.J(viewD);
            if (s1VarJ != null && !s1VarJ.shouldIgnore() && (i8 = s1VarJ.mPosition) >= i3 && i8 < i9) {
                s1VarJ.addFlags(2);
                s1VarJ.addChangePayload(obj);
                ((e1) viewD.getLayoutParams()).f2140c = true;
            }
        }
        j1 j1Var = recyclerView.f2002b;
        ArrayList arrayList = j1Var.f2202c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            s1 s1Var = (s1) arrayList.get(size);
            if (s1Var != null && (i7 = s1Var.mPosition) >= i3 && i7 < i9) {
                s1Var.addFlags(2);
                j1Var.e(size);
            }
        }
        recyclerView.f2019k0 = true;
    }

    public void d(int i3, int i6) {
        RecyclerView recyclerView = this.f2287a;
        int iE = recyclerView.f2008e.E();
        for (int i7 = 0; i7 < iE; i7++) {
            s1 s1VarJ = RecyclerView.J(recyclerView.f2008e.D(i7));
            if (s1VarJ != null && !s1VarJ.shouldIgnore() && s1VarJ.mPosition >= i3) {
                s1VarJ.offsetPosition(i6, false);
                recyclerView.f2012g0.f = true;
            }
        }
        ArrayList arrayList = recyclerView.f2002b.f2202c;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            s1 s1Var = (s1) arrayList.get(i8);
            if (s1Var != null && s1Var.mPosition >= i3) {
                s1Var.offsetPosition(i6, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.f2017j0 = true;
    }

    public void e(int i3, int i6) {
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        RecyclerView recyclerView = this.f2287a;
        int iE = recyclerView.f2008e.E();
        int i14 = -1;
        if (i3 < i6) {
            i8 = i3;
            i7 = i6;
            i9 = -1;
        } else {
            i7 = i3;
            i8 = i6;
            i9 = 1;
        }
        for (int i15 = 0; i15 < iE; i15++) {
            s1 s1VarJ = RecyclerView.J(recyclerView.f2008e.D(i15));
            if (s1VarJ != null && (i13 = s1VarJ.mPosition) >= i8 && i13 <= i7) {
                if (i13 == i3) {
                    s1VarJ.offsetPosition(i6 - i3, false);
                } else {
                    s1VarJ.offsetPosition(i9, false);
                }
                recyclerView.f2012g0.f = true;
            }
        }
        ArrayList arrayList = recyclerView.f2002b.f2202c;
        if (i3 < i6) {
            i11 = i3;
            i10 = i6;
        } else {
            i10 = i3;
            i11 = i6;
            i14 = 1;
        }
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            s1 s1Var = (s1) arrayList.get(i16);
            if (s1Var != null && (i12 = s1Var.mPosition) >= i11 && i12 <= i10) {
                if (i12 == i3) {
                    s1Var.offsetPosition(i6 - i3, false);
                } else {
                    s1Var.offsetPosition(i14, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.f2017j0 = true;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    public void f(s1 s1Var, y0 y0Var, y0 y0Var2) {
        boolean zG;
        RecyclerView recyclerView = this.f2287a;
        recyclerView.getClass();
        s1Var.setIsRecyclable(false);
        p pVar = (p) recyclerView.K;
        if (y0Var != null) {
            pVar.getClass();
            int i3 = y0Var.f2317a;
            int i6 = y0Var2.f2317a;
            if (i3 == i6 && y0Var.f2318b == y0Var2.f2318b) {
                pVar.l(s1Var);
                s1Var.itemView.setAlpha(0.0f);
                pVar.f2247i.add(s1Var);
                zG = true;
            } else {
                zG = pVar.g(s1Var, i3, y0Var.f2318b, i6, y0Var2.f2318b);
            }
        } else {
            pVar.l(s1Var);
            s1Var.itemView.setAlpha(0.0f);
            pVar.f2247i.add(s1Var);
            zG = true;
        }
        if (zG) {
            recyclerView.T();
        }
    }

    public void g(s1 s1Var, y0 y0Var, y0 y0Var2) {
        boolean zG;
        RecyclerView recyclerView = this.f2287a;
        recyclerView.f2002b.j(s1Var);
        recyclerView.f(s1Var);
        s1Var.setIsRecyclable(false);
        p pVar = (p) recyclerView.K;
        pVar.getClass();
        int i3 = y0Var.f2317a;
        int i6 = y0Var.f2318b;
        View view = s1Var.itemView;
        int left = y0Var2 == null ? view.getLeft() : y0Var2.f2317a;
        int top = y0Var2 == null ? view.getTop() : y0Var2.f2318b;
        if (s1Var.isRemoved() || (i3 == left && i6 == top)) {
            pVar.l(s1Var);
            pVar.f2246h.add(s1Var);
            zG = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            zG = pVar.g(s1Var, i3, i6, left, top);
        }
        if (zG) {
            recyclerView.T();
        }
    }

    public void h(int i3) {
        RecyclerView recyclerView = this.f2287a;
        View childAt = recyclerView.getChildAt(i3);
        if (childAt != null) {
            recyclerView.o(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i3);
    }
}
