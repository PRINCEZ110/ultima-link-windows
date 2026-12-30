package com.google.android.material.navigation;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.MenuItem;
import com.google.android.material.badge.BadgeState$State;
import com.google.android.material.internal.ParcelableSparseArray;
import j.d0;
import j.m;
import j.x;
import m1.r;

/* JADX INFO: loaded from: classes.dex */
public final class f implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public NavigationBarMenuView f4647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4649c;

    @Override // j.x
    public final boolean c(m mVar) {
        return false;
    }

    @Override // j.x
    public final void e(Parcelable parcelable) {
        if (parcelable instanceof NavigationBarPresenter$SavedState) {
            NavigationBarMenuView navigationBarMenuView = this.f4647a;
            NavigationBarPresenter$SavedState navigationBarPresenter$SavedState = (NavigationBarPresenter$SavedState) parcelable;
            int i3 = navigationBarPresenter$SavedState.f4622a;
            int size = navigationBarMenuView.C.f.size();
            for (int i6 = 0; i6 < size; i6++) {
                MenuItem item = navigationBarMenuView.C.getItem(i6);
                if (i3 == item.getItemId()) {
                    navigationBarMenuView.f4603g = i3;
                    navigationBarMenuView.f4604h = i6;
                    item.setChecked(true);
                    break;
                }
            }
            Context context = this.f4647a.getContext();
            ParcelableSparseArray parcelableSparseArray = navigationBarPresenter$SavedState.f4623b;
            SparseArray sparseArray = new SparseArray(parcelableSparseArray.size());
            for (int i7 = 0; i7 < parcelableSparseArray.size(); i7++) {
                int iKeyAt = parcelableSparseArray.keyAt(i7);
                BadgeState$State badgeState$State = (BadgeState$State) parcelableSparseArray.valueAt(i7);
                if (badgeState$State == null) {
                    throw new IllegalArgumentException("BadgeDrawable's savedState cannot be null");
                }
                sparseArray.put(iKeyAt, new c4.a(context, badgeState$State));
            }
            NavigationBarMenuView navigationBarMenuView2 = this.f4647a;
            SparseArray sparseArray2 = navigationBarMenuView2.f4613r;
            for (int i8 = 0; i8 < sparseArray.size(); i8++) {
                int iKeyAt2 = sparseArray.keyAt(i8);
                if (sparseArray2.indexOfKey(iKeyAt2) < 0) {
                    sparseArray2.append(iKeyAt2, (c4.a) sparseArray.get(iKeyAt2));
                }
            }
            NavigationBarItemView[] navigationBarItemViewArr = navigationBarMenuView2.f;
            if (navigationBarItemViewArr != null) {
                for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                    navigationBarItemView.setBadge((c4.a) sparseArray2.get(navigationBarItemView.getId()));
                }
            }
        }
    }

    @Override // j.x
    public final void f(boolean z4) {
        m1.a aVar;
        if (this.f4648b) {
            return;
        }
        if (z4) {
            this.f4647a.b();
            return;
        }
        NavigationBarMenuView navigationBarMenuView = this.f4647a;
        j.k kVar = navigationBarMenuView.C;
        if (kVar == null || navigationBarMenuView.f == null) {
            return;
        }
        int size = kVar.f.size();
        if (size != navigationBarMenuView.f.length) {
            navigationBarMenuView.b();
            return;
        }
        int i3 = navigationBarMenuView.f4603g;
        for (int i6 = 0; i6 < size; i6++) {
            MenuItem item = navigationBarMenuView.C.getItem(i6);
            if (item.isChecked()) {
                navigationBarMenuView.f4603g = item.getItemId();
                navigationBarMenuView.f4604h = i6;
            }
        }
        if (i3 != navigationBarMenuView.f4603g && (aVar = navigationBarMenuView.f4598a) != null) {
            r.a(navigationBarMenuView, aVar);
        }
        boolean zF = NavigationBarMenuView.f(navigationBarMenuView.f4602e, navigationBarMenuView.C.l().size());
        for (int i7 = 0; i7 < size; i7++) {
            navigationBarMenuView.B.f4648b = true;
            navigationBarMenuView.f[i7].setLabelVisibilityMode(navigationBarMenuView.f4602e);
            navigationBarMenuView.f[i7].setShifting(zF);
            navigationBarMenuView.f[i7].b((m) navigationBarMenuView.C.getItem(i7));
            navigationBarMenuView.B.f4648b = false;
        }
    }

    @Override // j.x
    public final int getId() {
        return this.f4649c;
    }

    @Override // j.x
    public final void h(Context context, j.k kVar) {
        this.f4647a.C = kVar;
    }

    @Override // j.x
    public final boolean i() {
        return false;
    }

    @Override // j.x
    public final Parcelable j() {
        NavigationBarPresenter$SavedState navigationBarPresenter$SavedState = new NavigationBarPresenter$SavedState();
        navigationBarPresenter$SavedState.f4622a = this.f4647a.getSelectedItemId();
        SparseArray<c4.a> badgeDrawables = this.f4647a.getBadgeDrawables();
        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
        for (int i3 = 0; i3 < badgeDrawables.size(); i3++) {
            int iKeyAt = badgeDrawables.keyAt(i3);
            c4.a aVarValueAt = badgeDrawables.valueAt(i3);
            if (aVarValueAt == null) {
                throw new IllegalArgumentException("badgeDrawable cannot be null");
            }
            parcelableSparseArray.put(iKeyAt, aVarValueAt.f2883e.f2890a);
        }
        navigationBarPresenter$SavedState.f4623b = parcelableSparseArray;
        return navigationBarPresenter$SavedState;
    }

    @Override // j.x
    public final boolean k(m mVar) {
        return false;
    }

    @Override // j.x
    public final boolean m(d0 d0Var) {
        return false;
    }

    @Override // j.x
    public final void a(j.k kVar, boolean z4) {
    }
}
