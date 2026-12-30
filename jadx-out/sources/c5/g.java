package c5;

import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;
import q1.j;

/* JADX INFO: loaded from: classes.dex */
public final class g implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f2910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2912c;

    public g(TabLayout tabLayout) {
        this.f2910a = new WeakReference(tabLayout);
    }

    @Override // q1.j
    public final void a(int i3) {
        this.f2911b = this.f2912c;
        this.f2912c = i3;
        TabLayout tabLayout = (TabLayout) this.f2910a.get();
        if (tabLayout != null) {
            tabLayout.S = this.f2912c;
        }
    }

    @Override // q1.j
    public final void b(int i3, float f) {
        TabLayout tabLayout = (TabLayout) this.f2910a.get();
        if (tabLayout != null) {
            int i6 = this.f2912c;
            boolean z4 = true;
            if (i6 == 2 && this.f2911b != 1) {
                z4 = false;
            }
            if (i6 == 2 && this.f2911b == 0) {
                z4 = false;
            }
            tabLayout.h(i3, f, z4, z4, false);
        }
    }
}
