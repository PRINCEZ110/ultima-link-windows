package b6;

import android.view.View;
import com.jieli.bluetooth.constant.GattError;
import n0.g2;

/* JADX INFO: loaded from: classes.dex */
public final class x implements n0.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2796c;

    public x() {
        this.f2796c = new x[GattError.GATT_CONN_CANCEL];
        this.f2794a = 0;
        this.f2795b = 0;
    }

    @Override // n0.y
    public g2 g(View view, g2 g2Var) {
        View view2 = (View) this.f2796c;
        int i3 = g2Var.f9096a.f(7).f8374b;
        int i6 = this.f2794a;
        if (i6 >= 0) {
            view2.getLayoutParams().height = i6 + i3;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(view2.getPaddingLeft(), this.f2795b + i3, view2.getPaddingRight(), view2.getPaddingBottom());
        return g2Var;
    }

    public x(int i3, int i6) {
        this.f2796c = null;
        this.f2794a = i3;
        int i7 = i6 & 7;
        this.f2795b = i7 == 0 ? 8 : i7;
    }

    public x(View view, int i3, int i6) {
        this.f2794a = i3;
        this.f2796c = view;
        this.f2795b = i6;
    }
}
