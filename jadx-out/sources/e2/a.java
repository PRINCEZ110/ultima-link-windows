package e2;

import android.graphics.PointF;
import android.view.animation.BaseInterpolator;
import android.view.animation.Interpolator;
import com.airbnb.lottie.j;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f8398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f8400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Interpolator f8401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Interpolator f8402e;
    public final Interpolator f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f8403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Float f8404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f8405i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f8406j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8407k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8408l;
    public float m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f8409n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public PointF f8410o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public PointF f8411p;

    public a(j jVar, Object obj, Object obj2, BaseInterpolator baseInterpolator, float f, Float f3) {
        this.f8405i = -3987645.8f;
        this.f8406j = -3987645.8f;
        this.f8407k = 784923401;
        this.f8408l = 784923401;
        this.m = Float.MIN_VALUE;
        this.f8409n = Float.MIN_VALUE;
        this.f8410o = null;
        this.f8411p = null;
        this.f8398a = jVar;
        this.f8399b = obj;
        this.f8400c = obj2;
        this.f8401d = baseInterpolator;
        this.f8402e = null;
        this.f = null;
        this.f8403g = f;
        this.f8404h = f3;
    }

    public final float a() {
        j jVar = this.f8398a;
        if (jVar == null) {
            return 1.0f;
        }
        if (this.f8409n == Float.MIN_VALUE) {
            if (this.f8404h == null) {
                this.f8409n = 1.0f;
            } else {
                this.f8409n = ((this.f8404h.floatValue() - this.f8403g) / (jVar.f2995l - jVar.f2994k)) + b();
            }
        }
        return this.f8409n;
    }

    public final float b() {
        j jVar = this.f8398a;
        if (jVar == null) {
            return 0.0f;
        }
        if (this.m == Float.MIN_VALUE) {
            float f = jVar.f2994k;
            this.m = (this.f8403g - f) / (jVar.f2995l - f);
        }
        return this.m;
    }

    public final boolean c() {
        return this.f8401d == null && this.f8402e == null && this.f == null;
    }

    public final String toString() {
        return "Keyframe{startValue=" + this.f8399b + ", endValue=" + this.f8400c + ", startFrame=" + this.f8403g + ", endFrame=" + this.f8404h + ", interpolator=" + this.f8401d + '}';
    }

    public a(j jVar, Object obj, Object obj2, BaseInterpolator baseInterpolator, BaseInterpolator baseInterpolator2, float f) {
        this.f8405i = -3987645.8f;
        this.f8406j = -3987645.8f;
        this.f8407k = 784923401;
        this.f8408l = 784923401;
        this.m = Float.MIN_VALUE;
        this.f8409n = Float.MIN_VALUE;
        this.f8410o = null;
        this.f8411p = null;
        this.f8398a = jVar;
        this.f8399b = obj;
        this.f8400c = obj2;
        this.f8401d = null;
        this.f8402e = baseInterpolator;
        this.f = baseInterpolator2;
        this.f8403g = f;
        this.f8404h = null;
    }

    public a(j jVar, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f, Float f3) {
        this.f8405i = -3987645.8f;
        this.f8406j = -3987645.8f;
        this.f8407k = 784923401;
        this.f8408l = 784923401;
        this.m = Float.MIN_VALUE;
        this.f8409n = Float.MIN_VALUE;
        this.f8410o = null;
        this.f8411p = null;
        this.f8398a = jVar;
        this.f8399b = obj;
        this.f8400c = obj2;
        this.f8401d = interpolator;
        this.f8402e = interpolator2;
        this.f = interpolator3;
        this.f8403g = f;
        this.f8404h = f3;
    }

    public a(Object obj) {
        this.f8405i = -3987645.8f;
        this.f8406j = -3987645.8f;
        this.f8407k = 784923401;
        this.f8408l = 784923401;
        this.m = Float.MIN_VALUE;
        this.f8409n = Float.MIN_VALUE;
        this.f8410o = null;
        this.f8411p = null;
        this.f8398a = null;
        this.f8399b = obj;
        this.f8400c = obj;
        this.f8401d = null;
        this.f8402e = null;
        this.f = null;
        this.f8403g = Float.MIN_VALUE;
        this.f8404h = Float.valueOf(Float.MAX_VALUE);
    }

    public a(y1.c cVar, y1.c cVar2) {
        this.f8405i = -3987645.8f;
        this.f8406j = -3987645.8f;
        this.f8407k = 784923401;
        this.f8408l = 784923401;
        this.m = Float.MIN_VALUE;
        this.f8409n = Float.MIN_VALUE;
        this.f8410o = null;
        this.f8411p = null;
        this.f8398a = null;
        this.f8399b = cVar;
        this.f8400c = cVar2;
        this.f8401d = null;
        this.f8402e = null;
        this.f = null;
        this.f8403g = Float.MIN_VALUE;
        this.f8404h = Float.valueOf(Float.MAX_VALUE);
    }
}
