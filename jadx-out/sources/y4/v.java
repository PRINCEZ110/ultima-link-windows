package y4;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class v extends x {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final RectF f10997h = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f10998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f10999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f11000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f11001e;
    public float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11002g;

    public v(float f, float f3, float f7, float f8) {
        this.f10998b = f;
        this.f10999c = f3;
        this.f11000d = f7;
        this.f11001e = f8;
    }

    @Override // y4.x
    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f11005a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        float f = this.f11000d;
        float f3 = this.f11001e;
        RectF rectF = f10997h;
        rectF.set(this.f10998b, this.f10999c, f, f3);
        path.arcTo(rectF, this.f, this.f11002g, false);
        path.transform(matrix);
    }
}
