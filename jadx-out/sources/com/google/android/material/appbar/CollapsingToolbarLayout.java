package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import b4.f;
import b4.g;
import b4.h;
import b4.l;
import com.google.android.material.internal.d0;
import com.yscoco.kanha.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n0.a1;
import n0.g2;
import n0.i0;
import n0.j0;
import n0.l0;
import n0.m0;
import n0.o0;

/* JADX INFO: loaded from: classes.dex */
public class CollapsingToolbarLayout extends FrameLayout {
    public g2 A;
    public int B;
    public boolean C;
    public int D;
    public boolean E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ViewGroup f3950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f3951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f3952e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3953g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3954h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3955i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Rect f3956j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.material.internal.c f3957k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final n4.a f3958l;
    public boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3959n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Drawable f3960o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f3961p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3962q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3963r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ValueAnimator f3964s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f3965t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TimeInterpolator f3966u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TimeInterpolator f3967v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f3968w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public g f3969x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f3970y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f3971z;

    public CollapsingToolbarLayout(Context context) {
        this(context, null);
    }

    public static l b(View view) {
        l lVar = (l) view.getTag(R.id.view_offset_helper);
        if (lVar != null) {
            return lVar;
        }
        l lVar2 = new l(view);
        view.setTag(R.id.view_offset_helper, lVar2);
        return lVar2;
    }

