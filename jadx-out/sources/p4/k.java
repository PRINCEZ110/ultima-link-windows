package p4;

import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes.dex */
public final class k implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9848b;

    public /* synthetic */ k(int i3, Object obj) {
        this.f9847a = i3;
        this.f9848b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        switch (this.f9847a) {
            case 0:
                o oVar = (o) this.f9848b;
                float rotation = oVar.f9873v.getRotation();
                if (oVar.f9866o != rotation) {
                    oVar.f9866o = rotation;
                    oVar.q();
                }
                break;
            default:
                ((CoordinatorLayout) this.f9848b).u(0);
                break;
        }
        return true;
    }
}
