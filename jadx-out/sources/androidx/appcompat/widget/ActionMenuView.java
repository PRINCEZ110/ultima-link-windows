package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements j.j, j.z {
    public q A;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public j.k f540p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Context f541q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f542r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f543s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public m f544t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public androidx.appcompat.app.q0 f545u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public j.i f546v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f547w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f548x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f549y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f550z;

    public ActionMenuView(Context context) {
        this(context, null);
    }

    public static p j() {
        p pVar = new p(-2, -2);
        pVar.f910a = false;
        ((LinearLayout.LayoutParams) pVar).gravity = 16;
        return pVar;
    }

    public static p k(ViewGroup.LayoutParams layoutParams) {
        p pVar;
        if (layoutParams == null) {
            return j();
        }
        if (layoutParams instanceof p) {
            p pVar2 = (p) layoutParams;
            pVar = new p(pVar2);
            pVar.f910a = pVar2.f910a;
        } else {
            pVar = new p(layoutParams);
        }
        if (((LinearLayout.LayoutParams) pVar).gravity <= 0) {
            ((LinearLayout.LayoutParams) pVar).gravity = 16;
        }
        return pVar;
    }

    @Override // j.z
    public final void a(j.k kVar) {
        this.f540p = kVar;
    }

    @Override // j.j
    public final boolean c(j.m mVar) {
        return this.f540p.q(mVar, null, 0);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof p;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: f */
    public final /* bridge */ /* synthetic */ y1 generateDefaultLayoutParams() {
        return j();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: g */
    public final y1 generateLayoutParams(AttributeSet attributeSet) {
        return new p(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return j();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return k(layoutParams);
    }

    public Menu getMenu() {
        if (this.f540p == null) {
            Context context = getContext();
            j.k kVar = new j.k(context);
            this.f540p = kVar;
            kVar.f8765e = new a2.b(5, this);
            m mVar = new m(context);
            this.f544t = mVar;
            mVar.m = true;
            mVar.f866n = true;
            j.w oVar = this.f545u;
            if (oVar == null) {
                oVar = new o();
            }
            mVar.f859e = oVar;
            this.f540p.b(mVar, this.f541q);
            m mVar2 = this.f544t;
            mVar2.f861h = this;
            this.f540p = mVar2.f857c;
        }
        return this.f540p;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        m mVar = this.f544t;
        k kVar = mVar.f863j;
        if (kVar != null) {
            return kVar.getDrawable();
        }
        if (mVar.f865l) {
            return mVar.f864k;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f542r;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: h */
    public final /* bridge */ /* synthetic */ y1 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return k(layoutParams);
    }

    public final boolean l(int i3) {
        boolean zA = false;
        if (i3 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i3 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i3);
        if (i3 < getChildCount() && (childAt instanceof n)) {
            zA = ((n) childAt).a();
        }
        return (i3 <= 0 || !(childAt2 instanceof n)) ? zA : ((n) childAt2).c() | zA;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m mVar = this.f544t;
        if (mVar != null) {
            mVar.f(false);
            if (this.f544t.g()) {
                this.f544t.d();
                this.f544t.n();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m mVar = this.f544t;
        if (mVar != null) {
            mVar.d();
            g gVar = mVar.f873u;
            if (gVar == null || !gVar.b()) {
                return;
            }
            gVar.f8828i.dismiss();
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        int width;
        int paddingLeft;
        if (!this.f547w) {
            super.onLayout(z4, i3, i6, i7, i8);
            return;
        }
        int childCount = getChildCount();
        int i9 = (i8 - i6) / 2;
        int dividerWidth = getDividerWidth();
        int i10 = i7 - i3;
        int paddingRight = (i10 - getPaddingRight()) - getPaddingLeft();
        boolean zA = g4.a(this);
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                p pVar = (p) childAt.getLayoutParams();
                if (pVar.f910a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (l(i13)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zA) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) pVar).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) pVar).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i14 = i9 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i14, width, measuredHeight + i14);
                    paddingRight -= measuredWidth;
                    i11 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) pVar).leftMargin) + ((LinearLayout.LayoutParams) pVar).rightMargin;
                    l(i13);
                    i12++;
                }
            }
        }
        if (childCount == 1 && i11 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i15 = (i10 / 2) - (measuredWidth2 / 2);
            int i16 = i9 - (measuredHeight2 / 2);
            childAt2.layout(i15, i16, measuredWidth2 + i15, measuredHeight2 + i16);
            return;
        }
        int i17 = i12 - (i11 ^ 1);
        int iMax = Math.max(0, i17 > 0 ? paddingRight / i17 : 0);
        if (zA) {
            int width2 = getWidth() - getPaddingRight();
            for (int i18 = 0; i18 < childCount; i18++) {
                View childAt3 = getChildAt(i18);
                p pVar2 = (p) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !pVar2.f910a) {
                    int i19 = width2 - ((LinearLayout.LayoutParams) pVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i20 = i9 - (measuredHeight3 / 2);
                    childAt3.layout(i19 - measuredWidth3, i20, i19, measuredHeight3 + i20);
                    width2 = i19 - ((measuredWidth3 + ((LinearLayout.LayoutParams) pVar2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i21 = 0; i21 < childCount; i21++) {
            View childAt4 = getChildAt(i21);
            p pVar3 = (p) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !pVar3.f910a) {
                int i22 = paddingLeft2 + ((LinearLayout.LayoutParams) pVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i23 = i9 - (measuredHeight4 / 2);
                childAt4.layout(i22, i23, i22 + measuredWidth4, measuredHeight4 + i23);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) pVar3).rightMargin + iMax + i22;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v41 */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onMeasure(int i3, int i6) {
        int i7;
        int i8;
        ?? r11;
        int i9;
        int i10;
        j.k kVar;
        boolean z4 = this.f547w;
        boolean z6 = View.MeasureSpec.getMode(i3) == 1073741824;
        this.f547w = z6;
        if (z4 != z6) {
            this.f548x = 0;
        }
        int size = View.MeasureSpec.getSize(i3);
        if (this.f547w && (kVar = this.f540p) != null && size != this.f548x) {
            this.f548x = size;
            kVar.p(true);
        }
        int childCount = getChildCount();
        if (!this.f547w || childCount <= 0) {
            for (int i11 = 0; i11 < childCount; i11++) {
                p pVar = (p) getChildAt(i11).getLayoutParams();
                ((LinearLayout.LayoutParams) pVar).rightMargin = 0;
                ((LinearLayout.LayoutParams) pVar).leftMargin = 0;
            }
            super.onMeasure(i3, i6);
            return;
        }
        int mode = View.MeasureSpec.getMode(i6);
        int size2 = View.MeasureSpec.getSize(i3);
        int size3 = View.MeasureSpec.getSize(i6);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, paddingBottom, -2);
        int i12 = size2 - paddingRight;
        int i13 = this.f549y;
        int i14 = i12 / i13;
        int i15 = i12 % i13;
        if (i14 == 0) {
            setMeasuredDimension(i12, 0);
            return;
        }
        int i16 = (i15 / i14) + i13;
        int childCount2 = getChildCount();
        int iMax = 0;
        int i17 = 0;
        int iMax2 = 0;
        int i18 = 0;
        boolean z7 = false;
        int i19 = 0;
        long j2 = 0;
        while (true) {
            i7 = this.f550z;
            if (i18 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i18);
            int i20 = size3;
            int i21 = paddingBottom;
            if (childAt.getVisibility() == 8) {
                i9 = i16;
            } else {
                boolean z8 = childAt instanceof ActionMenuItemView;
                i17++;
                if (z8) {
                    childAt.setPadding(i7, 0, i7, 0);
                }
                p pVar2 = (p) childAt.getLayoutParams();
                pVar2.f = false;
                pVar2.f912c = 0;
                pVar2.f911b = 0;
                pVar2.f913d = false;
                ((LinearLayout.LayoutParams) pVar2).leftMargin = 0;
                ((LinearLayout.LayoutParams) pVar2).rightMargin = 0;
                pVar2.f914e = z8 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i22 = pVar2.f910a ? 1 : i14;
                p pVar3 = (p) childAt.getLayoutParams();
                int i23 = i14;
                i9 = i16;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i21, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z8 ? (ActionMenuItemView) childAt : null;
                boolean z9 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                boolean z10 = z9;
                if (i22 <= 0 || (z9 && i22 < 2)) {
                    i10 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i9 * i22, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i10 = measuredWidth / i9;
                    if (measuredWidth % i9 != 0) {
                        i10++;
                    }
                    if (z10 && i10 < 2) {
                        i10 = 2;
                    }
                }
                pVar3.f913d = !pVar3.f910a && z10;
                pVar3.f911b = i10;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i10 * i9, 1073741824), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i10);
                if (pVar2.f913d) {
                    i19++;
                }
                if (pVar2.f910a) {
                    z7 = true;
                }
                i14 = i23 - i10;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (i10 == 1) {
                    j2 |= (long) (1 << i18);
                }
            }
            i18++;
            size3 = i20;
            paddingBottom = i21;
            i16 = i9;
        }
        int i24 = size3;
        int i25 = i14;
        int i26 = i16;
        boolean z11 = z7 && i17 == 2;
        int i27 = i25;
        boolean z12 = false;
        while (true) {
            if (i19 <= 0 || i27 <= 0) {
                i8 = iMax;
                break;
            }
            int i28 = Integer.MAX_VALUE;
            long j5 = 0;
            int i29 = 0;
            int i30 = 0;
            while (i30 < childCount2) {
                int i31 = iMax;
                p pVar4 = (p) getChildAt(i30).getLayoutParams();
                boolean z13 = z11;
                if (pVar4.f913d) {
                    int i32 = pVar4.f911b;
                    if (i32 < i28) {
                        j5 = 1 << i30;
                        i28 = i32;
                        i29 = 1;
                    } else if (i32 == i28) {
                        j5 |= 1 << i30;
                        i29++;
                    }
                }
                i30++;
                z11 = z13;
                iMax = i31;
            }
            i8 = iMax;
            boolean z14 = z11;
            j2 |= j5;
            if (i29 > i27) {
                break;
            }
            int i33 = i28 + 1;
            int i34 = 0;
            while (i34 < childCount2) {
                View childAt2 = getChildAt(i34);
                p pVar5 = (p) childAt2.getLayoutParams();
                boolean z15 = z7;
                long j6 = 1 << i34;
                if ((j5 & j6) != 0) {
                    if (z14 && pVar5.f914e) {
                        r11 = 1;
                        r11 = 1;
                        if (i27 == 1) {
                            childAt2.setPadding(i7 + i26, 0, i7, 0);
                        }
                    } else {
                        r11 = 1;
                    }
                    pVar5.f911b += r11;
                    pVar5.f = r11;
                    i27--;
                } else if (pVar5.f911b == i33) {
                    j2 |= j6;
                }
                i34++;
                z7 = z15;
            }
            z11 = z14;
            iMax = i8;
            z12 = true;
        }
        boolean z16 = !z7 && i17 == 1;
        if (i27 > 0 && j2 != 0 && (i27 < i17 - 1 || z16 || iMax2 > 1)) {
            float fBitCount = Long.bitCount(j2);
            if (!z16) {
                if ((j2 & 1) != 0 && !((p) getChildAt(0).getLayoutParams()).f914e) {
                    fBitCount -= 0.5f;
                }
                int i35 = childCount2 - 1;
                if ((j2 & ((long) (1 << i35))) != 0 && !((p) getChildAt(i35).getLayoutParams()).f914e) {
                    fBitCount -= 0.5f;
                }
            }
            int i36 = fBitCount > 0.0f ? (int) ((i27 * i26) / fBitCount) : 0;
            boolean z17 = z12;
            for (int i37 = 0; i37 < childCount2; i37++) {
                if ((j2 & ((long) (1 << i37))) != 0) {
                    View childAt3 = getChildAt(i37);
                    p pVar6 = (p) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        pVar6.f912c = i36;
                        pVar6.f = true;
                        if (i37 == 0 && !pVar6.f914e) {
                            ((LinearLayout.LayoutParams) pVar6).leftMargin = (-i36) / 2;
                        }
                        z17 = true;
                    } else if (pVar6.f910a) {
                        pVar6.f912c = i36;
                        pVar6.f = true;
                        ((LinearLayout.LayoutParams) pVar6).rightMargin = (-i36) / 2;
                        z17 = true;
                    } else {
                        if (i37 != 0) {
                            ((LinearLayout.LayoutParams) pVar6).leftMargin = i36 / 2;
                        }
                        if (i37 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) pVar6).rightMargin = i36 / 2;
                        }
                    }
                }
            }
            z12 = z17;
        }
        if (z12) {
            for (int i38 = 0; i38 < childCount2; i38++) {
                View childAt4 = getChildAt(i38);
                p pVar7 = (p) childAt4.getLayoutParams();
                if (pVar7.f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((pVar7.f911b * i26) + pVar7.f912c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i12, mode != 1073741824 ? i8 : i24);
    }

    public void setExpandedActionViewsExclusive(boolean z4) {
        this.f544t.f870r = z4;
    }

    public void setOnMenuItemClickListener(q qVar) {
        this.A = qVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        m mVar = this.f544t;
        k kVar = mVar.f863j;
        if (kVar != null) {
            kVar.setImageDrawable(drawable);
        } else {
            mVar.f865l = true;
            mVar.f864k = drawable;
        }
    }

    public void setOverflowReserved(boolean z4) {
        this.f543s = z4;
    }

    public void setPopupTheme(int i3) {
        if (this.f542r != i3) {
            this.f542r = i3;
            if (i3 == 0) {
                this.f541q = getContext();
            } else {
                this.f541q = new ContextThemeWrapper(getContext(), i3);
            }
        }
    }

    public void setPresenter(m mVar) {
        this.f544t = mVar;
        mVar.f861h = this;
        this.f540p = mVar.f857c;
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.f549y = (int) (56.0f * f);
        this.f550z = (int) (f * 4.0f);
        this.f541q = context;
        this.f542r = 0;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new p(getContext(), attributeSet);
    }
}
