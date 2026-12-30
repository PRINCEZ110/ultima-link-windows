package c5;

import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import q1.i;

/* JADX INFO: loaded from: classes.dex */
public final class b implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TabLayout f2902a;

    public b(TabLayout tabLayout) {
        this.f2902a = tabLayout;
    }

    @Override // q1.i
    public final void c(ViewPager viewPager) {
        TabLayout tabLayout = this.f2902a;
        if (tabLayout.O == viewPager) {
            tabLayout.f();
        }
    }
}
