package androidx.viewpager2.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.emoji2.text.u;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.t0;
import androidx.recyclerview.widget.z0;
import com.bluetrum.fota.OtaConstants;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;
import n0.j0;

/* JADX INFO: loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f2530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f2531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.viewpager2.adapter.c f2532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2534e;
    public final g f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j f2535g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2536h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Parcelable f2537i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public n f2538j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public m f2539k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f f2540l;
    public androidx.viewpager2.adapter.c m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a2.c f2541n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public d f2542o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public z0 f2543p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2544q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2545r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2546s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public u f2547t;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new o();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2548a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2549b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Parcelable f2550c;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f2548a);
            parcel.writeInt(this.f2549b);
            parcel.writeParcelable(this.f2550c, i3);
        }
    }

    public ViewPager2(Context context) {
        super(context);
        this.f2530a = new Rect();
        this.f2531b = new Rect();
        this.f2532c = new androidx.viewpager2.adapter.c();
        this.f2534e = false;
        this.f = new g(0, this);
        this.f2536h = -1;
        this.f2543p = null;
        this.f2544q = false;
        this.f2545r = true;
        this.f2546s = -1;
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        ViewPager2 viewPager2;
        u uVar = new u();
        uVar.f1628d = this;
        int i3 = 9;
        uVar.f1625a = new a2.b(i3, uVar);
        uVar.f1626b = new a2.c(i3, uVar);
        this.f2547t = uVar;
        n nVar = new n(this, context);
        this.f2538j = nVar;
        WeakHashMap weakHashMap = a1.f9068a;
        nVar.setId(j0.a());
        this.f2538j.setDescendantFocusability(131072);
        j jVar = new j(this);
        this.f2535g = jVar;
        this.f2538j.setLayoutManager(jVar);
        int i6 = 1;
        this.f2538j.setScrollingTouchSlop(1);
        int[] iArr = r1.a.f9968a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        if (Build.VERSION.SDK_INT >= 29) {
            viewPager2 = this;
            viewPager2.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        } else {
            viewPager2 = this;
        }
        int i7 = 0;
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
            viewPager2.f2538j.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            n nVar2 = viewPager2.f2538j;
            i iVar = new i();
            if (nVar2.A == null) {
                nVar2.A = new ArrayList();
            }
            nVar2.A.add(iVar);
            f fVar = new f(this);
            viewPager2.f2540l = fVar;
            viewPager2.f2541n = new a2.c(8, fVar);
            m mVar = new m(this);
            viewPager2.f2539k = mVar;
            mVar.a(viewPager2.f2538j);
            viewPager2.f2538j.h(viewPager2.f2540l);
            androidx.viewpager2.adapter.c cVar = new androidx.viewpager2.adapter.c();
            viewPager2.m = cVar;
            viewPager2.f2540l.f2559a = cVar;
            h hVar = new h(this, i7);
            h hVar2 = new h(this, i6);
            ((ArrayList) cVar.f2523b).add(hVar);
            ((ArrayList) viewPager2.m.f2523b).add(hVar2);
            u uVar2 = viewPager2.f2547t;
            n nVar3 = viewPager2.f2538j;
            uVar2.getClass();
            i0.s(nVar3, 2);
            uVar2.f1627c = new g(i6, uVar2);
            ViewPager2 viewPager3 = (ViewPager2) uVar2.f1628d;
            if (i0.c(viewPager3) == 0) {
                i0.s(viewPager3, 1);
            }
            ((ArrayList) viewPager2.m.f2523b).add(viewPager2.f2532c);
            d dVar = new d(viewPager2.f2535g);
            viewPager2.f2542o = dVar;
            ((ArrayList) viewPager2.m.f2523b).add(dVar);
            n nVar4 = viewPager2.f2538j;
            attachViewToParent(nVar4, 0, nVar4.getLayoutParams());
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        t0 adapter;
        if (this.f2536h == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.f2537i;
        if (parcelable != null) {
            if (adapter instanceof androidx.viewpager2.adapter.f) {
                ((androidx.viewpager2.adapter.f) adapter).restoreState(parcelable);
            }
            this.f2537i = null;
        }
        int iMax = Math.max(0, Math.min(this.f2536h, adapter.getItemCount() - 1));
        this.f2533d = iMax;
        this.f2536h = -1;
        this.f2538j.b0(iMax);
        this.f2547t.o();
    }

    public final void c(int i3, boolean z4) {
        Object obj = this.f2541n.f68b;
        d(i3, z4);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i3) {
        return this.f2538j.canScrollHorizontally(i3);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i3) {
        return this.f2538j.canScrollVertically(i3);
    }

    public final void d(int i3, boolean z4) {
        androidx.viewpager2.adapter.c cVar;
        t0 adapter = getAdapter();
        if (adapter == null) {
            if (this.f2536h != -1) {
                this.f2536h = Math.max(i3, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i3, 0), adapter.getItemCount() - 1);
        int i6 = this.f2533d;
        if (iMin == i6 && this.f2540l.f == 0) {
            return;
        }
        if (iMin == i6 && z4) {
            return;
        }
        double d3 = i6;
        this.f2533d = iMin;
        this.f2547t.o();
        f fVar = this.f2540l;
        if (fVar.f != 0) {
            fVar.e();
            e eVar = fVar.f2564g;
            d3 = ((double) eVar.f2556a) + ((double) eVar.f2557b);
        }
        f fVar2 = this.f2540l;
        fVar2.getClass();
        fVar2.f2563e = z4 ? 2 : 3;
        boolean z6 = fVar2.f2566i != iMin;
        fVar2.f2566i = iMin;
        fVar2.c(2);
        if (z6 && (cVar = fVar2.f2559a) != null) {
            cVar.onPageSelected(iMin);
        }
        if (!z4) {
            this.f2538j.b0(iMin);
            return;
        }
        double d7 = iMin;
        if (Math.abs(d7 - d3) <= 3.0d) {
            this.f2538j.d0(iMin);
            return;
        }
        this.f2538j.b0(d7 > d3 ? iMin - 3 : iMin + 3);
        n nVar = this.f2538j;
        nVar.post(new a3.m(iMin, nVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i3 = ((SavedState) parcelable).f2548a;
            sparseArray.put(this.f2538j.getId(), sparseArray.get(i3));
            sparseArray.remove(i3);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        b();
    }

    public final void e() {
        m mVar = this.f2539k;
        if (mVar == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewE = mVar.e(this.f2535g);
        if (viewE == null) {
            return;
        }
        this.f2535g.getClass();
        int iE = d1.E(viewE);
        if (iE != this.f2533d && getScrollState() == 0) {
            this.m.onPageSelected(iE);
        }
        this.f2534e = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        this.f2547t.getClass();
        this.f2547t.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public t0 getAdapter() {
        return this.f2538j.getAdapter();
    }

    public int getCurrentItem() {
        return this.f2533d;
    }

    public int getItemDecorationCount() {
        return this.f2538j.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f2546s;
    }

    public int getOrientation() {
        return this.f2535g.f1983p;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        n nVar = this.f2538j;
        if (getOrientation() == 0) {
            height = nVar.getWidth() - nVar.getPaddingLeft();
            paddingBottom = nVar.getPaddingRight();
        } else {
            height = nVar.getHeight() - nVar.getPaddingTop();
            paddingBottom = nVar.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f2540l.f;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int itemCount;
        int itemCount2;
        int itemCount3;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ViewPager2 viewPager2 = (ViewPager2) this.f2547t.f1628d;
        if (viewPager2.getAdapter() == null) {
            itemCount = 0;
            itemCount2 = 0;
        } else if (viewPager2.getOrientation() == 1) {
            itemCount = viewPager2.getAdapter().getItemCount();
            itemCount2 = 0;
        } else {
            itemCount2 = viewPager2.getAdapter().getItemCount();
            itemCount = 0;
        }
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) d.a.a(itemCount, itemCount2, 0).f8249a);
        t0 adapter = viewPager2.getAdapter();
        if (adapter == null || (itemCount3 = adapter.getItemCount()) == 0 || !viewPager2.f2545r) {
            return;
        }
        if (viewPager2.f2533d > 0) {
            accessibilityNodeInfo.addAction(8192);
        }
        if (viewPager2.f2533d < itemCount3 - 1) {
            accessibilityNodeInfo.addAction(OtaConstants.DEFAULT_BLOCK_SIZE);
        }
        accessibilityNodeInfo.setScrollable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        int measuredWidth = this.f2538j.getMeasuredWidth();
        int measuredHeight = this.f2538j.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.f2530a;
        rect.left = paddingLeft;
        rect.right = (i7 - i3) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i8 - i6) - getPaddingBottom();
        Rect rect2 = this.f2531b;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.f2538j.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.f2534e) {
            e();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i6) {
        measureChild(this.f2538j, i3, i6);
        int measuredWidth = this.f2538j.getMeasuredWidth();
        int measuredHeight = this.f2538j.getMeasuredHeight();
        int measuredState = this.f2538j.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + measuredHeight;
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i3, measuredState), View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i6, measuredState << 16));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f2536h = savedState.f2549b;
        this.f2537i = savedState.f2550c;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f2548a = this.f2538j.getId();
        int i3 = this.f2536h;
        if (i3 == -1) {
            i3 = this.f2533d;
        }
        savedState.f2549b = i3;
        Parcelable parcelable = this.f2537i;
        if (parcelable != null) {
            savedState.f2550c = parcelable;
            return savedState;
        }
        Object adapter = this.f2538j.getAdapter();
        if (adapter instanceof androidx.viewpager2.adapter.f) {
            savedState.f2550c = ((androidx.viewpager2.adapter.f) adapter).saveState();
        }
        return savedState;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i3, Bundle bundle) {
        this.f2547t.getClass();
        if (i3 != 8192 && i3 != 4096) {
            return super.performAccessibilityAction(i3, bundle);
        }
        u uVar = this.f2547t;
        ViewPager2 viewPager2 = (ViewPager2) uVar.f1628d;
        if (i3 != 8192 && i3 != 4096) {
            throw new IllegalStateException();
        }
        int currentItem = i3 == 8192 ? viewPager2.getCurrentItem() - 1 : viewPager2.getCurrentItem() + 1;
        ViewPager2 viewPager3 = (ViewPager2) uVar.f1628d;
        if (viewPager3.f2545r) {
            viewPager3.d(currentItem, true);
        }
        return true;
    }

    public void setAdapter(t0 t0Var) {
        t0 adapter = this.f2538j.getAdapter();
        u uVar = this.f2547t;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver((g) uVar.f1627c);
        } else {
            uVar.getClass();
        }
        g gVar = this.f;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(gVar);
        }
        this.f2538j.setAdapter(t0Var);
        this.f2533d = 0;
        b();
        u uVar2 = this.f2547t;
        uVar2.o();
        if (t0Var != null) {
            t0Var.registerAdapterDataObserver((g) uVar2.f1627c);
        }
        if (t0Var != null) {
            t0Var.registerAdapterDataObserver(gVar);
        }
    }

    public void setCurrentItem(int i3) {
        c(i3, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i3) {
        super.setLayoutDirection(i3);
        this.f2547t.o();
    }

    public void setOffscreenPageLimit(int i3) {
        if (i3 < 1 && i3 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f2546s = i3;
        this.f2538j.requestLayout();
    }

    public void setOrientation(int i3) {
        this.f2535g.Y0(i3);
        this.f2547t.o();
    }

    public void setPageTransformer(l lVar) {
        if (lVar != null) {
            if (!this.f2544q) {
                this.f2543p = this.f2538j.getItemAnimator();
                this.f2544q = true;
            }
            this.f2538j.setItemAnimator(null);
        } else if (this.f2544q) {
            this.f2538j.setItemAnimator(this.f2543p);
            this.f2543p = null;
            this.f2544q = false;
        }
        d dVar = this.f2542o;
        if (lVar == dVar.f2555b) {
            return;
        }
        dVar.f2555b = lVar;
        if (lVar == null) {
            return;
        }
        f fVar = this.f2540l;
        fVar.e();
        e eVar = fVar.f2564g;
        double d3 = ((double) eVar.f2556a) + ((double) eVar.f2557b);
        int i3 = (int) d3;
        float f = (float) (d3 - ((double) i3));
        this.f2542o.onPageScrolled(i3, f, Math.round(getPageSize() * f));
    }

    public void setUserInputEnabled(boolean z4) {
        this.f2545r = z4;
        this.f2547t.o();
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2530a = new Rect();
        this.f2531b = new Rect();
        this.f2532c = new androidx.viewpager2.adapter.c();
        this.f2534e = false;
        this.f = new g(0, this);
        this.f2536h = -1;
        this.f2543p = null;
        this.f2544q = false;
        this.f2545r = true;
        this.f2546s = -1;
        a(context, attributeSet);
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f2530a = new Rect();
        this.f2531b = new Rect();
        this.f2532c = new androidx.viewpager2.adapter.c();
        this.f2534e = false;
        this.f = new g(0, this);
        this.f2536h = -1;
        this.f2543p = null;
        this.f2544q = false;
        this.f2545r = true;
        this.f2546s = -1;
        a(context, attributeSet);
    }
}
