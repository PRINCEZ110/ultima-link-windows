package q1;

import android.database.DataSetObserver;
import androidx.viewpager.widget.PagerTitleStrip;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes.dex */
public final class c extends DataSetObserver implements j, i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PagerTitleStrip f9903a;

    public c(PagerTitleStrip pagerTitleStrip) {
        this.f9903a = pagerTitleStrip;
    }

    @Override // q1.j
    public final void b(int i3, float f) {
        if (f > 0.5f) {
            i3++;
        }
        this.f9903a.c(f, i3, false);
    }

    @Override // q1.i
    public final void c(ViewPager viewPager) {
        this.f9903a.a();
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        PagerTitleStrip pagerTitleStrip = this.f9903a;
        int currentItem = pagerTitleStrip.f2476a.getCurrentItem();
        pagerTitleStrip.f2476a.getAdapter();
        pagerTitleStrip.b(currentItem);
        float f = pagerTitleStrip.f;
        if (f < 0.0f) {
            f = 0.0f;
        }
        pagerTitleStrip.c(f, pagerTitleStrip.f2476a.getCurrentItem(), true);
    }

    @Override // q1.j
    public final void a(int i3) {
    }
}
