package m1;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class y extends x {
    @Override // m1.x, u3.f
    public final void U(View view, int i3) {
        view.setTransitionVisibility(i3);
    }

    @Override // m1.w
    public final float f0(View view) {
        return view.getTransitionAlpha();
    }

    @Override // m1.w
    public final void g0(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // m1.x
    public final void h0(View view, int i3, int i6, int i7, int i8) {
        view.setLeftTopRightBottom(i3, i6, i7, i8);
    }

    @Override // m1.x
    public final void i0(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // m1.x
    public final void j0(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
