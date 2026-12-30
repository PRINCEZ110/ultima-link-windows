package m1;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class x extends w {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static boolean f9035o = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f9036p = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static boolean f9037q = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean f9038r = true;

    @Override // u3.f
    public void U(View view, int i3) {
        if (Build.VERSION.SDK_INT == 28) {
            super.U(view, i3);
        } else if (f9038r) {
            try {
                view.setTransitionVisibility(i3);
            } catch (NoSuchMethodError unused) {
                f9038r = false;
            }
        }
    }

    public void h0(View view, int i3, int i6, int i7, int i8) {
        if (f9037q) {
            try {
                view.setLeftTopRightBottom(i3, i6, i7, i8);
            } catch (NoSuchMethodError unused) {
                f9037q = false;
            }
        }
    }

    public void i0(View view, Matrix matrix) {
        if (f9035o) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f9035o = false;
            }
        }
    }

    public void j0(View view, Matrix matrix) {
        if (f9036p) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f9036p = false;
            }
        }
    }
}
