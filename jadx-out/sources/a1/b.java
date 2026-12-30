package a1;

import a3.n;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f61a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f62b;

    public b(float[] fArr) {
        this.f61a = fArr;
        this.f62b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f61a;
        int iMin = Math.min((int) ((fArr.length - 1) * f), fArr.length - 2);
        float f3 = this.f62b;
        float f7 = (f - (iMin * f3)) / f3;
        float f8 = fArr[iMin];
        return n.a(fArr[iMin + 1], f8, f7, f8);
    }
}
