package s;

import android.util.SparseArray;
import android.view.View;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends d0 {
    public SparseArray f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f9969g;

    @Override // s.d0
    public final void b(int i3, float f) {
        throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
    }

    @Override // s.d0
    public final void c(View view, float f) {
        this.f9971a.y(f, this.f9969g);
        ((androidx.constraintlayout.widget.a) this.f.valueAt(0)).g(view, this.f9969g);
    }

    @Override // s.d0
    public final void d(int i3) {
        SparseArray sparseArray = this.f;
        int size = sparseArray.size();
        int iD = ((androidx.constraintlayout.widget.a) sparseArray.valueAt(0)).d();
        double[] dArr = new double[size];
        this.f9969g = new float[iD];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iD);
        for (int i6 = 0; i6 < size; i6++) {
            int iKeyAt = sparseArray.keyAt(i6);
            androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) sparseArray.valueAt(i6);
            dArr[i6] = ((double) iKeyAt) * 0.01d;
            aVar.c(this.f9969g);
            int i7 = 0;
            while (true) {
                float[] fArr = this.f9969g;
                if (i7 < fArr.length) {
                    dArr2[i6][i7] = fArr[i7];
                    i7++;
                }
            }
        }
        this.f9971a = u3.f.n(i3, dArr, dArr2);
    }
}
