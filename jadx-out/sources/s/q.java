package s;

import androidx.constraintlayout.motion.widget.MotionLayout;

/* JADX INFO: loaded from: classes.dex */
public final class q extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f10033a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f10034b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MotionLayout f10036d;

    public q(MotionLayout motionLayout) {
        this.f10036d = motionLayout;
    }

    @Override // s.o
    public final float a() {
        return this.f10036d.f1068c;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        float f3 = this.f10033a;
        MotionLayout motionLayout = this.f10036d;
        if (f3 > 0.0f) {
            float f7 = this.f10035c;
            if (f3 / f7 < f) {
                f = f3 / f7;
            }
            motionLayout.f1068c = f3 - (f7 * f);
            return ((f3 * f) - (((f7 * f) * f) / 2.0f)) + this.f10034b;
        }
        float f8 = this.f10035c;
        if ((-f3) / f8 < f) {
            f = (-f3) / f8;
        }
        motionLayout.f1068c = (f8 * f) + f3;
        return (((f8 * f) * f) / 2.0f) + (f3 * f) + this.f10034b;
    }
}
