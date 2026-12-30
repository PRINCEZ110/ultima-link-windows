package p4;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* JADX INFO: loaded from: classes.dex */
public final class i implements TypeEvaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f9835a = new float[9];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f9836b = new float[9];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f9837c = new Matrix();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f9838d;

    public i(o oVar) {
        this.f9838d = oVar;
    }

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        this.f9838d.f9867p = f;
        float[] fArr = this.f9835a;
        ((Matrix) obj).getValues(fArr);
        float[] fArr2 = this.f9836b;
        ((Matrix) obj2).getValues(fArr2);
        for (int i3 = 0; i3 < 9; i3++) {
            float f3 = fArr2[i3];
            float f7 = fArr[i3];
            fArr2[i3] = a3.n.a(f3, f7, f, f7);
        }
        Matrix matrix = this.f9837c;
        matrix.setValues(fArr2);
        return matrix;
    }
}
