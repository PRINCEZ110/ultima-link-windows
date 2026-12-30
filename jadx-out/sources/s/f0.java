package s;

import android.util.SparseArray;
import android.view.View;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends i0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SparseArray f9978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SparseArray f9979h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float[] f9980i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float[] f9981j;

    @Override // s.i0
    public final boolean b(float f, long j2, View view, t tVar) {
        this.f9989a.y(f, this.f9980i);
        float[] fArr = this.f9980i;
        float f3 = fArr[fArr.length - 2];
        float f7 = fArr[fArr.length - 1];
        float f8 = (float) (((((j2 - this.f9993e) * 1.0E-9d) * ((double) f3)) + ((double) this.f)) % 1.0d);
        this.f = f8;
        this.f9993e = j2;
        float fSin = (float) Math.sin(f8 * 6.2831855f);
        this.f9992d = false;
        int i3 = 0;
        while (true) {
            float[] fArr2 = this.f9981j;
            if (i3 >= fArr2.length) {
                break;
            }
            boolean z4 = this.f9992d;
            float f9 = this.f9980i[i3];
            this.f9992d = z4 | (((double) f9) != 0.0d);
            fArr2[i3] = (f9 * fSin) + f7;
            i3++;
        }
        ((androidx.constraintlayout.widget.a) this.f9978g.valueAt(0)).g(view, this.f9981j);
        if (f3 != 0.0f) {
            this.f9992d = true;
        }
        return this.f9992d;
    }

    @Override // s.i0
    public final void c(int i3) {
        SparseArray sparseArray = this.f9978g;
        int size = sparseArray.size();
        int iD = ((androidx.constraintlayout.widget.a) sparseArray.valueAt(0)).d();
        double[] dArr = new double[size];
        int i6 = iD + 2;
        this.f9980i = new float[i6];
        this.f9981j = new float[iD];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i6);
        for (int i7 = 0; i7 < size; i7++) {
            int iKeyAt = sparseArray.keyAt(i7);
            androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) sparseArray.valueAt(i7);
            float[] fArr = (float[]) this.f9979h.valueAt(i7);
            dArr[i7] = ((double) iKeyAt) * 0.01d;
            aVar.c(this.f9980i);
            int i8 = 0;
            while (true) {
                float[] fArr2 = this.f9980i;
                if (i8 < fArr2.length) {
                    dArr2[i7][i8] = fArr2[i8];
                    i8++;
                }
            }
            double[] dArr3 = dArr2[i7];
            dArr3[iD] = fArr[0];
            dArr3[iD + 1] = fArr[1];
        }
        this.f9989a = u3.f.n(i3, dArr, dArr2);
    }
}