    public final void a() {
        if (this.f3948a) {
            ViewGroup viewGroup = null;
            this.f3950c = null;
            this.f3951d = null;
            int i3 = this.f3949b;
            if (i3 != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i3);
                this.f3950c = viewGroup2;
                if (viewGroup2 != null) {
                    ViewParent parent = viewGroup2.getParent();
                    View view = viewGroup2;
                    while (parent != this && parent != null) {
                        if (parent instanceof View) {
                            view = (View) parent;
                        }
                        parent = parent.getParent();
                        view = view;
                    }
                    this.f3951d = view;
                }
            }
            if (this.f3950c == null) {
                int childCount = getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = getChildAt(i6);
                    if ((childAt instanceof Toolbar) || (childAt instanceof android.widget.Toolbar)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                }
                this.f3950c = viewGroup;
            }
            c();
            this.f3948a = false;
        }
    }

    public final void c() {
        View view;
        if (!this.m && (view = this.f3952e) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f3952e);
            }
        }
        if (!this.m || this.f3950c == null) {
            return;
        }
        if (this.f3952e == null) {
            this.f3952e = new View(getContext());
        }
        if (this.f3952e.getParent() == null) {
            this.f3950c.addView(this.f3952e, -1, -1);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof f;
    }

    public final void d() {
        if (this.f3960o == null && this.f3961p == null) {
            return;
        }
        setScrimsShown(getHeight() + this.f3970y < getScrimVisibleHeightTrigger());
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        a();
        if (this.f3950c == null && (drawable = this.f3960o) != null && this.f3962q > 0) {
            drawable.mutate().setAlpha(this.f3962q);
            this.f3960o.draw(canvas);
        }
        if (this.m && this.f3959n) {
            ViewGroup viewGroup = this.f3950c;
            com.google.android.material.internal.c cVar = this.f3957k;
            if (viewGroup == null || this.f3960o == null || this.f3962q <= 0 || this.f3971z != 1 || cVar.f4457b >= cVar.f4463e) {
                cVar.d(canvas);
            } else {
                int iSave = canvas.save();
                canvas.clipRect(this.f3960o.getBounds(), Region.Op.DIFFERENCE);
                cVar.d(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        if (this.f3961p == null || this.f3962q <= 0) {
            return;
        }
        g2 g2Var = this.A;
        int iD = g2Var != null ? g2Var.d() : 0;
        if (iD > 0) {
            this.f3961p.setBounds(0, -this.f3970y, getWidth(), iD - this.f3970y);
            this.f3961p.mutate().setAlpha(this.f3962q);
            this.f3961p.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j2) {
        boolean z4;
        View view2;
        Drawable drawable = this.f3960o;
        if (drawable == null || this.f3962q <= 0 || ((view2 = this.f3951d) == null || view2 == this ? view != this.f3950c : view != view2)) {
            z4 = false;
        } else {
            int width = getWidth();
            int height = getHeight();
            if (this.f3971z == 1 && view != null && this.m) {
                height = view.getBottom();
            }
            drawable.setBounds(0, 0, width, height);
            this.f3960o.mutate().setAlpha(this.f3962q);
            this.f3960o.draw(canvas);
            z4 = true;
        }
        return super.drawChild(canvas, view, j2) || z4;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        ColorStateList colorStateList;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f3961p;
        boolean z4 = false;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f3960o;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        com.google.android.material.internal.c cVar = this.f3957k;
        if (cVar != null) {
            cVar.R = drawableState;
            ColorStateList colorStateList2 = cVar.f4480o;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = cVar.f4478n) != null && colorStateList.isStateful())) {
                cVar.i(false);
                z4 = true;
            }
            state |= z4;
        }
        if (state) {
            invalidate();
        }
    }

    public final void e(int i3, int i6, int i7, int i8, boolean z4) {
        View view;
        int titleMarginBottom;
        int titleMarginEnd;
        int titleMarginTop;
        if (!this.m || (view = this.f3952e) == null) {
            return;
        }
        WeakHashMap weakHashMap = a1.f9068a;
        int titleMarginStart = 0;
        boolean z6 = l0.b(view) && this.f3952e.getVisibility() == 0;
        this.f3959n = z6;
        if (z6 || z4) {
            boolean z7 = j0.d(this) == 1;
            View view2 = this.f3951d;
            if (view2 == null) {
                view2 = this.f3950c;
            }
            int height = ((getHeight() - b(view2).f2673b) - view2.getHeight()) - ((FrameLayout.LayoutParams) ((f) view2.getLayoutParams())).bottomMargin;
            View view3 = this.f3952e;
            Rect rect = this.f3956j;
            com.google.android.material.internal.d.a(this, view3, rect);
            ViewGroup viewGroup = this.f3950c;
            if (viewGroup instanceof Toolbar) {
                Toolbar toolbar = (Toolbar) viewGroup;
                titleMarginStart = toolbar.getTitleMarginStart();
                titleMarginEnd = toolbar.getTitleMarginEnd();
                titleMarginTop = toolbar.getTitleMarginTop();
                titleMarginBottom = toolbar.getTitleMarginBottom();
            } else if (viewGroup instanceof android.widget.Toolbar) {
                android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
                titleMarginStart = toolbar2.getTitleMarginStart();
                titleMarginEnd = toolbar2.getTitleMarginEnd();
                titleMarginTop = toolbar2.getTitleMarginTop();
                titleMarginBottom = toolbar2.getTitleMarginBottom();
            } else {
                titleMarginBottom = 0;
                titleMarginEnd = 0;
                titleMarginTop = 0;
            }
            int i9 = rect.left + (z7 ? titleMarginEnd : titleMarginStart);
            int i10 = rect.top + height + titleMarginTop;
            int i11 = rect.right;
            if (!z7) {
                titleMarginStart = titleMarginEnd;
            }
            int i12 = i11 - titleMarginStart;
            int i13 = (rect.bottom + height) - titleMarginBottom;
            com.google.android.material.internal.c cVar = this.f3957k;
            Rect rect2 = cVar.f4468h;
            if (rect2.left != i9 || rect2.top != i10 || rect2.right != i12 || rect2.bottom != i13) {
                rect2.set(i9, i10, i12, i13);
                cVar.S = true;
            }
            int i14 = z7 ? this.f3954h : this.f;
            int i15 = rect.top + this.f3953g;
            int i16 = (i7 - i3) - (z7 ? this.f : this.f3954h);
            int i17 = (i8 - i6) - this.f3955i;
            Rect rect3 = cVar.f4466g;
            if (rect3.left != i14 || rect3.top != i15 || rect3.right != i16 || rect3.bottom != i17) {
                rect3.set(i14, i15, i16, i17);
                cVar.S = true;
            }
            cVar.i(z4);
        }
    }

    public final void f() {
        CharSequence title;
        if (this.f3950c != null && this.m && TextUtils.isEmpty(this.f3957k.G)) {
            ViewGroup viewGroup = this.f3950c;
            if (viewGroup instanceof Toolbar) {
                title = ((Toolbar) viewGroup).getTitle();
            } else {
                title = viewGroup instanceof android.widget.Toolbar ? ((android.widget.Toolbar) viewGroup).getTitle() : null;
            }
            setTitle(title);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        f fVar = new f(-1, -1);
        fVar.f2658a = 0;
        fVar.f2659b = 0.5f;
        return fVar;
    }

    public int getCollapsedTitleGravity() {
        return this.f3957k.f4473k;
    }

    public float getCollapsedTitleTextSize() {
        return this.f3957k.m;
    }

    public Typeface getCollapsedTitleTypeface() {
        Typeface typeface = this.f3957k.f4491w;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public Drawable getContentScrim() {
        return this.f3960o;
    }

    public int getExpandedTitleGravity() {
        return this.f3957k.f4471j;
    }

    public int getExpandedTitleMarginBottom() {
        return this.f3955i;
    }

    public int getExpandedTitleMarginEnd() {
        return this.f3954h;
    }

    public int getExpandedTitleMarginStart() {
        return this.f;
    }

    public int getExpandedTitleMarginTop() {
        return this.f3953g;
    }

    public float getExpandedTitleTextSize() {
        return this.f3957k.f4475l;
    }

    public Typeface getExpandedTitleTypeface() {
        Typeface typeface = this.f3957k.f4494z;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public int getHyphenationFrequency() {
        return this.f3957k.f4485q0;
    }

    public int getLineCount() {
        StaticLayout staticLayout = this.f3957k.i0;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    public float getLineSpacingAdd() {
        return this.f3957k.i0.getSpacingAdd();
    }

    public float getLineSpacingMultiplier() {
        return this.f3957k.i0.getSpacingMultiplier();
    }

    public int getMaxLines() {
        return this.f3957k.f4479n0;
    }

    public int getScrimAlpha() {
        return this.f3962q;
    }

    public long getScrimAnimationDuration() {
        return this.f3965t;
    }

    public int getScrimVisibleHeightTrigger() {
        int i3 = this.f3968w;
        if (i3 >= 0) {
            return i3 + this.B + this.D;
        }
        g2 g2Var = this.A;
        int iD = g2Var != null ? g2Var.d() : 0;
        WeakHashMap weakHashMap = a1.f9068a;
        int iD2 = i0.d(this);
        return iD2 > 0 ? Math.min((iD2 * 2) + iD, getHeight()) : getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.f3961p;
    }

    public CharSequence getTitle() {
        if (this.m) {
            return this.f3957k.G;
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.f3971z;
    }

    public TimeInterpolator getTitlePositionInterpolator() {
        return this.f3957k.V;
    }

    public TextUtils.TruncateAt getTitleTextEllipsize() {
        return this.f3957k.F;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (this.f3971z == 1) {
                appBarLayout.setLiftOnScroll(false);
            }
            WeakHashMap weakHashMap = a1.f9068a;
            setFitsSystemWindows(i0.b(appBarLayout));
            if (this.f3969x == null) {
                this.f3969x = new g(this);
            }
            g gVar = this.f3969x;
            if (appBarLayout.f3923h == null) {
                appBarLayout.f3923h = new ArrayList();
            }
            if (gVar != null && !appBarLayout.f3923h.contains(gVar)) {
                appBarLayout.f3923h.add(gVar);
            }
            m0.c(this);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f3957k.h(configuration);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        ViewParent parent = getParent();
        g gVar = this.f3969x;
        if (gVar != null && (parent instanceof AppBarLayout) && (arrayList = ((AppBarLayout) parent).f3923h) != null) {
            arrayList.remove(gVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        super.onLayout(z4, i3, i6, i7, i8);
        g2 g2Var = this.A;
        if (g2Var != null) {
            int iD = g2Var.d();
            int childCount = getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = getChildAt(i9);
                WeakHashMap weakHashMap = a1.f9068a;
                if (!i0.b(childAt) && childAt.getTop() < iD) {
                    childAt.offsetTopAndBottom(iD);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i10 = 0; i10 < childCount2; i10++) {
            l lVarB = b(getChildAt(i10));
            View view = lVarB.f2672a;
            lVarB.f2673b = view.getTop();
            lVarB.f2674c = view.getLeft();
        }
        e(i3, i6, i7, i8, false);
        f();
        d();
        int childCount3 = getChildCount();
        for (int i11 = 0; i11 < childCount3; i11++) {
            b(getChildAt(i11)).a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007f  */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i3, int i6) {
        CollapsingToolbarLayout collapsingToolbarLayout;
        int measuredHeight;
        int measuredHeight2;
        a();
        super.onMeasure(i3, i6);
        int mode = View.MeasureSpec.getMode(i6);
        g2 g2Var = this.A;
        int iD = g2Var != null ? g2Var.d() : 0;
        if ((mode == 0 || this.C) && iD > 0) {
            this.B = iD;
            super.onMeasure(i3, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + iD, 1073741824));
        }
        if (this.E) {
            com.google.android.material.internal.c cVar = this.f3957k;
            if (cVar.f4479n0 > 1) {
                f();
                collapsingToolbarLayout = this;
                collapsingToolbarLayout.e(0, 0, getMeasuredWidth(), getMeasuredHeight(), true);
                int i7 = cVar.f4482p;
                if (i7 > 1) {
                    TextPaint textPaint = cVar.U;
                    textPaint.setTextSize(cVar.f4475l);
                    textPaint.setTypeface(cVar.f4494z);
                    textPaint.setLetterSpacing(cVar.f4467g0);
                    collapsingToolbarLayout.D = (i7 - 1) * Math.round(textPaint.descent() + (-textPaint.ascent()));
                    super.onMeasure(i3, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + collapsingToolbarLayout.D, 1073741824));
                }
            } else {
                collapsingToolbarLayout = this;
            }
        } else {
            collapsingToolbarLayout = this;
        }
        ViewGroup viewGroup = collapsingToolbarLayout.f3950c;
        if (viewGroup != null) {
            View view = collapsingToolbarLayout.f3951d;
            if (view == null || view == collapsingToolbarLayout) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    measuredHeight = viewGroup.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                } else {
                    measuredHeight = viewGroup.getMeasuredHeight();
                }
                setMinimumHeight(measuredHeight);
                return;
            }
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                measuredHeight2 = view.getMeasuredHeight() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
            } else {
                measuredHeight2 = view.getMeasuredHeight();
            }
            setMinimumHeight(measuredHeight2);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i6, int i7, int i8) {
        super.onSizeChanged(i3, i6, i7, i8);
        Drawable drawable = this.f3960o;
        if (drawable != null) {
            ViewGroup viewGroup = this.f3950c;
            if (this.f3971z == 1 && viewGroup != null && this.m) {
                i6 = viewGroup.getBottom();
            }
            drawable.setBounds(0, 0, i3, i6);
        }
    }

    public void setCollapsedTitleGravity(int i3) {
        this.f3957k.l(i3);
    }

    public void setCollapsedTitleTextAppearance(int i3) {
        this.f3957k.k(i3);
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        com.google.android.material.internal.c cVar = this.f3957k;
        if (cVar.f4480o != colorStateList) {
            cVar.f4480o = colorStateList;
            cVar.i(false);
        }
    }

    public void setCollapsedTitleTextSize(float f) {
        com.google.android.material.internal.c cVar = this.f3957k;
        if (cVar.m != f) {
            cVar.m = f;
            cVar.i(false);
        }
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        com.google.android.material.internal.c cVar = this.f3957k;
        if (cVar.m(typeface)) {
            cVar.i(false);
        }
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.f3960o;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f3960o = drawableMutate;
            if (drawableMutate != null) {
                int width = getWidth();
                int height = getHeight();
                ViewGroup viewGroup = this.f3950c;
                if (this.f3971z == 1 && viewGroup != null && this.m) {
                    height = viewGroup.getBottom();
                }
                drawableMutate.setBounds(0, 0, width, height);
                this.f3960o.setCallback(this);
                this.f3960o.setAlpha(this.f3962q);
            }
            WeakHashMap weakHashMap = a1.f9068a;
            i0.k(this);
        }
    }

    public void setContentScrimColor(int i3) {
        setContentScrim(new ColorDrawable(i3));
    }

    public void setContentScrimResource(int i3) {
        setContentScrim(c0.c.b(getContext(), i3));
    }

    public void setExpandedTitleColor(int i3) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i3));
    }

    public void setExpandedTitleGravity(int i3) {
        com.google.android.material.internal.c cVar = this.f3957k;
        if (cVar.f4471j != i3) {
            cVar.f4471j = i3;
            cVar.i(false);
        }
    }

    public void setExpandedTitleMarginBottom(int i3) {
        this.f3955i = i3;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i3) {
        this.f3954h = i3;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i3) {
        this.f = i3;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i3) {
        this.f3953g = i3;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i3) {
        this.f3957k.n(i3);
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList) {
        com.google.android.material.internal.c cVar = this.f3957k;
        if (cVar.f4478n != colorStateList) {
            cVar.f4478n = colorStateList;
            cVar.i(false);
        }
    }

    public void setExpandedTitleTextSize(float f) {
        com.google.android.material.internal.c cVar = this.f3957k;
        if (cVar.f4475l != f) {
            cVar.f4475l = f;
            cVar.i(false);
        }
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        com.google.android.material.internal.c cVar = this.f3957k;
        if (cVar.o(typeface)) {
            cVar.i(false);
        }
    }

    public void setExtraMultilineHeightEnabled(boolean z4) {
        this.E = z4;
    }

    public void setForceApplySystemWindowInsetTop(boolean z4) {
        this.C = z4;
    }

    public void setHyphenationFrequency(int i3) {
        this.f3957k.f4485q0 = i3;
    }

    public void setLineSpacingAdd(float f) {
        this.f3957k.f4481o0 = f;
    }

    public void setLineSpacingMultiplier(float f) {
        this.f3957k.f4483p0 = f;
    }

    public void setMaxLines(int i3) {
        com.google.android.material.internal.c cVar = this.f3957k;
        if (i3 != cVar.f4479n0) {
            cVar.f4479n0 = i3;
            Bitmap bitmap = cVar.K;
            if (bitmap != null) {
                bitmap.recycle();
                cVar.K = null;
            }
            cVar.i(false);
        }
    }

    public void setRtlTextDirectionHeuristicsEnabled(boolean z4) {
        this.f3957k.J = z4;
    }

    public void setScrimAlpha(int i3) {
        ViewGroup viewGroup;
        if (i3 != this.f3962q) {
            if (this.f3960o != null && (viewGroup = this.f3950c) != null) {
                WeakHashMap weakHashMap = a1.f9068a;
                i0.k(viewGroup);
            }
            this.f3962q = i3;
            WeakHashMap weakHashMap2 = a1.f9068a;
            i0.k(this);
        }
    }

    public void setScrimAnimationDuration(long j2) {
        this.f3965t = j2;
    }

    public void setScrimVisibleHeightTrigger(int i3) {
        if (this.f3968w != i3) {
            this.f3968w = i3;
            d();
        }
    }

    public void setScrimsShown(boolean z4) {
        WeakHashMap weakHashMap = a1.f9068a;
        int i3 = 0;
        boolean z6 = l0.c(this) && !isInEditMode();
        if (this.f3963r != z4) {
            if (z6) {
                int i6 = z4 ? 255 : 0;
                a();
                ValueAnimator valueAnimator = this.f3964s;
                if (valueAnimator == null) {
                    ValueAnimator valueAnimator2 = new ValueAnimator();
                    this.f3964s = valueAnimator2;
                    valueAnimator2.setInterpolator(i6 > this.f3962q ? this.f3966u : this.f3967v);
                    this.f3964s.addUpdateListener(new b4.e(i3, this));
                } else if (valueAnimator.isRunning()) {
                    this.f3964s.cancel();
                }
                this.f3964s.setDuration(this.f3965t);
                this.f3964s.setIntValues(this.f3962q, i6);
                this.f3964s.start();
            } else {
                setScrimAlpha(z4 ? 255 : 0);
            }
            this.f3963r = z4;
        }
    }

    public void setStaticLayoutBuilderConfigurer(h hVar) {
        com.google.android.material.internal.c cVar = this.f3957k;
        if (hVar != null) {
            cVar.i(true);
        } else {
            cVar.getClass();
        }
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.f3961p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f3961p = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f3961p.setState(getDrawableState());
                }
                Drawable drawable3 = this.f3961p;
                WeakHashMap weakHashMap = a1.f9068a;
                f0.c.b(drawable3, j0.d(this));
                this.f3961p.setVisible(getVisibility() == 0, false);
                this.f3961p.setCallback(this);
                this.f3961p.setAlpha(this.f3962q);
            }
            WeakHashMap weakHashMap2 = a1.f9068a;
            i0.k(this);
        }
    }

    public void setStatusBarScrimColor(int i3) {
        setStatusBarScrim(new ColorDrawable(i3));
    }

    public void setStatusBarScrimResource(int i3) {
        setStatusBarScrim(c0.c.b(getContext(), i3));
    }

    public void setTitle(CharSequence charSequence) {
        com.google.android.material.internal.c cVar = this.f3957k;
        if (charSequence == null || !TextUtils.equals(cVar.G, charSequence)) {
            cVar.G = charSequence;
            cVar.H = null;
            Bitmap bitmap = cVar.K;
            if (bitmap != null) {
                bitmap.recycle();
                cVar.K = null;
            }
            cVar.i(false);
        }
        setContentDescription(getTitle());
    }

    public void setTitleCollapseMode(int i3) {
        this.f3971z = i3;
        boolean z4 = i3 == 1;
        this.f3957k.f4459c = z4;
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (this.f3971z == 1) {
                appBarLayout.setLiftOnScroll(false);
            }
        }
        if (z4 && this.f3960o == null) {
            float dimension = getResources().getDimension(R.dimen.design_appbar_elevation);
            n4.a aVar = this.f3958l;
            setContentScrimColor(aVar.a(aVar.f9269d, dimension));
        }
    }

    public void setTitleEllipsize(TextUtils.TruncateAt truncateAt) {
        com.google.android.material.internal.c cVar = this.f3957k;
        cVar.F = truncateAt;
        cVar.i(false);
    }

    public void setTitleEnabled(boolean z4) {
        if (z4 != this.m) {
            this.m = z4;
            setContentDescription(getTitle());
            c();
            requestLayout();
        }
    }

    public void setTitlePositionInterpolator(TimeInterpolator timeInterpolator) {
        com.google.android.material.internal.c cVar = this.f3957k;
        cVar.V = timeInterpolator;
        cVar.i(false);
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        boolean z4 = i3 == 0;
        Drawable drawable = this.f3961p;
        if (drawable != null && drawable.isVisible() != z4) {
            this.f3961p.setVisible(z4, false);
        }
        Drawable drawable2 = this.f3960o;
        if (drawable2 == null || drawable2.isVisible() == z4) {
            return;
        }
        this.f3960o.setVisible(z4, false);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f3960o || drawable == this.f3961p;
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.collapsingToolbarLayoutStyle);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        f fVar = new f(context, attributeSet);
        fVar.f2658a = 0;
        fVar.f2659b = 0.5f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z3.a.f11180o);
        fVar.f2658a = typedArrayObtainStyledAttributes.getInt(0, 0);
        fVar.f2659b = typedArrayObtainStyledAttributes.getFloat(1, 0.5f);
        typedArrayObtainStyledAttributes.recycle();
        return fVar;
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i3) {
        int i6;
        ColorStateList colorStateListQ;
        ColorStateList colorStateListQ2;
        TextUtils.TruncateAt truncateAt;
        super(d5.a.a(context, attributeSet, i3, R.style.Widget_Design_CollapsingToolbar), attributeSet, i3);
        this.f3948a = true;
        this.f3956j = new Rect();
        this.f3968w = -1;
        this.B = 0;
        this.D = 0;
        Context context2 = getContext();
        com.google.android.material.internal.c cVar = new com.google.android.material.internal.c(this);
        this.f3957k = cVar;
        cVar.W = a4.a.f176e;
        cVar.i(false);
        cVar.J = false;
        this.f3958l = new n4.a(context2);
        d0.b(context2, attributeSet, i3, R.style.Widget_Design_CollapsingToolbar);
        int[] iArr = z3.a.f11179n;
        d0.c(context2, attributeSet, iArr, i3, R.style.Widget_Design_CollapsingToolbar, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i3, R.style.Widget_Design_CollapsingToolbar);
        int i7 = typedArrayObtainStyledAttributes.getInt(4, 8388691);
        if (cVar.f4471j != i7) {
            cVar.f4471j = i7;
            cVar.i(false);
        }
        cVar.l(typedArrayObtainStyledAttributes.getInt(0, 8388627));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
        this.f3955i = dimensionPixelSize;
        this.f3954h = dimensionPixelSize;
        this.f3953g = dimensionPixelSize;
        this.f = dimensionPixelSize;
        if (typedArrayObtainStyledAttributes.hasValue(8)) {
            this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            this.f3954h = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(9)) {
            this.f3953g = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.f3955i = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
        }
        this.m = typedArrayObtainStyledAttributes.getBoolean(20, true);
        setTitle(typedArrayObtainStyledAttributes.getText(18));
        cVar.n(R.style.TextAppearance_Design_CollapsingToolbar_Expanded);
        cVar.k(R.style.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (typedArrayObtainStyledAttributes.hasValue(10)) {
            cVar.n(typedArrayObtainStyledAttributes.getResourceId(10, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            cVar.k(typedArrayObtainStyledAttributes.getResourceId(1, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(22)) {
            int i8 = typedArrayObtainStyledAttributes.getInt(22, -1);
            if (i8 == 0) {
                truncateAt = TextUtils.TruncateAt.START;
            } else if (i8 == 1) {
                truncateAt = TextUtils.TruncateAt.MIDDLE;
            } else if (i8 != 3) {
                truncateAt = TextUtils.TruncateAt.END;
            } else {
                truncateAt = TextUtils.TruncateAt.MARQUEE;
            }
            setTitleEllipsize(truncateAt);
        }
        int i9 = 11;
        if (typedArrayObtainStyledAttributes.hasValue(11) && cVar.f4478n != (colorStateListQ2 = u3.f.q(context2, typedArrayObtainStyledAttributes, 11))) {
            cVar.f4478n = colorStateListQ2;
            cVar.i(false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(2) && cVar.f4480o != (colorStateListQ = u3.f.q(context2, typedArrayObtainStyledAttributes, 2))) {
            cVar.f4480o = colorStateListQ;
            cVar.i(false);
        }
        this.f3968w = typedArrayObtainStyledAttributes.getDimensionPixelSize(16, -1);
        if (typedArrayObtainStyledAttributes.hasValue(14) && (i6 = typedArrayObtainStyledAttributes.getInt(14, 1)) != cVar.f4479n0) {
            cVar.f4479n0 = i6;
            Bitmap bitmap = cVar.K;
            if (bitmap != null) {
                bitmap.recycle();
                cVar.K = null;
            }
            cVar.i(false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            cVar.V = AnimationUtils.loadInterpolator(context2, typedArrayObtainStyledAttributes.getResourceId(21, 0));
            cVar.i(false);
        }
        this.f3965t = typedArrayObtainStyledAttributes.getInt(15, 600);
        this.f3966u = no.nordicsemi.android.support.v18.scanner.b.g0(context2, R.attr.motionEasingStandardInterpolator, a4.a.f174c);
        this.f3967v = no.nordicsemi.android.support.v18.scanner.b.g0(context2, R.attr.motionEasingStandardInterpolator, a4.a.f175d);
        setContentScrim(typedArrayObtainStyledAttributes.getDrawable(3));
        setStatusBarScrim(typedArrayObtainStyledAttributes.getDrawable(17));
        setTitleCollapseMode(typedArrayObtainStyledAttributes.getInt(19, 0));
        this.f3949b = typedArrayObtainStyledAttributes.getResourceId(23, -1);
        this.C = typedArrayObtainStyledAttributes.getBoolean(13, false);
        this.E = typedArrayObtainStyledAttributes.getBoolean(12, false);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(false);
        a2.b bVar = new a2.b(i9, this);
        WeakHashMap weakHashMap = a1.f9068a;
        o0.u(this, bVar);
    }

    public void setCollapsedTitleTextColor(int i3) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i3));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        f fVar = new f(-1, -1);
        fVar.f2658a = 0;
        fVar.f2659b = 0.5f;
        return fVar;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        f fVar = new f(layoutParams);
        fVar.f2658a = 0;
        fVar.f2659b = 0.5f;
        return fVar;
    }
}
