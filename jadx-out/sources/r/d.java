package r;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f9940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f9941e;
    public final double f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f9942g;

    public d(String str) {
        this.f9945a = str;
        int iIndexOf = str.indexOf(40);
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        this.f9940d = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
        int i3 = iIndexOf2 + 1;
        int iIndexOf3 = str.indexOf(44, i3);
        this.f9941e = Double.parseDouble(str.substring(i3, iIndexOf3).trim());
        int i6 = iIndexOf3 + 1;
        int iIndexOf4 = str.indexOf(44, i6);
        this.f = Double.parseDouble(str.substring(i6, iIndexOf4).trim());
        int i7 = iIndexOf4 + 1;
        this.f9942g = Double.parseDouble(str.substring(i7, str.indexOf(41, i7)).trim());
    }

    @Override // r.e
    public final double a(double d3) {
        if (d3 <= 0.0d) {
            return 0.0d;
        }
        if (d3 >= 1.0d) {
            return 1.0d;
        }
        double d7 = 0.5d;
        double d8 = 0.5d;
        while (d7 > 0.01d) {
            d7 *= 0.5d;
            d8 = d(d8) < d3 ? d8 + d7 : d8 - d7;
        }
        double d9 = d8 - d7;
        double d10 = d(d9);
        double d11 = d8 + d7;
        double d12 = d(d11);
        double dE = e(d9);
        return (((d3 - d10) * (e(d11) - dE)) / (d12 - d10)) + dE;
    }

    @Override // r.e
    public final double b(double d3) {
        double d7 = 0.5d;
        double d8 = 0.5d;
        while (d7 > 1.0E-4d) {
            d7 *= 0.5d;
            d8 = d(d8) < d3 ? d8 + d7 : d8 - d7;
        }
        double d9 = d8 - d7;
        double d10 = d8 + d7;
        return (e(d10) - e(d9)) / (d(d10) - d(d9));
    }

    public final double d(double d3) {
        double d7 = 1.0d - d3;
        double d8 = 3.0d * d7;
        double d9 = d7 * d8 * d3;
        double d10 = d8 * d3 * d3;
        return (this.f * d10) + (this.f9940d * d9) + (d3 * d3 * d3);
    }

    public final double e(double d3) {
        double d7 = 1.0d - d3;
        double d8 = 3.0d * d7;
        double d9 = d7 * d8 * d3;
        double d10 = d8 * d3 * d3;
        return (this.f9942g * d10) + (this.f9941e * d9) + (d3 * d3 * d3);
    }
}
