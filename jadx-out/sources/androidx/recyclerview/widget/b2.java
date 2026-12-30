package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2089a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2090b = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2091c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2092d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2093e;
    public final /* synthetic */ StaggeredGridLayoutManager f;

    public b2(StaggeredGridLayoutManager staggeredGridLayoutManager, int i3) {
        this.f = staggeredGridLayoutManager;
        this.f2093e = i3;
    }

    public final void a() {
        ArrayList arrayList = this.f2089a;
        View view = (View) arrayList.get(arrayList.size() - 1);
        x1 x1Var = (x1) view.getLayoutParams();
        this.f2091c = this.f.f2047r.b(view);
        x1Var.getClass();
    }

    public final void b() {
        this.f2089a.clear();
        this.f2090b = Integer.MIN_VALUE;
        this.f2091c = Integer.MIN_VALUE;
        this.f2092d = 0;
    }

    public final int c() {
        boolean z4 = this.f.f2052w;
        ArrayList arrayList = this.f2089a;
        return z4 ? e(arrayList.size() - 1, -1) : e(0, arrayList.size());
    }

    public final int d() {
        boolean z4 = this.f.f2052w;
        ArrayList arrayList = this.f2089a;
        return z4 ? e(0, arrayList.size()) : e(arrayList.size() - 1, -1);
    }

    public final int e(int i3, int i6) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f;
        int iK = staggeredGridLayoutManager.f2047r.k();
        int iG = staggeredGridLayoutManager.f2047r.g();
        int i7 = i6 > i3 ? 1 : -1;
        while (i3 != i6) {
            View view = (View) this.f2089a.get(i3);
            int iE = staggeredGridLayoutManager.f2047r.e(view);
            int iB = staggeredGridLayoutManager.f2047r.b(view);
            boolean z4 = iE <= iG;
            boolean z6 = iB >= iK;
            if (z4 && z6 && (iE < iK || iB > iG)) {
                return d1.E(view);
            }
            i3 += i7;
        }
        return -1;
    }

    public final int f(int i3) {
        int i6 = this.f2091c;
        if (i6 != Integer.MIN_VALUE) {
            return i6;
        }
        if (this.f2089a.size() == 0) {
            return i3;
        }
        a();
        return this.f2091c;
    }

    public final View g(int i3, int i6) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f;
        ArrayList arrayList = this.f2089a;
        View view = null;
        if (i6 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.f2052w && d1.E(view2) >= i3) || ((!staggeredGridLayoutManager.f2052w && d1.E(view2) <= i3) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
            return view;
        }
        int size2 = arrayList.size();
        int i7 = 0;
        while (i7 < size2) {
            View view3 = (View) arrayList.get(i7);
            if ((staggeredGridLayoutManager.f2052w && d1.E(view3) <= i3) || ((!staggeredGridLayoutManager.f2052w && d1.E(view3) >= i3) || !view3.hasFocusable())) {
                break;
            }
            i7++;
            view = view3;
        }
        return view;
    }

    public final int h(int i3) {
        int i6 = this.f2090b;
        if (i6 != Integer.MIN_VALUE) {
            return i6;
        }
        ArrayList arrayList = this.f2089a;
        if (arrayList.size() == 0) {
            return i3;
        }
        View view = (View) arrayList.get(0);
        x1 x1Var = (x1) view.getLayoutParams();
        this.f2090b = this.f.f2047r.e(view);
        x1Var.getClass();
        return this.f2090b;
    }
}
