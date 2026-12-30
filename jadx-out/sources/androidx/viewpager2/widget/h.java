package androidx.viewpager2.widget;

/* JADX INFO: loaded from: classes.dex */
public final class h extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPager2 f2573b;

    public /* synthetic */ h(ViewPager2 viewPager2, int i3) {
        this.f2572a = i3;
        this.f2573b = viewPager2;
    }

    @Override // androidx.viewpager2.widget.k
    public void onPageScrollStateChanged(int i3) {
        switch (this.f2572a) {
            case 0:
                if (i3 == 0) {
                    this.f2573b.e();
                }
                break;
            default:
                super.onPageScrollStateChanged(i3);
                break;
        }
    }

    @Override // androidx.viewpager2.widget.k
    public final void onPageSelected(int i3) {
        switch (this.f2572a) {
            case 0:
                ViewPager2 viewPager2 = this.f2573b;
                if (viewPager2.f2533d != i3) {
                    viewPager2.f2533d = i3;
                    viewPager2.f2547t.o();
                }
                break;
            default:
                ViewPager2 viewPager3 = this.f2573b;
                viewPager3.clearFocus();
                if (viewPager3.hasFocus()) {
                    viewPager3.f2538j.requestFocus(2);
                }
                break;
        }
    }
}
