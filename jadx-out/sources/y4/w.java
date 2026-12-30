package y4;

import android.graphics.Matrix;
import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public final class w extends x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f11003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f11004c;

    @Override // y4.x
    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f11005a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.lineTo(this.f11003b, this.f11004c);
        path.transform(matrix);
    }
}
