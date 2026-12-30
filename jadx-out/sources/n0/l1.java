package n0;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class l1 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s1 f9110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g2 f9111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g2 f9112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f9113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f9114e;

    public l1(s1 s1Var, g2 g2Var, g2 g2Var2, int i3, View view) {
        this.f9110a = s1Var;
        this.f9111b = g2Var;
        this.f9112c = g2Var2;
        this.f9113d = i3;
        this.f9114e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        s1 s1Var = this.f9110a;
        r1 r1Var = s1Var.f9136a;
        r1Var.d(animatedFraction);
        g2 g2Var = this.f9111b;
        e2 e2Var = g2Var.f9096a;
        float fB = r1Var.b();
        int i3 = Build.VERSION.SDK_INT;
        y1 x1Var = i3 >= 30 ? new x1(g2Var) : i3 >= 29 ? new w1(g2Var) : new u1(g2Var);
        for (int i6 = 1; i6 <= 256; i6 <<= 1) {
            if ((this.f9113d & i6) == 0) {
                x1Var.c(i6, e2Var.f(i6));
            } else {
                e0.c cVarF = e2Var.f(i6);
                e0.c cVarF2 = this.f9112c.f9096a.f(i6);
                float f = 1.0f - fB;
                x1Var.c(i6, g2.e(cVarF, (int) (((double) ((cVarF.f8373a - cVarF2.f8373a) * f)) + 0.5d), (int) (((double) ((cVarF.f8374b - cVarF2.f8374b) * f)) + 0.5d), (int) (((double) ((cVarF.f8375c - cVarF2.f8375c) * f)) + 0.5d), (int) (((double) ((cVarF.f8376d - cVarF2.f8376d) * f)) + 0.5d)));
            }
        }
        n1.g(this.f9114e, x1Var.b(), Collections.singletonList(s1Var));
    }
}
