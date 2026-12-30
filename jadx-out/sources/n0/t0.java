package n0;

import android.view.View;
import com.yscoco.kanha.R;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class t0 {
    public static void a(View view, y0 y0Var) {
        p.k kVar = (p.k) view.getTag(R.id.tag_unhandled_key_listeners);
        if (kVar == null) {
            kVar = new p.k();
            view.setTag(R.id.tag_unhandled_key_listeners, kVar);
        }
        Objects.requireNonNull(y0Var);
        View.OnUnhandledKeyEventListener s0Var = new s0();
        kVar.put(y0Var, s0Var);
        view.addOnUnhandledKeyEventListener(s0Var);
    }

    public static CharSequence b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    public static boolean c(View view) {
        return view.isAccessibilityHeading();
    }

    public static boolean d(View view) {
        return view.isScreenReaderFocusable();
    }

    public static void e(View view, y0 y0Var) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        p.k kVar = (p.k) view.getTag(R.id.tag_unhandled_key_listeners);
        if (kVar == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) kVar.getOrDefault(y0Var, null)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    public static <T> T f(View view, int i3) {
        return (T) view.requireViewById(i3);
    }

    public static void g(View view, boolean z4) {
        view.setAccessibilityHeading(z4);
    }

    public static void h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void i(View view, boolean z4) {
        view.setScreenReaderFocusable(z4);
    }
}
