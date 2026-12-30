package n0;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f9102a;

    public h1(View view) {
        this.f9102a = new WeakReference(view);
    }

    public final void a(float f) {
        View view = (View) this.f9102a.get();
        if (view != null) {
            view.animate().alpha(f);
        }
    }

    public final void b() {
        View view = (View) this.f9102a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void c(long j2) {
        View view = (View) this.f9102a.get();
        if (view != null) {
            view.animate().setDuration(j2);
        }
    }

    public final void d(i1 i1Var) {
        View view = (View) this.f9102a.get();
        if (view != null) {
            if (i1Var != null) {
                view.animate().setListener(new f5.c(2, i1Var, view));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    public final void e(float f) {
        View view = (View) this.f9102a.get();
        if (view != null) {
            view.animate().translationY(f);
        }
    }
}
