package n0;

import android.view.View;
import android.view.WindowInsetsAnimation;

/* JADX INFO: loaded from: classes.dex */
public final class q1 extends r1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WindowInsetsAnimation f9128e;

    public q1(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.f9128e = windowInsetsAnimation;
    }

    public static e0.c e(WindowInsetsAnimation.Bounds bounds) {
        return e0.c.c(bounds.getUpperBound());
    }

    public static e0.c f(WindowInsetsAnimation.Bounds bounds) {
        return e0.c.c(bounds.getLowerBound());
    }

    public static void g(View view, h hVar) {
        view.setWindowInsetsAnimationCallback(new p1(hVar));
    }

    @Override // n0.r1
    public final long a() {
        return this.f9128e.getDurationMillis();
    }

    @Override // n0.r1
    public final float b() {
        return this.f9128e.getInterpolatedFraction();
    }

    @Override // n0.r1
    public final int c() {
        return this.f9128e.getTypeMask();
    }

    @Override // n0.r1
    public final void d(float f) {
        this.f9128e.setFraction(f);
    }
}
