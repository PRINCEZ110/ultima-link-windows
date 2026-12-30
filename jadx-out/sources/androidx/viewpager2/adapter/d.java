package androidx.viewpager2.adapter;

import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s0;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.p;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l1;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f2524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l1 f2525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p f2526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ViewPager2 f2527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2528e = -1;
    public final /* synthetic */ FragmentStateAdapter f;

    public d(FragmentStateAdapter fragmentStateAdapter) {
        this.f = fragmentStateAdapter;
    }

    public static ViewPager2 a(RecyclerView recyclerView) {
        ViewParent parent = recyclerView.getParent();
        if (parent instanceof ViewPager2) {
            return (ViewPager2) parent;
        }
        throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
    }

    public final void b(boolean z4) {
        int currentItem;
        FragmentStateAdapter fragmentStateAdapter = this.f;
        if (fragmentStateAdapter.shouldDelayFragmentTransactions() || this.f2527d.getScrollState() != 0 || fragmentStateAdapter.mFragments.g() == 0 || fragmentStateAdapter.getItemCount() == 0 || (currentItem = this.f2527d.getCurrentItem()) >= fragmentStateAdapter.getItemCount()) {
            return;
        }
        long itemId = fragmentStateAdapter.getItemId(currentItem);
        if (itemId != this.f2528e || z4) {
            Fragment fragment = null;
            Fragment fragment2 = (Fragment) fragmentStateAdapter.mFragments.c(itemId, null);
            if (fragment2 == null || !fragment2.isAdded()) {
                return;
            }
            this.f2528e = itemId;
            s0 s0Var = fragmentStateAdapter.mFragmentManager;
            s0Var.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(s0Var);
            for (int i3 = 0; i3 < fragmentStateAdapter.mFragments.g(); i3++) {
                long jD = fragmentStateAdapter.mFragments.d(i3);
                Fragment fragment3 = (Fragment) fragmentStateAdapter.mFragments.h(i3);
                if (fragment3.isAdded()) {
                    if (jD != this.f2528e) {
                        aVar.h(fragment3, Lifecycle$State.f1892d);
                    } else {
                        fragment = fragment3;
                    }
                    fragment3.setMenuVisibility(jD == this.f2528e);
                }
            }
            if (fragment != null) {
                aVar.h(fragment, Lifecycle$State.f1893e);
            }
            if (aVar.f1707a.isEmpty()) {
                return;
            }
            if (aVar.f1712g) {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
            aVar.f1689p.t(aVar, false);
        }
    }
}
