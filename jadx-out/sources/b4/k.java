package b4;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends y.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f2670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2671b = 0;

    public k() {
    }

    @Override // y.b
    public boolean h(CoordinatorLayout coordinatorLayout, View view, int i3) {
        t(coordinatorLayout, view, i3);
        if (this.f2670a == null) {
            this.f2670a = new l(view);
        }
        l lVar = this.f2670a;
        View view2 = lVar.f2672a;
        lVar.f2673b = view2.getTop();
        lVar.f2674c = view2.getLeft();
        this.f2670a.a();
        int i6 = this.f2671b;
        if (i6 == 0) {
            return true;
        }
        this.f2670a.b(i6);
        this.f2671b = 0;
        return true;
    }

    public final int s() {
        l lVar = this.f2670a;
        if (lVar != null) {
            return lVar.f2675d;
        }
        return 0;
    }

    public void t(CoordinatorLayout coordinatorLayout, View view, int i3) {
        coordinatorLayout.v(view, i3);
    }

    public k(int i3) {
    }
}
