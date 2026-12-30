package j;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.yscoco.kanha.R;
import java.util.WeakHashMap;
import n0.a1;
import n0.j0;

/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f8822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f8825e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public w f8827h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s f8828i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public PopupWindow.OnDismissListener f8829j;
    public int f = 8388611;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final t f8830k = new t(this);

    public v(Context context, k kVar, View view, boolean z4, int i3, int i6) {
        this.f8821a = context;
        this.f8822b = kVar;
        this.f8825e = view;
        this.f8823c = z4;
        this.f8824d = i3;
    }

    public final s a() {
        s c0Var;
        if (this.f8828i == null) {
            Context context = this.f8821a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            u.a(defaultDisplay, point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                c0Var = new e(context, this.f8825e, this.f8824d, this.f8823c);
            } else {
                c0Var = new c0(this.f8821a, this.f8822b, this.f8825e, this.f8824d, this.f8823c);
            }
            c0Var.n(this.f8822b);
            c0Var.t(this.f8830k);
            c0Var.p(this.f8825e);
            c0Var.l(this.f8827h);
            c0Var.q(this.f8826g);
            c0Var.r(this.f);
            this.f8828i = c0Var;
        }
        return this.f8828i;
    }

    public final boolean b() {
        s sVar = this.f8828i;
        return sVar != null && sVar.b();
    }

    public void c() {
        this.f8828i = null;
        PopupWindow.OnDismissListener onDismissListener = this.f8829j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i3, int i6, boolean z4, boolean z6) {
        s sVarA = a();
        sVarA.u(z6);
        if (z4) {
            int i7 = this.f;
            View view = this.f8825e;
            WeakHashMap weakHashMap = a1.f9068a;
            if ((Gravity.getAbsoluteGravity(i7, j0.d(view)) & 7) == 5) {
                i3 -= this.f8825e.getWidth();
            }
            sVarA.s(i3);
            sVarA.v(i6);
            int i8 = (int) ((this.f8821a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            sVarA.f8819a = new Rect(i3 - i8, i6 - i8, i3 + i8, i6 + i8);
        }
        sVarA.d();
    }
}
