package androidx.viewpager2.adapter;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentStateAdapter f2521a;

    public b(FragmentStateAdapter fragmentStateAdapter) {
        this.f2521a = fragmentStateAdapter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentStateAdapter fragmentStateAdapter = this.f2521a;
        fragmentStateAdapter.mIsInGracePeriod = false;
        fragmentStateAdapter.gcFragments();
    }
}
