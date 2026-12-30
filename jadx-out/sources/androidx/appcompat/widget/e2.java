package androidx.appcompat.widget;

import android.widget.AbsListView;

/* JADX INFO: loaded from: classes.dex */
public final class e2 implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g2 f765a;

    public e2(g2 g2Var) {
        this.f765a = g2Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i3, int i6, int i7) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i3) {
        g2 g2Var = this.f765a;
        c2 c2Var = g2Var.f791r;
        e0 e0Var = g2Var.f799z;
        if (i3 != 1 || e0Var.getInputMethodMode() == 2 || e0Var.getContentView() == null) {
            return;
        }
        g2Var.f795v.removeCallbacks(c2Var);
        c2Var.run();
    }
}
