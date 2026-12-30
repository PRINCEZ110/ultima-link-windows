package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: loaded from: classes.dex */
public class u1 extends n0.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RecyclerView f2297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t1 f2298e;

    public u1(RecyclerView recyclerView) {
        this.f2297d = recyclerView;
        t1 t1Var = this.f2298e;
        if (t1Var != null) {
            this.f2298e = t1Var;
        } else {
            this.f2298e = new t1(this);
        }
    }

    @Override // n0.c
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        super.c(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || this.f2297d.L()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().P(accessibilityEvent);
        }
    }

    @Override // n0.c
    public void d(View view, o0.h hVar) {
        this.f9077a.onInitializeAccessibilityNodeInfo(view, hVar.f9378a);
        RecyclerView recyclerView = this.f2297d;
        if (recyclerView.L() || recyclerView.getLayoutManager() == null) {
            return;
        }
        d1 layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f2114b;
        layoutManager.Q(recyclerView2.f2002b, recyclerView2.f2012g0, hVar);
    }

    @Override // n0.c
    public final boolean g(View view, int i3, Bundle bundle) {
        if (super.g(view, i3, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.f2297d;
        if (recyclerView.L() || recyclerView.getLayoutManager() == null) {
            return false;
        }
        d1 layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f2114b;
        return layoutManager.d0(recyclerView2.f2002b, recyclerView2.f2012g0, i3, bundle);
    }
}
