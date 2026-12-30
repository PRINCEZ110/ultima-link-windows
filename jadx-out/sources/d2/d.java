package d2;

import android.animation.Animator;
import android.graphics.PointF;
import android.view.Choreographer;
import com.airbnb.lottie.j;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d extends a implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f8326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8327e;
    public long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f8328g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f8329h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8330i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f8331j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f8332k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public j f8333l;
    public boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f8334n;

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        Iterator it = this.f8322b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        a(g());
        h(true);
    }

    public final float d() {
        j jVar = this.f8333l;
        if (jVar == null) {
            return 0.0f;
        }
        float f = this.f8329h;
        float f3 = jVar.f2994k;
        return (f - f3) / (jVar.f2995l - f3);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j2) {
        boolean z4 = false;
        if (this.m) {
            h(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        j jVar = this.f8333l;
        if (jVar == null || !this.m) {
            return;
        }
        long j5 = this.f;
        float fAbs = (j5 != 0 ? j2 - j5 : 0L) / ((1.0E9f / jVar.m) / Math.abs(this.f8326d));
        float f = this.f8328g;
        if (g()) {
            fAbs = -fAbs;
        }
        float f3 = f + fAbs;
        float f7 = f();
        float fE = e();
        PointF pointF = f.f8336a;
        if (f3 >= f7 && f3 <= fE) {
            z4 = true;
        }
        float f8 = this.f8328g;
        float fB = f.b(f3, f(), e());
        this.f8328g = fB;
        if (this.f8334n) {
            fB = (float) Math.floor(fB);
        }
        this.f8329h = fB;
        this.f = j2;
        if (!this.f8334n || this.f8328g != f8) {
            c();
        }
        if (!z4) {
            if (getRepeatCount() == -1 || this.f8330i < getRepeatCount()) {
                Iterator it = this.f8322b.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationRepeat(this);
                }
                this.f8330i++;
                if (getRepeatMode() == 2) {
                    this.f8327e = !this.f8327e;
                    this.f8326d = -this.f8326d;
                } else {
                    float fE2 = g() ? e() : f();
                    this.f8328g = fE2;
                    this.f8329h = fE2;
                }
                this.f = j2;
            } else {
                float f9 = this.f8326d < 0.0f ? f() : e();
                this.f8328g = f9;
                this.f8329h = f9;
                h(true);
                a(g());
            }
        }
        if (this.f8333l != null) {
            float f10 = this.f8329h;
            if (f10 < this.f8331j || f10 > this.f8332k) {
                throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f8331j), Float.valueOf(this.f8332k), Float.valueOf(this.f8329h)));
            }
        }
        u3.f.m();
    }

    public final float e() {
        j jVar = this.f8333l;
        if (jVar == null) {
            return 0.0f;
        }
        float f = this.f8332k;
        return f == 2.1474836E9f ? jVar.f2995l : f;
    }

    public final float f() {
        j jVar = this.f8333l;
        if (jVar == null) {
            return 0.0f;
        }
        float f = this.f8331j;
        return f == -2.1474836E9f ? jVar.f2994k : f;
    }

    public final boolean g() {
        return this.f8326d < 0.0f;
    }

    @Override // android.animation.ValueAnimator
    public final float getAnimatedFraction() {
        float f;
        float fE;
        float f3;
        if (this.f8333l == null) {
            return 0.0f;
        }
        if (g()) {
            f = e() - this.f8329h;
            fE = e();
            f3 = f();
        } else {
            f = this.f8329h - f();
            fE = e();
            f3 = f();
        }
        return f / (fE - f3);
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        return Float.valueOf(d());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getDuration() {
        j jVar = this.f8333l;
        if (jVar == null) {
            return 0L;
        }
        return (long) jVar.b();
    }

    public final void h(boolean z4) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z4) {
            this.m = false;
        }
    }

    public final void i(float f) {
        if (this.f8328g == f) {
            return;
        }
        float fB = f.b(f, f(), e());
        this.f8328g = fB;
        if (this.f8334n) {
            fB = (float) Math.floor(fB);
        }
        this.f8329h = fB;
        this.f = 0L;
        c();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.m;
    }

    public final void j(float f, float f3) {
        if (f > f3) {
            throw new IllegalArgumentException("minFrame (" + f + ") must be <= maxFrame (" + f3 + ")");
        }
        j jVar = this.f8333l;
        float f7 = jVar == null ? -3.4028235E38f : jVar.f2994k;
        float f8 = jVar == null ? Float.MAX_VALUE : jVar.f2995l;
        float fB = f.b(f, f7, f8);
        float fB2 = f.b(f3, f7, f8);
        if (fB == this.f8331j && fB2 == this.f8332k) {
            return;
        }
        this.f8331j = fB;
        this.f8332k = fB2;
        i((int) f.b(this.f8329h, fB, fB2));
    }

    @Override // android.animation.ValueAnimator
    public final void setRepeatMode(int i3) {
        super.setRepeatMode(i3);
        if (i3 == 2 || !this.f8327e) {
            return;
        }
        this.f8327e = false;
        this.f8326d = -this.f8326d;
    }
}
