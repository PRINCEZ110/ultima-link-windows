package n0;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f9133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Interpolator f9134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9135d;

    public r1(int i3, Interpolator interpolator, long j2) {
        this.f9132a = i3;
        this.f9134c = interpolator;
        this.f9135d = j2;
    }

    public long a() {
        return this.f9135d;
    }

    public float b() {
        Interpolator interpolator = this.f9134c;
        return interpolator != null ? interpolator.getInterpolation(this.f9133b) : this.f9133b;
    }

    public int c() {
        return this.f9132a;
    }

    public void d(float f) {
        this.f9133b = f;
    }
}
