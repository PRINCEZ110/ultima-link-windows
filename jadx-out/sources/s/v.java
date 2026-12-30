package s;

import androidx.constraintlayout.widget.ConstraintAttribute$AttributeType;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class v implements Comparable {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String[] f10057n = {"position", "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r.e f10058a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f10061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10062e;
    public float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f10063g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f10064h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10059b = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10065i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10066j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f10067k = new LinkedHashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public double[] f10068l = new double[18];
    public double[] m = new double[18];

    public static boolean b(float f, float f3) {
        if (Float.isNaN(f) || Float.isNaN(f3)) {
            return Float.isNaN(f) != Float.isNaN(f3);
        }
        return Math.abs(f - f3) > 1.0E-6f;
    }

    public static void d(float f, float f3, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f7 = 0.0f;
        float f8 = 0.0f;
        float f9 = 0.0f;
        float f10 = 0.0f;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            float f11 = (float) dArr[i3];
            double d3 = dArr2[i3];
            int i6 = iArr[i3];
            if (i6 == 1) {
                f7 = f11;
            } else if (i6 == 2) {
                f9 = f11;
            } else if (i6 == 3) {
                f8 = f11;
            } else if (i6 == 4) {
                f10 = f11;
            }
        }
        float f12 = f7 - ((0.0f * f8) / 2.0f);
        float f13 = f9 - ((0.0f * f10) / 2.0f);
        fArr[0] = (((f8 * 1.0f) + f12) * f) + ((1.0f - f) * f12) + 0.0f;
        fArr[1] = (((f10 * 1.0f) + f13) * f3) + ((1.0f - f3) * f13) + 0.0f;
    }

    public final void a(androidx.constraintlayout.widget.h hVar) {
        this.f10058a = r.e.c(hVar.f1313c.f1353c);
        androidx.constraintlayout.widget.j jVar = hVar.f1313c;
        this.f10066j = jVar.f1354d;
        this.f10065i = jVar.f1356g;
        this.f10059b = jVar.f1355e;
        float f = hVar.f1312b.f1361e;
        for (String str : hVar.f.keySet()) {
            androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) hVar.f.get(str);
            if (aVar.f1250b != ConstraintAttribute$AttributeType.f1234e) {
                this.f10067k.put(str, aVar);
            }
        }
    }

    public final void c(int[] iArr, double[] dArr, float[] fArr, int i3) {
        float f = this.f10062e;
        float f3 = this.f;
        float f7 = this.f10063g;
        float f8 = this.f10064h;
        for (int i6 = 0; i6 < iArr.length; i6++) {
            float f9 = (float) dArr[i6];
            int i7 = iArr[i6];
            if (i7 == 1) {
                f = f9;
            } else if (i7 == 2) {
                f3 = f9;
            } else if (i7 == 3) {
                f7 = f9;
            } else if (i7 == 4) {
                f8 = f9;
            }
        }
        fArr[i3] = (f7 / 2.0f) + f + 0.0f;
        fArr[i3 + 1] = (f8 / 2.0f) + f3 + 0.0f;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Float.compare(this.f10061d, ((v) obj).f10061d);
    }
}
