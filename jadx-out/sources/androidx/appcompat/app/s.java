package androidx.appcompat.app;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.g4;
import com.yscoco.kanha.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import n0.a1;
import n0.g2;

/* JADX INFO: loaded from: classes.dex */
public final class s implements n0.y, j.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g0 f410a;

    public /* synthetic */ s(g0 g0Var) {
        this.f410a = g0Var;
    }

    @Override // j.w
    public void a(j.k kVar, boolean z4) {
        this.f410a.t(kVar);
    }

    @Override // j.w
    public boolean e(j.k kVar) {
        Window.Callback callback = this.f410a.f325l.getCallback();
        if (callback == null) {
            return true;
        }
        callback.onMenuOpened(108, kVar);
        return true;
    }

    @Override // n0.y
    public g2 g(View view, g2 g2Var) {
        boolean z4;
        boolean z6;
        int iD = g2Var.d();
        g0 g0Var = this.f410a;
        Context context = g0Var.f324k;
        int iD2 = g2Var.d();
        ActionBarContextView actionBarContextView = g0Var.f334v;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z4 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) g0Var.f334v.getLayoutParams();
            boolean z7 = true;
            if (g0Var.f334v.isShown()) {
                if (g0Var.f318d0 == null) {
                    g0Var.f318d0 = new Rect();
                    g0Var.f319e0 = new Rect();
                }
                Rect rect = g0Var.f318d0;
                Rect rect2 = g0Var.f319e0;
                rect.set(g2Var.b(), g2Var.d(), g2Var.c(), g2Var.a());
                ViewGroup viewGroup = g0Var.A;
                Method method = g4.f801a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e7) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e7);
                    }
                }
                int i3 = rect.top;
                int i6 = rect.left;
                int i7 = rect.right;
                ViewGroup viewGroup2 = g0Var.A;
                WeakHashMap weakHashMap = a1.f9068a;
                g2 g2VarA = n0.p0.a(viewGroup2);
                int iB = g2VarA == null ? 0 : g2VarA.b();
                int iC = g2VarA == null ? 0 : g2VarA.c();
                if (marginLayoutParams.topMargin == i3 && marginLayoutParams.leftMargin == i6 && marginLayoutParams.rightMargin == i7) {
                    z6 = false;
                } else {
                    marginLayoutParams.topMargin = i3;
                    marginLayoutParams.leftMargin = i6;
                    marginLayoutParams.rightMargin = i7;
                    z6 = true;
                }
                if (i3 <= 0 || g0Var.C != null) {
                    View view2 = g0Var.C;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i8 = marginLayoutParams2.height;
                        int i9 = marginLayoutParams.topMargin;
                        if (i8 != i9 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                            marginLayoutParams2.height = i9;
                            marginLayoutParams2.leftMargin = iB;
                            marginLayoutParams2.rightMargin = iC;
                            g0Var.C.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    g0Var.C = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iB;
                    layoutParams.rightMargin = iC;
                    g0Var.A.addView(g0Var.C, -1, layoutParams);
                }
                View view4 = g0Var.C;
                z7 = view4 != null;
                if (z7 && view4.getVisibility() != 0) {
                    View view5 = g0Var.C;
                    view5.setBackgroundColor((n0.i0.g(view5) & 8192) != 0 ? c0.d.a(context, R.color.abc_decor_view_status_guard_light) : c0.d.a(context, R.color.abc_decor_view_status_guard));
                }
                if (!g0Var.H && z7) {
                    iD2 = 0;
                }
                z4 = z7;
                z7 = z6;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z4 = false;
            } else {
                z4 = false;
                z7 = false;
            }
            if (z7) {
                g0Var.f334v.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = g0Var.C;
        if (view6 != null) {
            view6.setVisibility(z4 ? 0 : 8);
        }
        return a1.j(view, iD != iD2 ? g2Var.f(g2Var.b(), iD2, g2Var.c(), g2Var.a()) : g2Var);
    }
}
