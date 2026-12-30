package n0;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class m1 implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f9115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g2 f9116b;

    public m1(View view, h hVar) {
        g2 g2VarB;
        this.f9115a = hVar;
        WeakHashMap weakHashMap = a1.f9068a;
        g2 g2VarA = p0.a(view);
        if (g2VarA != null) {
            int i3 = Build.VERSION.SDK_INT;
            g2VarB = (i3 >= 30 ? new x1(g2VarA) : i3 >= 29 ? new w1(g2VarA) : new u1(g2VarA)).b();
        } else {
            g2VarB = null;
        }
        this.f9116b = g2VarB;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        if (!view.isLaidOut()) {
            this.f9116b = g2.h(view, windowInsets);
            return n1.i(view, windowInsets);
        }
        g2 g2VarH = g2.h(view, windowInsets);
        e2 e2Var = g2VarH.f9096a;
        if (this.f9116b == null) {
            WeakHashMap weakHashMap = a1.f9068a;
            this.f9116b = p0.a(view);
        }
        if (this.f9116b == null) {
            this.f9116b = g2VarH;
            return n1.i(view, windowInsets);
        }
        h hVarJ = n1.j(view);
        if (hVarJ != null && Objects.equals((WindowInsets) hVarJ.f9098b, windowInsets)) {
            return n1.i(view, windowInsets);
        }
        g2 g2Var = this.f9116b;
        int i3 = 0;
        for (int i6 = 1; i6 <= 256; i6 <<= 1) {
            if (!e2Var.f(i6).equals(g2Var.f9096a.f(i6))) {
                i3 |= i6;
            }
        }
        if (i3 == 0) {
            return n1.i(view, windowInsets);
        }
        g2 g2Var2 = this.f9116b;
        s1 s1Var = new s1(i3, new DecelerateInterpolator(), 160L);
        s1Var.f9136a.d(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(s1Var.f9136a.a());
        e0.c cVarF = e2Var.f(i3);
        e0.c cVarF2 = g2Var2.f9096a.f(i3);
        int iMin = Math.min(cVarF.f8373a, cVarF2.f8373a);
        int i7 = cVarF.f8374b;
        int i8 = cVarF2.f8374b;
        int iMin2 = Math.min(i7, i8);
        int i9 = cVarF.f8375c;
        int i10 = cVarF2.f8375c;
        int iMin3 = Math.min(i9, i10);
        int i11 = cVarF.f8376d;
        int i12 = cVarF2.f8376d;
        int i13 = i3;
        a0.u uVar = new a0.u(22, e0.c.b(iMin, iMin2, iMin3, Math.min(i11, i12)), e0.c.b(Math.max(cVarF.f8373a, cVarF2.f8373a), Math.max(i7, i8), Math.max(i9, i10), Math.max(i11, i12)), false);
        n1.f(view, windowInsets, false);
        duration.addUpdateListener(new l1(s1Var, g2VarH, g2Var2, i13, view));
        duration.addListener(new f5.c(3, s1Var, view));
        b0.a(view, new a3.b0(view, s1Var, uVar, duration));
        this.f9116b = g2VarH;
        return n1.i(view, windowInsets);
    }
}
