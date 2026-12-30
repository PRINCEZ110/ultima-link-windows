package androidx.appcompat.app;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;
import n0.a1;

/* JADX INFO: loaded from: classes.dex */
public final class v0 extends u3.f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f425n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ x0 f426o;

    public /* synthetic */ v0(x0 x0Var, int i3) {
        this.f425n = i3;
        this.f426o = x0Var;
    }

    @Override // n0.i1
    public final void a() {
        View view;
        int i3 = this.f425n;
        x0 x0Var = this.f426o;
        switch (i3) {
            case 0:
                if (x0Var.f446o && (view = x0Var.f439g) != null) {
                    view.setTranslationY(0.0f);
                    x0Var.f437d.setTranslationY(0.0f);
                }
                x0Var.f437d.setVisibility(8);
                x0Var.f437d.setTransitioning(false);
                x0Var.f450s = null;
                a0.u uVar = x0Var.f443k;
                if (uVar != null) {
                    uVar.e(x0Var.f442j);
                    x0Var.f442j = null;
                    x0Var.f443k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = x0Var.f436c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = a1.f9068a;
                    n0.m0.c(actionBarOverlayLayout);
                }
                break;
            default:
                x0Var.f450s = null;
                x0Var.f437d.requestLayout();
                break;
        }
    }
}
