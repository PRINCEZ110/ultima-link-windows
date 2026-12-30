package b4;

import android.view.View;
import java.util.WeakHashMap;
import n0.a1;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f2672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2675d;

    public l(View view) {
        this.f2672a = view;
    }

    public final void a() {
        int i3 = this.f2675d;
        View view = this.f2672a;
        int top = i3 - (view.getTop() - this.f2673b);
        WeakHashMap weakHashMap = a1.f9068a;
        view.offsetTopAndBottom(top);
        view.offsetLeftAndRight(0 - (view.getLeft() - this.f2674c));
    }

    public final boolean b(int i3) {
        if (this.f2675d == i3) {
            return false;
        }
        this.f2675d = i3;
        a();
        return true;
    }
}
