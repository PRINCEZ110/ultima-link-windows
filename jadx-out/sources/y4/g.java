package y4;

/* JADX INFO: loaded from: classes.dex */
public final class g extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f10915c;

    public g(float f) {
        super(0);
        this.f10915c = f - 0.001f;
    }

    @Override // y4.f
    public final void l(float f, float f3, float f7, z zVar) {
        double d3 = this.f10915c;
        float fSqrt = (float) ((Math.sqrt(2.0d) * d3) / 2.0d);
        float fSqrt2 = (float) Math.sqrt(Math.pow(d3, 2.0d) - Math.pow(fSqrt, 2.0d));
        zVar.e(f3 - fSqrt, ((float) (-((Math.sqrt(2.0d) * d3) - d3))) + fSqrt2, 270.0f, 0.0f);
        zVar.d(f3, (float) (-((Math.sqrt(2.0d) * d3) - d3)));
        zVar.d(f3 + fSqrt, ((float) (-((Math.sqrt(2.0d) * d3) - d3))) + fSqrt2);
    }
}
