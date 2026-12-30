package w0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f10693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f10694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f10696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f10697e;
    public double f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f10698g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f10699h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f10700i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f10701j;

    public e() {
        this.f10693a = Math.sqrt(1500.0d);
        this.f10694b = 0.5d;
        this.f10695c = false;
        this.f10700i = Double.MAX_VALUE;
        this.f10701j = new c();
    }

    public final c a(double d3, double d7, long j2) {
        double dSin;
        double dCos;
        if (!this.f10695c) {
            if (this.f10700i == Double.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            double d8 = this.f10694b;
            if (d8 > 1.0d) {
                double d9 = this.f10693a;
                this.f = (Math.sqrt((d8 * d8) - 1.0d) * d9) + ((-d8) * d9);
                double d10 = this.f10694b;
                double d11 = this.f10693a;
                this.f10698g = ((-d10) * d11) - (Math.sqrt((d10 * d10) - 1.0d) * d11);
            } else if (d8 >= 0.0d && d8 < 1.0d) {
                this.f10699h = Math.sqrt(1.0d - (d8 * d8)) * this.f10693a;
            }
            this.f10695c = true;
        }
        double d12 = j2 / 1000.0d;
        double d13 = d3 - this.f10700i;
        double d14 = this.f10694b;
        if (d14 > 1.0d) {
            double d15 = this.f10698g;
            double d16 = ((d15 * d13) - d7) / (d15 - this.f);
            double d17 = d13 - d16;
            dSin = (Math.pow(2.718281828459045d, this.f * d12) * d16) + (Math.pow(2.718281828459045d, d15 * d12) * d17);
            double d18 = this.f10698g;
            double dPow = Math.pow(2.718281828459045d, d18 * d12) * d17 * d18;
            double d19 = this.f;
            dCos = (Math.pow(2.718281828459045d, d19 * d12) * d16 * d19) + dPow;
        } else if (d14 == 1.0d) {
            double d20 = this.f10693a;
            double d21 = (d20 * d13) + d7;
            double d22 = (d21 * d12) + d13;
            double dPow2 = Math.pow(2.718281828459045d, (-d20) * d12) * d22;
            double dPow3 = Math.pow(2.718281828459045d, (-this.f10693a) * d12) * d22;
            double d23 = -this.f10693a;
            dCos = (Math.pow(2.718281828459045d, d23 * d12) * d21) + (dPow3 * d23);
            dSin = dPow2;
        } else {
            double d24 = 1.0d / this.f10699h;
            double d25 = this.f10693a;
            double d26 = ((d14 * d25 * d13) + d7) * d24;
            dSin = ((Math.sin(this.f10699h * d12) * d26) + (Math.cos(this.f10699h * d12) * d13)) * Math.pow(2.718281828459045d, (-d14) * d25 * d12);
            double d27 = this.f10693a;
            double d28 = this.f10694b;
            double d29 = (-d27) * dSin * d28;
            double dPow4 = Math.pow(2.718281828459045d, (-d28) * d27 * d12);
            double d30 = this.f10699h;
            double dSin2 = Math.sin(d30 * d12) * (-d30) * d13;
            double d31 = this.f10699h;
            dCos = (((Math.cos(d31 * d12) * d26 * d31) + dSin2) * dPow4) + d29;
        }
        float f = (float) (dSin + this.f10700i);
        c cVar = this.f10701j;
        cVar.f10674a = f;
        cVar.f10675b = (float) dCos;
        return cVar;
    }

    public e(float f) {
        this.f10693a = Math.sqrt(1500.0d);
        this.f10694b = 0.5d;
        this.f10695c = false;
        this.f10701j = new c();
        this.f10700i = f;
    }
}
