package androidx.recyclerview.widget;

import android.util.Log;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public final class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Interpolator f2235e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2236g;

    public final void a(RecyclerView recyclerView) {
        int i3 = this.f2234d;
        if (i3 >= 0) {
            this.f2234d = -1;
            recyclerView.N(i3);
            this.f = false;
            return;
        }
        if (!this.f) {
            this.f2236g = 0;
            return;
        }
        Interpolator interpolator = this.f2235e;
        if (interpolator != null && this.f2233c < 1) {
            throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
        }
        int i6 = this.f2233c;
        if (i6 < 1) {
            throw new IllegalStateException("Scroll duration must be a positive number");
        }
        recyclerView.f2007d0.b(this.f2231a, this.f2232b, i6, interpolator);
        int i7 = this.f2236g + 1;
        this.f2236g = i7;
        if (i7 > 10) {
            Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
        }
        this.f = false;
    }
}
