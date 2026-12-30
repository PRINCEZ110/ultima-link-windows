package h4;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8580e;
    public final float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f8581g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f8582h;

    /* JADX WARN: Code duplicated, block: B:36:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b2  */
    public m(int i3, float f, float f3, float f7, int i6, float f8, int i7, float f9, int i8, float f10) {
        float fAbs;
        this.f8576a = i3;
        float fC = m2.a.c(f, f3, f7);
        this.f8577b = fC;
        this.f8578c = i6;
        this.f8580e = f8;
        this.f8579d = i7;
        this.f = f9;
        this.f8581g = i8;
        float f11 = i8;
        float f12 = i7;
        float f13 = i6;
        float f14 = f10 - ((fC * f13) + ((f8 * f12) + (f9 * f11)));
        if (i6 > 0 && f14 > 0.0f) {
            this.f8577b = Math.min(f14 / f13, f7 - fC) + fC;
        } else if (i6 > 0 && f14 < 0.0f) {
            this.f8577b = Math.max(f14 / f13, f3 - fC) + fC;
        }
        float f15 = this.f8577b;
        float f16 = f12 / 2.0f;
        float f17 = (f10 - ((f13 + f16) * (i6 > 0 ? f15 : 0.0f))) / (f16 + f11);
        this.f = f17;
        float f18 = (f15 + f17) / 2.0f;
        this.f8580e = f18;
        if (i7 > 0 && f17 != f9) {
            float f19 = (f9 - f17) * f11;
            float fMin = Math.min(Math.abs(f19), f18 * 0.1f * f12);
            if (f19 > 0.0f) {
                this.f8580e -= fMin / f12;
                this.f = (fMin / f11) + this.f;
            } else {
                this.f8580e = (fMin / f12) + this.f8580e;
                this.f -= fMin / f11;
            }
        }
        if (i8 > 0 && i6 > 0 && i7 > 0) {
            float f20 = this.f;
            float f21 = this.f8580e;
            if (f20 <= f21 || f21 <= this.f8577b) {
                fAbs = Float.MAX_VALUE;
            } else {
                fAbs = i3 * Math.abs(f9 - this.f);
            }
        } else if (i8 <= 0 || i6 <= 0 || this.f > this.f8577b) {
            fAbs = i3 * Math.abs(f9 - this.f);
        } else {
            fAbs = Float.MAX_VALUE;
        }
        this.f8582h = fAbs;
    }

    public final String toString() {
        return "Arrangement [priority=" + this.f8576a + ", smallCount=" + this.f8578c + ", smallSize=" + this.f8577b + ", mediumCount=" + this.f8579d + ", mediumSize=" + this.f8580e + ", largeCount=" + this.f8581g + ", largeSize=" + this.f + ", cost=" + this.f8582h + "]";
    }
}
