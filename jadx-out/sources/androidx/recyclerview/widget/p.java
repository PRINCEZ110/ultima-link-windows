package androidx.recyclerview.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class p extends z0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static TimeInterpolator f2244s;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2245g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f2246h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f2247i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f2248j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f2249k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f2250l;
    public ArrayList m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList f2251n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList f2252o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList f2253p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList f2254q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList f2255r;

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((s1) arrayList.get(size)).itemView.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.z0
    public final boolean a(s1 s1Var, s1 s1Var2, y0 y0Var, y0 y0Var2) {
        int i3;
        int i6;
        int i7 = y0Var.f2317a;
        int i8 = y0Var.f2318b;
        if (s1Var2.shouldIgnore()) {
            int i9 = y0Var.f2317a;
            i6 = y0Var.f2318b;
            i3 = i9;
        } else {
            i3 = y0Var2.f2317a;
            i6 = y0Var2.f2318b;
        }
        if (s1Var == s1Var2) {
            return g(s1Var, i7, i8, i3, i6);
        }
        float translationX = s1Var.itemView.getTranslationX();
        float translationY = s1Var.itemView.getTranslationY();
        float alpha = s1Var.itemView.getAlpha();
        l(s1Var);
        s1Var.itemView.setTranslationX(translationX);
        s1Var.itemView.setTranslationY(translationY);
        s1Var.itemView.setAlpha(alpha);
        l(s1Var2);
        s1Var2.itemView.setTranslationX(-((int) ((i3 - i7) - translationX)));
        s1Var2.itemView.setTranslationY(-((int) ((i6 - i8) - translationY)));
        s1Var2.itemView.setAlpha(0.0f);
        ArrayList arrayList = this.f2249k;
        n nVar = new n();
        nVar.f2225a = s1Var;
        nVar.f2226b = s1Var2;
        nVar.f2227c = i7;
        nVar.f2228d = i8;
        nVar.f2229e = i3;
        nVar.f = i6;
        arrayList.add(nVar);
        return true;
    }

    @Override // androidx.recyclerview.widget.z0
    public final void d(s1 s1Var) {
        ArrayList arrayList = this.f2250l;
        ArrayList arrayList2 = this.m;
        ArrayList arrayList3 = this.f2251n;
        View view = s1Var.itemView;
        view.animate().cancel();
        ArrayList arrayList4 = this.f2248j;
        int size = arrayList4.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((o) arrayList4.get(size)).f2237a == s1Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(s1Var);
                arrayList4.remove(size);
            }
        }
        j(this.f2249k, s1Var);
        if (this.f2246h.remove(s1Var)) {
            view.setAlpha(1.0f);
            c(s1Var);
        }
        if (this.f2247i.remove(s1Var)) {
            view.setAlpha(1.0f);
            c(s1Var);
        }
        for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList5 = (ArrayList) arrayList3.get(size2);
            j(arrayList5, s1Var);
            if (arrayList5.isEmpty()) {
                arrayList3.remove(size2);
            }
        }
        for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList6 = (ArrayList) arrayList2.get(size3);
            for (int size4 = arrayList6.size() - 1; size4 >= 0; size4--) {
                if (((o) arrayList6.get(size4)).f2237a == s1Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(s1Var);
                    arrayList6.remove(size4);
                    if (!arrayList6.isEmpty()) {
                        break;
                    }
                    arrayList2.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList.get(size5);
            if (arrayList7.remove(s1Var)) {
                view.setAlpha(1.0f);
                c(s1Var);
                if (arrayList7.isEmpty()) {
                    arrayList.remove(size5);
                }
            }
        }
        this.f2254q.remove(s1Var);
        this.f2252o.remove(s1Var);
        this.f2255r.remove(s1Var);
        this.f2253p.remove(s1Var);
        i();
    }

    @Override // androidx.recyclerview.widget.z0
    public final void e() {
        ArrayList arrayList = this.f2251n;
        ArrayList arrayList2 = this.f2250l;
        ArrayList arrayList3 = this.m;
        ArrayList arrayList4 = this.f2249k;
        ArrayList arrayList5 = this.f2247i;
        ArrayList arrayList6 = this.f2246h;
        ArrayList arrayList7 = this.f2248j;
        int size = arrayList7.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            o oVar = (o) arrayList7.get(size);
            View view = oVar.f2237a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(oVar.f2237a);
            arrayList7.remove(size);
        }
        for (int size2 = arrayList6.size() - 1; size2 >= 0; size2--) {
            c((s1) arrayList6.get(size2));
            arrayList6.remove(size2);
        }
        int size3 = arrayList5.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            s1 s1Var = (s1) arrayList5.get(size3);
            s1Var.itemView.setAlpha(1.0f);
            c(s1Var);
            arrayList5.remove(size3);
        }
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            n nVar = (n) arrayList4.get(size4);
            s1 s1Var2 = nVar.f2225a;
            if (s1Var2 != null) {
                k(nVar, s1Var2);
            }
            s1 s1Var3 = nVar.f2226b;
            if (s1Var3 != null) {
                k(nVar, s1Var3);
            }
        }
        arrayList4.clear();
        if (f()) {
            for (int size5 = arrayList3.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList8 = (ArrayList) arrayList3.get(size5);
                for (int size6 = arrayList8.size() - 1; size6 >= 0; size6--) {
                    o oVar2 = (o) arrayList8.get(size6);
                    View view2 = oVar2.f2237a.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(oVar2.f2237a);
                    arrayList8.remove(size6);
                    if (arrayList8.isEmpty()) {
                        arrayList3.remove(arrayList8);
                    }
                }
            }
            for (int size7 = arrayList2.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList9 = (ArrayList) arrayList2.get(size7);
                for (int size8 = arrayList9.size() - 1; size8 >= 0; size8--) {
                    s1 s1Var4 = (s1) arrayList9.get(size8);
                    s1Var4.itemView.setAlpha(1.0f);
                    c(s1Var4);
                    arrayList9.remove(size8);
                    if (arrayList9.isEmpty()) {
                        arrayList2.remove(arrayList9);
                    }
                }
            }
            for (int size9 = arrayList.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    n nVar2 = (n) arrayList10.get(size10);
                    s1 s1Var5 = nVar2.f2225a;
                    if (s1Var5 != null) {
                        k(nVar2, s1Var5);
                    }
                    s1 s1Var6 = nVar2.f2226b;
                    if (s1Var6 != null) {
                        k(nVar2, s1Var6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList.remove(arrayList10);
                    }
                }
            }
            h(this.f2254q);
            h(this.f2253p);
            h(this.f2252o);
            h(this.f2255r);
            ArrayList arrayList11 = this.f2344b;
            if (arrayList11.size() > 0) {
                arrayList11.get(0).getClass();
                throw new ClassCastException();
            }
            arrayList11.clear();
        }
    }

    @Override // androidx.recyclerview.widget.z0
    public final boolean f() {
        return (this.f2247i.isEmpty() && this.f2249k.isEmpty() && this.f2248j.isEmpty() && this.f2246h.isEmpty() && this.f2253p.isEmpty() && this.f2254q.isEmpty() && this.f2252o.isEmpty() && this.f2255r.isEmpty() && this.m.isEmpty() && this.f2250l.isEmpty() && this.f2251n.isEmpty()) ? false : true;
    }

    public final boolean g(s1 s1Var, int i3, int i6, int i7, int i8) {
        View view = s1Var.itemView;
        int translationX = i3 + ((int) view.getTranslationX());
        int translationY = i6 + ((int) s1Var.itemView.getTranslationY());
        l(s1Var);
        int i9 = i7 - translationX;
        int i10 = i8 - translationY;
        if (i9 == 0 && i10 == 0) {
            c(s1Var);
            return false;
        }
        if (i9 != 0) {
            view.setTranslationX(-i9);
        }
        if (i10 != 0) {
            view.setTranslationY(-i10);
        }
        ArrayList arrayList = this.f2248j;
        o oVar = new o();
        oVar.f2237a = s1Var;
        oVar.f2238b = translationX;
        oVar.f2239c = translationY;
        oVar.f2240d = i7;
        oVar.f2241e = i8;
        arrayList.add(oVar);
        return true;
    }

    public final void i() {
        if (f()) {
            return;
        }
        ArrayList arrayList = this.f2344b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
    }

    public final void j(ArrayList arrayList, s1 s1Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            n nVar = (n) arrayList.get(size);
            if (k(nVar, s1Var) && nVar.f2225a == null && nVar.f2226b == null) {
                arrayList.remove(nVar);
            }
        }
    }

    public final boolean k(n nVar, s1 s1Var) {
        if (nVar.f2226b == s1Var) {
            nVar.f2226b = null;
        } else {
            if (nVar.f2225a != s1Var) {
                return false;
            }
            nVar.f2225a = null;
        }
        s1Var.itemView.setAlpha(1.0f);
        s1Var.itemView.setTranslationX(0.0f);
        s1Var.itemView.setTranslationY(0.0f);
        c(s1Var);
        return true;
    }

    public final void l(s1 s1Var) {
        if (f2244s == null) {
            f2244s = new ValueAnimator().getInterpolator();
        }
        s1Var.itemView.animate().setInterpolator(f2244s);
        d(s1Var);
    }
}
