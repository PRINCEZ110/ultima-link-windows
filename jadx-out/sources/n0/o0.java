package n0;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import com.yscoco.kanha.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class o0 {
    public static void a(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    public static g2 b(View view, g2 g2Var, Rect rect) {
        WindowInsets windowInsetsG = g2Var.g();
        if (windowInsetsG != null) {
            return g2.h(view, view.computeSystemWindowInsets(windowInsetsG, rect));
        }
        rect.setEmpty();
        return g2Var;
    }

    public static boolean c(View view, float f, float f3, boolean z4) {
        return view.dispatchNestedFling(f, f3, z4);
    }

    public static boolean d(View view, float f, float f3) {
        return view.dispatchNestedPreFling(f, f3);
    }

    public static boolean e(View view, int i3, int i6, int[] iArr, int[] iArr2) {
        return view.dispatchNestedPreScroll(i3, i6, iArr, iArr2);
    }

    public static boolean f(View view, int i3, int i6, int i7, int i8, int[] iArr) {
        return view.dispatchNestedScroll(i3, i6, i7, i8, iArr);
    }

    public static ColorStateList g(View view) {
        return view.getBackgroundTintList();
    }

    public static PorterDuff.Mode h(View view) {
        return view.getBackgroundTintMode();
    }

    public static float i(View view) {
        return view.getElevation();
    }

    public static g2 j(View view) {
        y1 w1Var;
        if (t1.f9140d && view.isAttachedToWindow()) {
            try {
                Object obj = t1.f9137a.get(view.getRootView());
                if (obj != null) {
                    Rect rect = (Rect) t1.f9138b.get(obj);
                    Rect rect2 = (Rect) t1.f9139c.get(obj);
                    if (rect != null && rect2 != null) {
                        int i3 = Build.VERSION.SDK_INT;
                        if (i3 >= 30) {
                            w1Var = new x1();
                        } else {
                            w1Var = i3 >= 29 ? new w1() : new u1();
                        }
                        w1Var.e(e0.c.b(rect.left, rect.top, rect.right, rect.bottom));
                        w1Var.g(e0.c.b(rect2.left, rect2.top, rect2.right, rect2.bottom));
                        g2 g2VarB = w1Var.b();
                        g2VarB.f9096a.p(g2VarB);
                        g2VarB.f9096a.d(view.getRootView());
                        return g2VarB;
                    }
                }
            } catch (IllegalAccessException e7) {
                Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e7.getMessage(), e7);
            }
        }
        return null;
    }

    public static String k(View view) {
        return view.getTransitionName();
    }

    public static float l(View view) {
        return view.getTranslationZ();
    }

    public static float m(View view) {
        return view.getZ();
    }

    public static boolean n(View view) {
        return view.hasNestedScrollingParent();
    }

    public static boolean o(View view) {
        return view.isImportantForAccessibility();
    }

    public static boolean p(View view) {
        return view.isNestedScrollingEnabled();
    }

    public static void q(View view, ColorStateList colorStateList) {
        view.setBackgroundTintList(colorStateList);
    }

    public static void r(View view, PorterDuff.Mode mode) {
        view.setBackgroundTintMode(mode);
    }

    public static void s(View view, float f) {
        view.setElevation(f);
    }

    public static void t(View view, boolean z4) {
        view.setNestedScrollingEnabled(z4);
    }

    public static void u(View view, y yVar) {
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(R.id.tag_on_apply_window_listener, yVar);
        }
        if (yVar == null) {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
        } else {
            view.setOnApplyWindowInsetsListener(new n0(view, yVar));
        }
    }

    public static void v(View view, String str) {
        view.setTransitionName(str);
    }

    public static void w(View view, float f) {
        view.setTranslationZ(f);
    }

    public static void x(View view, float f) {
        view.setZ(f);
    }

    public static boolean y(View view, int i3) {
        return view.startNestedScroll(i3);
    }

    public static void z(View view) {
        view.stopNestedScroll();
    }
}
