package n0;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import com.yscoco.kanha.R;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class n1 extends r1 {
    public static void e(View view) {
        h hVarJ = j(view);
        if (hVarJ != null) {
            ((View) hVarJ.f9101e).setTranslationY(0.0f);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                e(viewGroup.getChildAt(i3));
            }
        }
    }

    public static void f(View view, WindowInsets windowInsets, boolean z4) {
        h hVarJ = j(view);
        if (hVarJ != null) {
            hVarJ.f9098b = windowInsets;
            if (!z4) {
                View view2 = (View) hVarJ.f9101e;
                int[] iArr = (int[]) hVarJ.f;
                view2.getLocationOnScreen(iArr);
                z4 = true;
                hVarJ.f9099c = iArr[1];
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                f(viewGroup.getChildAt(i3), windowInsets, z4);
            }
        }
    }

    public static void g(View view, g2 g2Var, List list) {
        h hVarJ = j(view);
        if (hVarJ != null) {
            hVarJ.g(g2Var, list);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                g(viewGroup.getChildAt(i3), g2Var, list);
            }
        }
    }

    public static void h(View view, a0.u uVar) {
        h hVarJ = j(view);
        if (hVarJ != null) {
            View view2 = (View) hVarJ.f9101e;
            int[] iArr = (int[]) hVarJ.f;
            view2.getLocationOnScreen(iArr);
            int i3 = hVarJ.f9099c - iArr[1];
            hVarJ.f9100d = i3;
            view2.setTranslationY(i3);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                h(viewGroup.getChildAt(i6), uVar);
            }
        }
    }

    public static WindowInsets i(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static h j(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof m1) {
            return ((m1) tag).f9115a;
        }
        return null;
    }
}
