package s;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends i0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9986g;

    @Override // s.i0
    public final boolean b(float f, long j2, View view, t tVar) {
        Method method;
        h0 h0Var;
        if (view instanceof MotionLayout) {
            float fA = a(f, j2, view, tVar);
            h0Var = this;
            ((MotionLayout) view).setProgress(fA);
        } else {
            if (this.f9986g) {
                return false;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f9986g = true;
                method = null;
            }
            if (method != null) {
                try {
                    float fA2 = a(f, j2, view, tVar);
                    h0Var = this;
                    try {
                        method.invoke(view, Float.valueOf(fA2));
                    } catch (IllegalAccessException e7) {
                        e = e7;
                        Log.e("SplineSet", "unable to setProgress", e);
                    } catch (InvocationTargetException e8) {
                        e = e8;
                        Log.e("SplineSet", "unable to setProgress", e);
                    }
                } catch (IllegalAccessException e9) {
                    e = e9;
                    h0Var = this;
                } catch (InvocationTargetException e10) {
                    e = e10;
                    h0Var = this;
                }
            } else {
                h0Var = this;
            }
        }
        return h0Var.f9992d;
    }
}
