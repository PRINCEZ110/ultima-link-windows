package com.google.android.material.navigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.material.internal.b0;
import j.m;
import j.z;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;
import y4.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class NavigationBarMenuView extends ViewGroup implements z {
    public static final int[] D = {R.attr.state_checked};
    public static final int[] E = {-16842910};
    public ColorStateList A;
    public f B;
    public j.k C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m1.a f4598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.appcompat.app.c f4599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m0.e f4600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseArray f4601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4602e;
    public NavigationBarItemView[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4604h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ColorStateList f4605i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4606j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f4607k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ColorStateList f4608l;
    public int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4609n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Drawable f4610o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ColorStateList f4611p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4612q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final SparseArray f4613r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4614s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4615t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4616u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4617v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4618w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f4619x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public p f4620y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f4621z;

    public NavigationBarMenuView(Context context) {
        super(context);
        this.f4600c = new m0.e(5);
        this.f4601d = new SparseArray(5);
        this.f4603g = 0;
        this.f4604h = 0;
        this.f4613r = new SparseArray(5);
        this.f4614s = -1;
        this.f4615t = -1;
        this.f4621z = false;
        this.f4608l = c();
        if (isInEditMode()) {
            this.f4598a = null;
        } else {
            m1.a aVar = new m1.a();
            this.f4598a = aVar;
            aVar.K(0);
            aVar.z(no.nordicsemi.android.support.v18.scanner.b.f0(getContext(), com.yscoco.kanha.R.attr.motionDurationMedium4, getResources().getInteger(com.yscoco.kanha.R.integer.material_motion_duration_long_1)));
            aVar.B(no.nordicsemi.android.support.v18.scanner.b.g0(getContext(), com.yscoco.kanha.R.attr.motionEasingStandard, a4.a.f173b));
            aVar.H(new b0());
        }
        this.f4599b = new androidx.appcompat.app.c(4, this);
        WeakHashMap weakHashMap = a1.f9068a;
        i0.s(this, 1);
    }

    public static boolean f(int i3, int i6) {
        if (i3 == -1) {
            return i6 > 3;
        }
        return i3 == 0;
    }

    private NavigationBarItemView getNewItem() {
        NavigationBarItemView navigationBarItemView = (NavigationBarItemView) this.f4600c.a();
        return navigationBarItemView == null ? e(getContext()) : navigationBarItemView;
    }

    private void setBadgeIfNeeded(NavigationBarItemView navigationBarItemView) {
        c4.a aVar;
        int id = navigationBarItemView.getId();
        if (id == -1 || (aVar = (c4.a) this.f4613r.get(id)) == null) {
            return;
        }
        navigationBarItemView.setBadge(aVar);
    }

    @Override // j.z
    public final void a(j.k kVar) {
        this.C = kVar;
    }

    public final void b() {
        removeAllViews();
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                if (navigationBarItemView != null) {
                    this.f4600c.c(navigationBarItemView);
                    ImageView imageView = navigationBarItemView.m;
                    if (navigationBarItemView.D != null) {
                        if (imageView != null) {
                            navigationBarItemView.setClipChildren(true);
                            navigationBarItemView.setClipToPadding(true);
                            c4.a aVar = navigationBarItemView.D;
                            if (aVar != null) {
                                WeakReference weakReference = aVar.m;
                                if ((weakReference != null ? (FrameLayout) weakReference.get() : null) != null) {
                                    WeakReference weakReference2 = aVar.m;
                                    (weakReference2 != null ? (FrameLayout) weakReference2.get() : null).setForeground(null);
                                } else {
                                    imageView.getOverlay().remove(aVar);
                                }
                            }
                        }
                        navigationBarItemView.D = null;
                    }
                    navigationBarItemView.f4589r = null;
                    navigationBarItemView.f4595x = 0.0f;
                    navigationBarItemView.f4574a = false;
                }
            }
        }
        if (this.C.f.size() == 0) {
            this.f4603g = 0;
            this.f4604h = 0;
            this.f = null;
            return;
        }
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < this.C.f.size(); i3++) {
            hashSet.add(Integer.valueOf(this.C.getItem(i3).getItemId()));
        }
        int i6 = 0;
        while (true) {
            SparseArray sparseArray = this.f4613r;
            if (i6 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i6);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                sparseArray.delete(iKeyAt);
            }
            i6++;
        }
        this.f = new NavigationBarItemView[this.C.f.size()];
        boolean zF = f(this.f4602e, this.C.l().size());
        for (int i7 = 0; i7 < this.C.f.size(); i7++) {
            this.B.f4648b = true;
            this.C.getItem(i7).setCheckable(true);
            this.B.f4648b = false;
            NavigationBarItemView newItem = getNewItem();
            this.f[i7] = newItem;
            newItem.setIconTintList(this.f4605i);
            newItem.setIconSize(this.f4606j);
            newItem.setTextColor(this.f4608l);
            newItem.setTextAppearanceInactive(this.m);
            newItem.setTextAppearanceActive(this.f4609n);
            newItem.setTextColor(this.f4607k);
            int i8 = this.f4614s;
            if (i8 != -1) {
                newItem.setItemPaddingTop(i8);
            }
            int i9 = this.f4615t;
            if (i9 != -1) {
                newItem.setItemPaddingBottom(i9);
            }
            newItem.setActiveIndicatorWidth(this.f4617v);
            newItem.setActiveIndicatorHeight(this.f4618w);
            newItem.setActiveIndicatorMarginHorizontal(this.f4619x);
            newItem.setActiveIndicatorDrawable(d());
            newItem.setActiveIndicatorResizeable(this.f4621z);
            newItem.setActiveIndicatorEnabled(this.f4616u);
            Drawable drawable = this.f4610o;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f4612q);
            }
            newItem.setItemRippleColor(this.f4611p);
            newItem.setShifting(zF);
            newItem.setLabelVisibilityMode(this.f4602e);
            m mVar = (m) this.C.getItem(i7);
            newItem.b(mVar);
            newItem.setItemPosition(i7);
            int i10 = mVar.f8786a;
            newItem.setOnTouchListener((View.OnTouchListener) this.f4601d.get(i10));
            newItem.setOnClickListener(this.f4599b);
            int i11 = this.f4603g;
            if (i11 != 0 && i10 == i11) {
                this.f4604h = i7;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int iMin = Math.min(this.C.f.size() - 1, this.f4604h);
        this.f4604h = iMin;
        this.C.getItem(iMin).setChecked(true);
    }

    public final ColorStateList c() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(R.attr.textColorSecondary, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListC = c0.e.c(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(com.yscoco.kanha.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i3 = typedValue.data;
        int defaultColor = colorStateListC.getDefaultColor();
        int[] iArr = D;
        int[] iArr2 = ViewGroup.EMPTY_STATE_SET;
        int[] iArr3 = E;
        return new ColorStateList(new int[][]{iArr3, iArr, iArr2}, new int[]{colorStateListC.getColorForState(iArr3, defaultColor), i3, defaultColor});
    }

    public final y4.j d() {
        if (this.f4620y == null || this.A == null) {
            return null;
        }
        y4.j jVar = new y4.j(this.f4620y);
        jVar.m(this.A);
        return jVar;
    }

    public abstract NavigationBarItemView e(Context context);

    public SparseArray<c4.a> getBadgeDrawables() {
        return this.f4613r;
    }

    public ColorStateList getIconTintList() {
        return this.f4605i;
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.A;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.f4616u;
    }

    public int getItemActiveIndicatorHeight() {
        return this.f4618w;
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f4619x;
    }

    public p getItemActiveIndicatorShapeAppearance() {
        return this.f4620y;
    }

    public int getItemActiveIndicatorWidth() {
        return this.f4617v;
    }

    public Drawable getItemBackground() {
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        return (navigationBarItemViewArr == null || navigationBarItemViewArr.length <= 0) ? this.f4610o : navigationBarItemViewArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f4612q;
    }

    public int getItemIconSize() {
        return this.f4606j;
    }

    public int getItemPaddingBottom() {
        return this.f4615t;
    }

    public int getItemPaddingTop() {
        return this.f4614s;
    }

    public ColorStateList getItemRippleColor() {
        return this.f4611p;
    }

    public int getItemTextAppearanceActive() {
        return this.f4609n;
    }

    public int getItemTextAppearanceInactive() {
        return this.m;
    }

    public ColorStateList getItemTextColor() {
        return this.f4607k;
    }

    public int getLabelVisibilityMode() {
        return this.f4602e;
    }

    public j.k getMenu() {
        return this.C;
    }

    public int getSelectedItemId() {
        return this.f4603g;
    }

    public int getSelectedItemPosition() {
        return this.f4604h;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) d.a.a(1, this.C.l().size(), 1).f8249a);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f4605i = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.A = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorDrawable(d());
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z4) {
        this.f4616u = z4;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorEnabled(z4);
            }
        }
    }

    public void setItemActiveIndicatorHeight(int i3) {
        this.f4618w = i3;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorHeight(i3);
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(int i3) {
        this.f4619x = i3;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorMarginHorizontal(i3);
            }
        }
    }

    public void setItemActiveIndicatorResizeable(boolean z4) {
        this.f4621z = z4;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorResizeable(z4);
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(p pVar) {
        this.f4620y = pVar;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorDrawable(d());
            }
        }
    }

    public void setItemActiveIndicatorWidth(int i3) {
        this.f4617v = i3;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorWidth(i3);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.f4610o = drawable;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i3) {
        this.f4612q = i3;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemBackground(i3);
            }
        }
    }

    public void setItemIconSize(int i3) {
        this.f4606j = i3;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setIconSize(i3);
            }
        }
    }

    public void setItemPaddingBottom(int i3) {
        this.f4615t = i3;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemPaddingBottom(i3);
            }
        }
    }

    public void setItemPaddingTop(int i3) {
        this.f4614s = i3;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemPaddingTop(i3);
            }
        }
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f4611p = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemRippleColor(colorStateList);
            }
        }
    }

    public void setItemTextAppearanceActive(int i3) {
        this.f4609n = i3;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceActive(i3);
                ColorStateList colorStateList = this.f4607k;
                if (colorStateList != null) {
                    navigationBarItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(int i3) {
        this.m = i3;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceInactive(i3);
                ColorStateList colorStateList = this.f4607k;
                if (colorStateList != null) {
                    navigationBarItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f4607k = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i3) {
        this.f4602e = i3;
    }

    public void setPresenter(f fVar) {
        this.B = fVar;
    }
}
