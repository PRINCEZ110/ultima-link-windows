package r;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final double[] f9918s = new double[91];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double[] f9919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f9920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f9921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f9922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f9923e;
    public double f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f9924g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f9925h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f9926i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public double f9927j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public double f9928k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public double f9929l;
    public double m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public double f9930n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public double f9931o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public double f9932p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f9933q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f9934r;

    public final double a() {
        double d3 = this.f9927j * this.f9932p;
        double dHypot = this.f9930n / Math.hypot(d3, (-this.f9928k) * this.f9931o);
        return this.f9933q ? (-d3) * dHypot : d3 * dHypot;
    }

    public final double b(double d3) {
        double d7 = (d3 - this.f9921c) * this.f9926i;
        double d8 = this.f9923e;
        return ((this.f - d8) * d7) + d8;
    }

    public final double c(double d3) {
        double d7 = (d3 - this.f9921c) * this.f9926i;
        double d8 = this.f9924g;
        return ((this.f9925h - d8) * d7) + d8;
    }

    public final void d(double d3) {
        double d7 = (this.f9933q ? this.f9922d - d3 : d3 - this.f9921c) * this.f9926i;
        double d8 = 0.0d;
        if (d7 > 0.0d) {
            d8 = 1.0d;
            if (d7 < 1.0d) {
                double[] dArr = this.f9919a;
                double length = d7 * ((double) (dArr.length - 1));
                int i3 = (int) length;
                double d9 = dArr[i3];
                d8 = ((dArr[i3 + 1] - d9) * (length - ((double) i3))) + d9;
            }
        }
        double d10 = d8 * 1.5707963267948966d;
        this.f9931o = Math.sin(d10);
        this.f9932p = Math.cos(d10);
    }
}
