package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class l1 extends v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2219b;

    public /* synthetic */ l1(int i3, Object obj) {
        this.f2218a = i3;
        this.f2219b = obj;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void a() {
        switch (this.f2218a) {
            case 0:
                RecyclerView recyclerView = (RecyclerView) this.f2219b;
                recyclerView.i(null);
                recyclerView.f2012g0.f = true;
                recyclerView.V(true);
                if (!recyclerView.f2006d.h()) {
                    recyclerView.requestLayout();
                }
                break;
            default:
                ((androidx.viewpager2.adapter.d) this.f2219b).b(true);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final void b(int i3, int i6, Object obj) {
        switch (this.f2218a) {
            case 0:
                RecyclerView recyclerView = (RecyclerView) this.f2219b;
                recyclerView.i(null);
                b bVar = recyclerView.f2006d;
                ArrayList arrayList = (ArrayList) bVar.f2079c;
                if (i6 >= 1) {
                    arrayList.add(bVar.i(obj, 4, i3, i6));
                    bVar.f2077a |= 4;
                    if (arrayList.size() == 1) {
                        f();
                    }
                    break;
                }
                break;
            default:
                a();
                break;
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final void c(int i3, int i6) {
        switch (this.f2218a) {
            case 0:
                RecyclerView recyclerView = (RecyclerView) this.f2219b;
                recyclerView.i(null);
                b bVar = recyclerView.f2006d;
                ArrayList arrayList = (ArrayList) bVar.f2079c;
                if (i6 >= 1) {
                    arrayList.add(bVar.i(null, 1, i3, i6));
                    bVar.f2077a |= 1;
                    if (arrayList.size() == 1) {
                        f();
                    }
                    break;
                }
                break;
            default:
                a();
                break;
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final void d(int i3, int i6) {
        switch (this.f2218a) {
            case 0:
                RecyclerView recyclerView = (RecyclerView) this.f2219b;
                recyclerView.i(null);
                b bVar = recyclerView.f2006d;
                ArrayList arrayList = (ArrayList) bVar.f2079c;
                if (i3 != i6) {
                    arrayList.add(bVar.i(null, 8, i3, i6));
                    bVar.f2077a |= 8;
                    if (arrayList.size() == 1) {
                        f();
                    }
                    break;
                }
                break;
            default:
                a();
                break;
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final void e(int i3, int i6) {
        switch (this.f2218a) {
            case 0:
                RecyclerView recyclerView = (RecyclerView) this.f2219b;
                recyclerView.i(null);
                b bVar = recyclerView.f2006d;
                ArrayList arrayList = (ArrayList) bVar.f2079c;
                if (i6 >= 1) {
                    arrayList.add(bVar.i(null, 2, i3, i6));
                    bVar.f2077a |= 2;
                    if (arrayList.size() == 1) {
                        f();
                    }
                    break;
                }
                break;
            default:
                a();
                break;
        }
    }

    public void f() {
        int[] iArr = RecyclerView.f1997w0;
        RecyclerView recyclerView = (RecyclerView) this.f2219b;
        if (!recyclerView.f2031r || !recyclerView.f2029q) {
            recyclerView.f2042y = true;
            recyclerView.requestLayout();
        } else {
            q0 q0Var = recyclerView.f2013h;
            WeakHashMap weakHashMap = n0.a1.f9068a;
            n0.i0.m(recyclerView, q0Var);
        }
    }
}
