package r;

import s.o;

/* JADX INFO: loaded from: classes.dex */
public final class g extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f9949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f9950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f9951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f9952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9953e;
    public float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9954g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9955h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9956i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9957j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f9958k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f9959l;
    public float m;

    @Override // s.o
    public final float a() {
        return this.f9958k ? -b(this.m) : b(this.m);
    }

    public final float b(float f) {
        float f3;
        float f7;
        float f8 = this.f9952d;
        if (f <= f8) {
            f3 = this.f9949a;
            f7 = this.f9950b;
        } else {
            int i3 = this.f9957j;
            if (i3 == 1) {
                return 0.0f;
            }
            f -= f8;
            f8 = this.f9953e;
            if (f >= f8) {
                if (i3 == 2) {
                    return this.f9955h;
                }
                float f9 = f - f8;
                float f10 = this.f;
                if (f9 >= f10) {
                    return this.f9956i;
                }
                float f11 = this.f9951c;
                return f11 - ((f9 * f11) / f10);
            }
            f3 = this.f9950b;
            f7 = this.f9951c;
        }
        return (((f7 - f3) * f) / f8) + f3;
    }

    public final void c(float f, float f3, float f7, float f8, float f9) {
        if (f == 0.0f) {
            f = 1.0E-4f;
        }
        this.f9949a = f;
        float f10 = f / f7;
        float f11 = (f10 * f) / 2.0f;
        if (f < 0.0f) {
            float fSqrt = (float) Math.sqrt((f3 - ((((-f) / f7) * f) / 2.0f)) * f7);
            if (fSqrt < f8) {
                this.f9957j = 2;
                this.f9949a = f;
                this.f9950b = fSqrt;
                this.f9951c = 0.0f;
                float f12 = (fSqrt - f) / f7;
                this.f9952d = f12;
                this.f9953e = fSqrt / f7;
                this.f9954g = ((f + fSqrt) * f12) / 2.0f;
                this.f9955h = f3;
                this.f9956i = f3;
                return;
            }
            this.f9957j = 3;
            this.f9949a = f;
            this.f9950b = f8;
            this.f9951c = f8;
            float f13 = (f8 - f) / f7;
            this.f9952d = f13;
            float f14 = f8 / f7;
            this.f = f14;
            float f15 = ((f + f8) * f13) / 2.0f;
            float f16 = (f14 * f8) / 2.0f;
            this.f9953e = ((f3 - f15) - f16) / f8;
            this.f9954g = f15;
            this.f9955h = f3 - f16;
            this.f9956i = f3;
            return;
        }
        if (f11 >= f3) {
            this.f9957j = 1;
            this.f9949a = f;
            this.f9950b = 0.0f;
            this.f9954g = f3;
            this.f9952d = (2.0f * f3) / f;
            return;
        }
        float f17 = f3 - f11;
        float f18 = f17 / f;
        if (f18 + f10 < f9) {
            this.f9957j = 2;
            this.f9949a = f;
            this.f9950b = f;
            this.f9951c = 0.0f;
            this.f9954g = f17;
            this.f9955h = f3;
            this.f9952d = f18;
            this.f9953e = f10;
            return;
        }
        float fSqrt2 = (float) Math.sqrt(((f * f) / 2.0f) + (f7 * f3));
        float f19 = (fSqrt2 - f) / f7;
        this.f9952d = f19;
        float f20 = fSqrt2 / f7;
        this.f9953e = f20;
        if (fSqrt2 < f8) {
            this.f9957j = 2;
            this.f9949a = f;
            this.f9950b = fSqrt2;
            this.f9951c = 0.0f;
            this.f9952d = f19;
            this.f9953e = f20;
            this.f9954g = ((f + fSqrt2) * f19) / 2.0f;
            this.f9955h = f3;
            return;
        }
        this.f9957j = 3;
        this.f9949a = f;
        this.f9950b = f8;
        this.f9951c = f8;
        float f21 = (f8 - f) / f7;
        this.f9952d = f21;
        float f22 = f8 / f7;
        this.f = f22;
        float f23 = ((f + f8) * f21) / 2.0f;
        float f24 = (f22 * f8) / 2.0f;
        this.f9953e = ((f3 - f23) - f24) / f8;
        this.f9954g = f23;
        this.f9955h = f3 - f24;
        this.f9956i = f3;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        float f3;
        float f7 = this.f9952d;
        if (f <= f7) {
            float f8 = this.f9949a;
            f3 = ((((this.f9950b - f8) * f) * f) / (f7 * 2.0f)) + (f8 * f);
        } else {
            int i3 = this.f9957j;
            if (i3 == 1) {
                f3 = this.f9954g;
            } else {
                float f9 = f - f7;
                float f10 = this.f9953e;
                if (f9 < f10) {
                    float f11 = this.f9954g;
                    float f12 = this.f9950b;
                    f3 = ((((this.f9951c - f12) * f9) * f9) / (f10 * 2.0f)) + (f12 * f9) + f11;
                } else if (i3 == 2) {
                    f3 = this.f9955h;
                } else {
                    float f13 = f9 - f10;
                    float f14 = this.f;
                    if (f13 < f14) {
                        float f15 = this.f9955h;
                        float f16 = this.f9951c * f13;
                        f3 = (f15 + f16) - ((f16 * f13) / (f14 * 2.0f));
                    } else {
                        f3 = this.f9956i;
                    }
                }
            }
        }
        this.m = f;
        return this.f9958k ? this.f9959l - f3 : this.f9959l + f3;
    }
}
