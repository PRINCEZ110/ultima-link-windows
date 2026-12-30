package r;

/* JADX INFO: loaded from: classes.dex */
public final class c extends u3.f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public double f9938n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public double[] f9939o;

    @Override // u3.f
    public final void A(double d3, double[] dArr) {
        for (int i3 = 0; i3 < this.f9939o.length; i3++) {
            dArr[i3] = 0.0d;
        }
    }

    @Override // u3.f
    public final double[] C() {
        return new double[]{this.f9938n};
    }

    @Override // u3.f
    public final double w(double d3) {
        return this.f9939o[0];
    }

    @Override // u3.f
    public final void x(double d3, double[] dArr) {
        double[] dArr2 = this.f9939o;
        System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
    }

    @Override // u3.f
    public final void y(double d3, float[] fArr) {
        int i3 = 0;
        while (true) {
            double[] dArr = this.f9939o;
            if (i3 >= dArr.length) {
                return;
            }
            fArr[i3] = (float) dArr[i3];
            i3++;
        }
    }

    @Override // u3.f
    public final double z(double d3) {
        return 0.0d;
    }
}
