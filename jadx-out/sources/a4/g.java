package a4;

import a3.n;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f184a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TimeInterpolator f186c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f187d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f188e = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f185b = 150;

    public g(long j2) {
        this.f184a = j2;
    }

    public final void a(Animator animator) {
        animator.setStartDelay(this.f184a);
        animator.setDuration(this.f185b);
        animator.setInterpolator(b());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(this.f187d);
            valueAnimator.setRepeatMode(this.f188e);
        }
    }

    public final TimeInterpolator b() {
        TimeInterpolator timeInterpolator = this.f186c;
        return timeInterpolator != null ? timeInterpolator : a.f173b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f184a == gVar.f184a && this.f185b == gVar.f185b && this.f187d == gVar.f187d && this.f188e == gVar.f188e) {
            return b().getClass().equals(gVar.b().getClass());
        }
        return false;
    }

    public final int hashCode() {
        long j2 = this.f184a;
        long j5 = this.f185b;
        return ((((b().getClass().hashCode() + (((((int) (j2 ^ (j2 >>> 32))) * 31) + ((int) ((j5 >>> 32) ^ j5))) * 31)) * 31) + this.f187d) * 31) + this.f188e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n");
        sb.append(g.class.getName());
        sb.append('{');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" delay: ");
        sb.append(this.f184a);
        sb.append(" duration: ");
        sb.append(this.f185b);
        sb.append(" interpolator: ");
        sb.append(b().getClass());
        sb.append(" repeatCount: ");
        sb.append(this.f187d);
        sb.append(" repeatMode: ");
        return n.l(sb, this.f188e, "}\n");
    }
}
