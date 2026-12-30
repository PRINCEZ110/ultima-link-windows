package androidx.viewpager2.widget;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d1;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class d extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayoutManager f2554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f2555b;

    public d(j jVar) {
        this.f2554a = jVar;
    }

    @Override // androidx.viewpager2.widget.k
    public final void onPageScrollStateChanged(int i3) {
    }

    @Override // androidx.viewpager2.widget.k
    public final void onPageScrolled(int i3, float f, int i6) {
        if (this.f2555b == null) {
            return;
        }
        float f3 = -f;
        int i7 = 0;
        while (true) {
            LinearLayoutManager linearLayoutManager = this.f2554a;
            if (i7 >= linearLayoutManager.v()) {
                return;
            }
            View viewU = linearLayoutManager.u(i7);
            if (viewU == null) {
                Locale locale = Locale.US;
                throw new IllegalStateException("LayoutManager returned a null child at pos " + i7 + "/" + linearLayoutManager.v() + " while transforming pages");
            }
            ((c) this.f2555b).a(viewU, (d1.E(viewU) - i3) + f3);
            i7++;
        }
    }

    @Override // androidx.viewpager2.widget.k
    public final void onPageSelected(int i3) {
    }
}
