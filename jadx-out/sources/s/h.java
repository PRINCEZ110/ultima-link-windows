package s;

import android.view.View;
import androidx.appcompat.app.u0;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.material.datepicker.c f9983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f9984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f9985c = new ArrayList();

    public final float a(float f) {
        com.google.android.material.datepicker.c cVar = this.f9983a;
        u3.f fVar = (u3.f) cVar.f;
        if (fVar != null) {
            fVar.x(f, (double[]) cVar.f4288g);
        } else {
            double[] dArr = (double[]) cVar.f4288g;
            dArr[0] = ((float[]) cVar.f4287e)[0];
            dArr[1] = ((float[]) cVar.f4284b)[0];
        }
        return (float) ((((u0) cVar.f4283a).F(f) * ((double[]) cVar.f4288g)[1]) + ((double[]) cVar.f4288g)[0]);
    }

    public final float b(float f) {
        double d3;
        com.google.android.material.datepicker.c cVar = this.f9983a;
        u0 u0Var = (u0) cVar.f4283a;
        u3.f fVar = (u3.f) cVar.f;
        if (fVar != null) {
            double d7 = f;
            fVar.A(d7, (double[]) cVar.f4289h);
            ((u3.f) cVar.f).x(d7, (double[]) cVar.f4288g);
        } else {
            double[] dArr = (double[]) cVar.f4289h;
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
        }
        double d8 = f;
        double dF = u0Var.F(d8);
        u0Var.getClass();
        double d9 = 0.0d;
        if (d8 <= 0.0d) {
            d3 = 1.0E-5d;
        } else {
            d3 = d8 >= 1.0d ? 0.999999d : d8;
        }
        int iBinarySearch = Arrays.binarySearch((double[]) u0Var.f423c, d3);
        if (iBinarySearch <= 0 && iBinarySearch != 0) {
            int i3 = -iBinarySearch;
            int i6 = i3 - 1;
            float[] fArr = (float[]) u0Var.f422b;
            float f3 = fArr[i6];
            int i7 = i3 - 2;
            float f7 = fArr[i7];
            double d10 = f3 - f7;
            double[] dArr2 = (double[]) u0Var.f423c;
            double d11 = dArr2[i6];
            double d12 = dArr2[i7];
            double d13 = d10 / (d11 - d12);
            d9 = (((double) f7) - (d13 * d12)) + (d3 * d13);
        }
        double dCos = Math.cos(u0Var.C(d8) * 6.283185307179586d);
        double[] dArr3 = (double[]) cVar.f4289h;
        return (float) ((dCos * d9 * 6.283185307179586d * ((double[]) cVar.f4288g)[1]) + (dF * dArr3[r6]) + dArr3[0]);
    }

    public abstract void c(View view, float f);

    public final String toString() {
        String str = this.f9984b;
        new DecimalFormat("##.##");
        Iterator it = this.f9985c.iterator();
        if (it.hasNext()) {
            throw a3.n.d(it);
        }
        return str;
    }
}
