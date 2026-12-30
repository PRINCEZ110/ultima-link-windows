package androidx.viewpager2.adapter;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.appcompat.app.u0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.i0;
import androidx.fragment.app.s0;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.m;
import androidx.lifecycle.p;
import androidx.lifecycle.r;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l1;
import androidx.recyclerview.widget.t0;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import n0.a1;
import n0.j0;
import n0.l0;
import p.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class FragmentStateAdapter extends t0 implements f {
    private static final long GRACE_WINDOW_TIME_MS = 10000;
    private static final String KEY_PREFIX_FRAGMENT = "f#";
    private static final String KEY_PREFIX_STATE = "s#";
    final s0 mFragmentManager;
    private d mFragmentMaxLifecycleEnforcer;
    final m mLifecycle;
    final p.e mFragments = new p.e();
    private final p.e mSavedStates = new p.e();
    private final p.e mItemIdToViewHolder = new p.e();
    boolean mIsInGracePeriod = false;
    private boolean mHasStaleFragments = false;

    public FragmentStateAdapter(s0 s0Var, m mVar) {
        this.mFragmentManager = s0Var;
        this.mLifecycle = mVar;
        super.setHasStableIds(true);
    }

    public final Long a(int i3) {
        Long lValueOf = null;
        for (int i6 = 0; i6 < this.mItemIdToViewHolder.g(); i6++) {
            if (((Integer) this.mItemIdToViewHolder.h(i6)).intValue() == i3) {
                if (lValueOf != null) {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
                lValueOf = Long.valueOf(this.mItemIdToViewHolder.d(i6));
            }
        }
        return lValueOf;
    }

    public void addViewToContainer(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (view.getParent() == frameLayout) {
            return;
        }
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view);
    }

    public final void b(long j2) {
        ViewParent parent;
        Fragment fragment = (Fragment) this.mFragments.c(j2, null);
        if (fragment == null) {
            return;
        }
        if (fragment.getView() != null && (parent = fragment.getView().getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        if (!containsItem(j2)) {
            this.mSavedStates.f(j2);
        }
        if (!fragment.isAdded()) {
            this.mFragments.f(j2);
            return;
        }
        if (shouldDelayFragmentTransactions()) {
            this.mHasStaleFragments = true;
            return;
        }
        if (fragment.isAdded() && containsItem(j2)) {
            this.mSavedStates.e(j2, this.mFragmentManager.O(fragment));
        }
        s0 s0Var = this.mFragmentManager;
        s0Var.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(s0Var);
        aVar.g(fragment);
        if (aVar.f1712g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        aVar.f1689p.t(aVar, false);
        this.mFragments.f(j2);
    }

    public boolean containsItem(long j2) {
        return j2 >= 0 && j2 < ((long) getItemCount());
    }

    public abstract Fragment createFragment(int i3);

    public void gcFragments() {
        Fragment fragment;
        View view;
        if (!this.mHasStaleFragments || shouldDelayFragmentTransactions()) {
            return;
        }
        p.c cVar = new p.c(0);
        for (int i3 = 0; i3 < this.mFragments.g(); i3++) {
            long jD = this.mFragments.d(i3);
            if (!containsItem(jD)) {
                cVar.add(Long.valueOf(jD));
                this.mItemIdToViewHolder.f(jD);
            }
        }
        if (!this.mIsInGracePeriod) {
            this.mHasStaleFragments = false;
            for (int i6 = 0; i6 < this.mFragments.g(); i6++) {
                long jD2 = this.mFragments.d(i6);
                p.e eVar = this.mItemIdToViewHolder;
                if (eVar.f9762a) {
                    eVar.b();
                }
                if (p.d.b(eVar.f9763b, eVar.f9765d, jD2) < 0 && ((fragment = (Fragment) this.mFragments.c(jD2, null)) == null || (view = fragment.getView()) == null || view.getParent() == null)) {
                    cVar.add(Long.valueOf(jD2));
                }
            }
        }
        Iterator it = cVar.iterator();
        while (true) {
            g gVar = (g) it;
            if (!gVar.hasNext()) {
                return;
            } else {
                b(((Long) gVar.next()).longValue());
            }
        }
    }

    @Override // androidx.recyclerview.widget.t0
    public long getItemId(int i3) {
        return i3;
    }

    @Override // androidx.recyclerview.widget.t0
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        if (this.mFragmentMaxLifecycleEnforcer != null) {
            throw new IllegalArgumentException();
        }
        final d dVar = new d(this);
        this.mFragmentMaxLifecycleEnforcer = dVar;
        ViewPager2 viewPager2A = d.a(recyclerView);
        dVar.f2527d = viewPager2A;
        c cVar = new c(dVar);
        dVar.f2524a = cVar;
        ((ArrayList) viewPager2A.f2532c.f2523b).add(cVar);
        l1 l1Var = new l1(1, dVar);
        dVar.f2525b = l1Var;
        registerAdapterDataObserver(l1Var);
        p pVar = new p() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer$3
            @Override // androidx.lifecycle.p
            public final void b(r rVar, Lifecycle$Event lifecycle$Event) {
                dVar.b(false);
            }
        };
        dVar.f2526c = pVar;
        this.mLifecycle.a(pVar);
    }

    @Override // androidx.recyclerview.widget.t0
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        d dVar = this.mFragmentMaxLifecycleEnforcer;
        dVar.getClass();
        ViewPager2 viewPager2A = d.a(recyclerView);
        ((ArrayList) viewPager2A.f2532c.f2523b).remove(dVar.f2524a);
        FragmentStateAdapter fragmentStateAdapter = dVar.f;
        fragmentStateAdapter.unregisterAdapterDataObserver(dVar.f2525b);
        fragmentStateAdapter.mLifecycle.b(dVar.f2526c);
        dVar.f2527d = null;
        this.mFragmentMaxLifecycleEnforcer = null;
    }

    @Override // androidx.recyclerview.widget.t0
    public final boolean onFailedToRecycleView(e eVar) {
        return true;
    }

    @Override // androidx.recyclerview.widget.t0
    public final void onViewRecycled(e eVar) {
        Long lA = a(((FrameLayout) eVar.itemView).getId());
        if (lA != null) {
            b(lA.longValue());
            this.mItemIdToViewHolder.f(lA.longValue());
        }
    }

    public void placeFragmentInViewHolder(final e eVar) {
        Fragment fragment = (Fragment) this.mFragments.c(eVar.getItemId(), null);
        if (fragment == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        FrameLayout frameLayout = (FrameLayout) eVar.itemView;
        View view = fragment.getView();
        if (!fragment.isAdded() && view != null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (fragment.isAdded() && view == null) {
            ((CopyOnWriteArrayList) this.mFragmentManager.f1830k.f1692a).add(new i0(new u0(this, fragment, frameLayout, 5)));
            return;
        }
        if (fragment.isAdded() && view.getParent() != null) {
            if (view.getParent() != frameLayout) {
                addViewToContainer(view, frameLayout);
                return;
            }
            return;
        }
        if (fragment.isAdded()) {
            addViewToContainer(view, frameLayout);
            return;
        }
        if (shouldDelayFragmentTransactions()) {
            if (this.mFragmentManager.A) {
                return;
            }
            this.mLifecycle.a(new p() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.2
                @Override // androidx.lifecycle.p
                public final void b(r rVar, Lifecycle$Event lifecycle$Event) {
                    FragmentStateAdapter fragmentStateAdapter = FragmentStateAdapter.this;
                    if (fragmentStateAdapter.shouldDelayFragmentTransactions()) {
                        return;
                    }
                    rVar.getLifecycle().b(this);
                    e eVar2 = eVar;
                    FrameLayout frameLayout2 = (FrameLayout) eVar2.itemView;
                    WeakHashMap weakHashMap = a1.f9068a;
                    if (l0.b(frameLayout2)) {
                        fragmentStateAdapter.placeFragmentInViewHolder(eVar2);
                    }
                }
            });
            return;
        }
        ((CopyOnWriteArrayList) this.mFragmentManager.f1830k.f1692a).add(new i0(new u0(this, fragment, frameLayout, 5)));
        s0 s0Var = this.mFragmentManager;
        s0Var.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(s0Var);
        aVar.c(0, fragment, "f" + eVar.getItemId(), 1);
        aVar.h(fragment, Lifecycle$State.f1892d);
        if (aVar.f1712g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        aVar.f1689p.t(aVar, false);
        this.mFragmentMaxLifecycleEnforcer.b(false);
    }

    @Override // androidx.viewpager2.adapter.f
    public final void restoreState(Parcelable parcelable) {
        if (this.mSavedStates.g() != 0 || this.mFragments.g() != 0) {
            throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
        }
        Bundle bundle = (Bundle) parcelable;
        if (bundle.getClassLoader() == null) {
            bundle.setClassLoader(getClass().getClassLoader());
        }
        for (String str : bundle.keySet()) {
            if (str.startsWith(KEY_PREFIX_FRAGMENT) && str.length() > 2) {
                long j2 = Long.parseLong(str.substring(2));
                s0 s0Var = this.mFragmentManager;
                s0Var.getClass();
                String string = bundle.getString(str);
                Fragment fragment = null;
                if (string != null) {
                    Fragment fragmentB = s0Var.f1823c.b(string);
                    if (fragmentB == null) {
                        s0Var.V(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
                        throw null;
                    }
                    fragment = fragmentB;
                }
                this.mFragments.e(j2, fragment);
            } else {
                if (!str.startsWith(KEY_PREFIX_STATE) || str.length() <= 2) {
                    throw new IllegalArgumentException("Unexpected key in savedState: ".concat(str));
                }
                long j5 = Long.parseLong(str.substring(2));
                Fragment.SavedState savedState = (Fragment.SavedState) bundle.getParcelable(str);
                if (containsItem(j5)) {
                    this.mSavedStates.e(j5, savedState);
                }
            }
        }
        if (this.mFragments.g() == 0) {
            return;
        }
        this.mHasStaleFragments = true;
        this.mIsInGracePeriod = true;
        gcFragments();
        final Handler handler = new Handler(Looper.getMainLooper());
        final b bVar = new b(this);
        this.mLifecycle.a(new p() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.5
            @Override // androidx.lifecycle.p
            public final void b(r rVar, Lifecycle$Event lifecycle$Event) {
                if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    handler.removeCallbacks(bVar);
                    rVar.getLifecycle().b(this);
                }
            }
        });
        handler.postDelayed(bVar, 10000L);
    }

    @Override // androidx.viewpager2.adapter.f
    public final Parcelable saveState() {
        Bundle bundle = new Bundle(this.mSavedStates.g() + this.mFragments.g());
        for (int i3 = 0; i3 < this.mFragments.g(); i3++) {
            long jD = this.mFragments.d(i3);
            Fragment fragment = (Fragment) this.mFragments.c(jD, null);
            if (fragment != null && fragment.isAdded()) {
                this.mFragmentManager.J(bundle, KEY_PREFIX_FRAGMENT + jD, fragment);
            }
        }
        for (int i6 = 0; i6 < this.mSavedStates.g(); i6++) {
            long jD2 = this.mSavedStates.d(i6);
            if (containsItem(jD2)) {
                bundle.putParcelable(KEY_PREFIX_STATE + jD2, (Parcelable) this.mSavedStates.c(jD2, null));
            }
        }
        return bundle;
    }

    @Override // androidx.recyclerview.widget.t0
    public final void setHasStableIds(boolean z4) {
        throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
    }

    public boolean shouldDelayFragmentTransactions() {
        return this.mFragmentManager.E();
    }

    @Override // androidx.recyclerview.widget.t0
    public final void onBindViewHolder(e eVar, int i3) {
        long itemId = eVar.getItemId();
        int id = ((FrameLayout) eVar.itemView).getId();
        Long lA = a(id);
        if (lA != null && lA.longValue() != itemId) {
            b(lA.longValue());
            this.mItemIdToViewHolder.f(lA.longValue());
        }
        this.mItemIdToViewHolder.e(itemId, Integer.valueOf(id));
        long itemId2 = getItemId(i3);
        p.e eVar2 = this.mFragments;
        if (eVar2.f9762a) {
            eVar2.b();
        }
        if (p.d.b(eVar2.f9763b, eVar2.f9765d, itemId2) < 0) {
            Fragment fragmentCreateFragment = createFragment(i3);
            fragmentCreateFragment.setInitialSavedState((Fragment.SavedState) this.mSavedStates.c(itemId2, null));
            this.mFragments.e(itemId2, fragmentCreateFragment);
        }
        FrameLayout frameLayout = (FrameLayout) eVar.itemView;
        WeakHashMap weakHashMap = a1.f9068a;
        if (l0.b(frameLayout)) {
            if (frameLayout.getParent() != null) {
                throw new IllegalStateException("Design assumption violated.");
            }
            frameLayout.addOnLayoutChangeListener(new a(this, frameLayout, eVar));
        }
        gcFragments();
    }

    @Override // androidx.recyclerview.widget.t0
    public final e onCreateViewHolder(ViewGroup viewGroup, int i3) {
        int i6 = e.f2529a;
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        WeakHashMap weakHashMap = a1.f9068a;
        frameLayout.setId(j0.a());
        frameLayout.setSaveEnabled(false);
        return new e(frameLayout);
    }

    @Override // androidx.recyclerview.widget.t0
    public final void onViewAttachedToWindow(e eVar) {
        placeFragmentInViewHolder(eVar);
        gcFragments();
    }
}
