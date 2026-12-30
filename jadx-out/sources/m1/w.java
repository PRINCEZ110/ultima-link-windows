package m1;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class w extends u3.f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static boolean f9034n = true;

    public float f0(View view) {
        if (f9034n) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f9034n = false;
            }
        }
        return view.getAlpha();
    }

    public void g0(View view, float f) {
        if (f9034n) {
            try {
                view.setTransitionAlpha(f);
                return;
            } catch (NoSuchMethodError unused) {
                f9034n = false;
            }
        }
        view.setAlpha(f);
    }
}
