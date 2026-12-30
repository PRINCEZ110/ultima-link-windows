package com.google.android.material.tabs;

import android.R;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.p;
import androidx.viewpager.widget.ViewPager;
import c5.g;
import c5.h;
import com.google.android.material.internal.d0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import m0.d;
import m0.e;
import n0.a1;
import n0.c0;
import n0.i0;
import n0.j0;
import n0.l0;
import n0.o;
import n0.o0;
import n0.q0;
import q1.f;
import y4.j;

/* JADX INFO: loaded from: classes.dex */
@f
public class TabLayout extends HorizontalScrollView {
    public static final e U = new e(16);
    public final int A;
    public int B;
    public int C;
    public boolean D;
    public boolean E;
    public int F;
    public int G;
    public boolean H;
    public a I;
    public final TimeInterpolator J;
    public c5.c K;
    public final ArrayList L;
    public h M;
    public ValueAnimator N;
    public ViewPager O;
    public g P;
    public c5.b Q;
    public boolean R;
    public int S;
    public final d T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f4828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f4829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c5.f f4830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4831e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4832g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4833h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4834i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4835j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4836k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f4837l;
    public ColorStateList m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ColorStateList f4838n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Drawable f4839o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4840p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final PorterDuff.Mode f4841q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final float f4842r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f4843s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f4844t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f4845u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f4846v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f4847w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f4848x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f4849y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f4850z;

    public final class TabView extends LinearLayout {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final /* synthetic */ int f4851l = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b f4852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public TextView f4853b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ImageView f4854c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public View f4855d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c4.a f4856e;
        public View f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public TextView f4857g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public ImageView f4858h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Drawable f4859i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f4860j;

        public TabView(Context context) {
            super(context);
            this.f4860j = 2;
            e(context);
            int i3 = TabLayout.this.f4831e;
            int i6 = TabLayout.this.f;
            int i7 = TabLayout.this.f4832g;
            int i8 = TabLayout.this.f4833h;
            WeakHashMap weakHashMap = a1.f9068a;
            j0.k(this, i3, i6, i7, i8);
            setGravity(17);
            setOrientation(!TabLayout.this.D ? 1 : 0);
            setClickable(true);
            q0.d(this, c0.b(getContext(), 1002));
        }

        private c4.a getBadge() {
            return this.f4856e;
        }

        private c4.a getOrCreateBadge() {
            if (this.f4856e == null) {
                this.f4856e = new c4.a(getContext(), null);
            }
            b();
            c4.a aVar = this.f4856e;
            if (aVar != null) {
                return aVar;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        public final void a() {
            if (this.f4856e != null) {
                setClipChildren(true);
                setClipToPadding(true);
                ViewGroup viewGroup = (ViewGroup) getParent();
                if (viewGroup != null) {
                    viewGroup.setClipChildren(true);
                    viewGroup.setClipToPadding(true);
                }
                View view = this.f4855d;
                if (view != null) {
                    c4.a aVar = this.f4856e;
                    if (aVar != null) {
                        WeakReference weakReference = aVar.m;
                        if ((weakReference != null ? (FrameLayout) weakReference.get() : null) != null) {
                            WeakReference weakReference2 = aVar.m;
                            (weakReference2 != null ? (FrameLayout) weakReference2.get() : null).setForeground(null);
                        } else {
                            view.getOverlay().remove(aVar);
                        }
                    }
                    this.f4855d = null;
                }
            }
        }

        public final void b() {
            b bVar;
            if (this.f4856e != null) {
                if (this.f != null) {
                    a();
                    return;
                }
                ImageView imageView = this.f4854c;
                if (imageView != null && (bVar = this.f4852a) != null && bVar.f4862a != null) {
                    if (this.f4855d == imageView) {
                        c(imageView);
                        return;
                    }
                    a();
                    ImageView imageView2 = this.f4854c;
                    if (this.f4856e == null || imageView2 == null) {
                        return;
                    }
                    setClipChildren(false);
                    setClipToPadding(false);
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    if (viewGroup != null) {
                        viewGroup.setClipChildren(false);
                        viewGroup.setClipToPadding(false);
                    }
                    c4.a aVar = this.f4856e;
                    Rect rect = new Rect();
                    imageView2.getDrawingRect(rect);
                    aVar.setBounds(rect);
                    aVar.f(imageView2, null);
                    WeakReference weakReference = aVar.m;
                    if ((weakReference != null ? (FrameLayout) weakReference.get() : null) != null) {
                        WeakReference weakReference2 = aVar.m;
                        (weakReference2 != null ? (FrameLayout) weakReference2.get() : null).setForeground(aVar);
                    } else {
                        imageView2.getOverlay().add(aVar);
                    }
                    this.f4855d = imageView2;
                    return;
                }
                TextView textView = this.f4853b;
                if (textView == null || this.f4852a == null) {
                    a();
                    return;
                }
                if (this.f4855d == textView) {
                    c(textView);
                    return;
                }
                a();
                TextView textView2 = this.f4853b;
                if (this.f4856e == null || textView2 == null) {
                    return;
                }
                setClipChildren(false);
                setClipToPadding(false);
                ViewGroup viewGroup2 = (ViewGroup) getParent();
                if (viewGroup2 != null) {
                    viewGroup2.setClipChildren(false);
                    viewGroup2.setClipToPadding(false);
                }
                c4.a aVar2 = this.f4856e;
                Rect rect2 = new Rect();
                textView2.getDrawingRect(rect2);
                aVar2.setBounds(rect2);
                aVar2.f(textView2, null);
                WeakReference weakReference3 = aVar2.m;
                if ((weakReference3 != null ? (FrameLayout) weakReference3.get() : null) != null) {
                    WeakReference weakReference4 = aVar2.m;
                    (weakReference4 != null ? (FrameLayout) weakReference4.get() : null).setForeground(aVar2);
                } else {
                    textView2.getOverlay().add(aVar2);
                }
                this.f4855d = textView2;
            }
        }

        public final void c(View view) {
            c4.a aVar = this.f4856e;
            if (aVar == null || view != this.f4855d) {
                return;
            }
            Rect rect = new Rect();
            view.getDrawingRect(rect);
            aVar.setBounds(rect);
            aVar.f(view, null);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0020  */
        public final void d() {
            boolean z4;
            f();
            b bVar = this.f4852a;
            if (bVar == null) {
                z4 = false;
            } else {
                TabLayout tabLayout = bVar.f;
                if (tabLayout == null) {
                    throw new IllegalArgumentException("Tab not attached to a TabLayout");
                }
                int selectedTabPosition = tabLayout.getSelectedTabPosition();
                if (selectedTabPosition == -1 || selectedTabPosition != bVar.f4865d) {
                    z4 = false;
                } else {
                    z4 = true;
                }
            }
            setSelected(z4);
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f4859i;
            if ((drawable == null || !drawable.isStateful()) ? false : this.f4859i.setState(drawableState)) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        public final void e(Context context) {
            TabLayout tabLayout = TabLayout.this;
            int i3 = tabLayout.f4844t;
            if (i3 != 0) {
                Drawable drawableT = u3.f.t(context, i3);
                this.f4859i = drawableT;
                if (drawableT != null && drawableT.isStateful()) {
                    this.f4859i.setState(getDrawableState());
                }
            } else {
                this.f4859i = null;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(0);
            Drawable rippleDrawable = gradientDrawable;
            if (tabLayout.f4838n != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(1.0E-5f);
                gradientDrawable2.setColor(-1);
                ColorStateList colorStateListA = w4.a.a(tabLayout.f4838n);
                boolean z4 = tabLayout.H;
                GradientDrawable gradientDrawable3 = gradientDrawable;
                if (z4) {
                    gradientDrawable3 = null;
                }
                rippleDrawable = new RippleDrawable(colorStateListA, gradientDrawable3, z4 ? null : gradientDrawable2);
            }
            WeakHashMap weakHashMap = a1.f9068a;
            i0.q(this, rippleDrawable);
            tabLayout.invalidate();
        }

        public final void f() {
            int i3;
            ViewParent parent;
            b bVar = this.f4852a;
            View view = bVar != null ? bVar.f4866e : null;
            if (view != null) {
                ViewParent parent2 = view.getParent();
                if (parent2 != this) {
                    if (parent2 != null) {
                        ((ViewGroup) parent2).removeView(view);
                    }
                    View view2 = this.f;
                    if (view2 != null && (parent = view2.getParent()) != null) {
                        ((ViewGroup) parent).removeView(this.f);
                    }
                    addView(view);
                }
                this.f = view;
                TextView textView = this.f4853b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f4854c;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f4854c.setImageDrawable(null);
                }
                TextView textView2 = (TextView) view.findViewById(R.id.text1);
                this.f4857g = textView2;
                if (textView2 != null) {
                    this.f4860j = p.b(textView2);
                }
                this.f4858h = (ImageView) view.findViewById(R.id.icon);
            } else {
                View view3 = this.f;
                if (view3 != null) {
                    removeView(view3);
                    this.f = null;
                }
                this.f4857g = null;
                this.f4858h = null;
            }
            if (this.f == null) {
                if (this.f4854c == null) {
                    ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(com.yscoco.kanha.R.layout.design_layout_tab_icon, (ViewGroup) this, false);
                    this.f4854c = imageView2;
                    addView(imageView2, 0);
                }
                if (this.f4853b == null) {
                    TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(com.yscoco.kanha.R.layout.design_layout_tab_text, (ViewGroup) this, false);
                    this.f4853b = textView3;
                    addView(textView3);
                    this.f4860j = p.b(this.f4853b);
                }
                TextView textView4 = this.f4853b;
                TabLayout tabLayout = TabLayout.this;
                textView4.setTextAppearance(tabLayout.f4834i);
                if (!isSelected() || (i3 = tabLayout.f4836k) == -1) {
                    this.f4853b.setTextAppearance(tabLayout.f4835j);
                } else {
                    this.f4853b.setTextAppearance(i3);
                }
                ColorStateList colorStateList = tabLayout.f4837l;
                if (colorStateList != null) {
                    this.f4853b.setTextColor(colorStateList);
                }
                g(this.f4853b, this.f4854c, true);
                b();
                ImageView imageView3 = this.f4854c;
                if (imageView3 != null) {
                    imageView3.addOnLayoutChangeListener(new c(this, imageView3));
                }
                TextView textView5 = this.f4853b;
                if (textView5 != null) {
                    textView5.addOnLayoutChangeListener(new c(this, textView5));
                }
            } else {
                TextView textView6 = this.f4857g;
                if (textView6 != null || this.f4858h != null) {
                    g(textView6, this.f4858h, false);
                }
            }
            if (bVar == null || TextUtils.isEmpty(bVar.f4864c)) {
                return;
            }
            setContentDescription(bVar.f4864c);
        }

        public final void g(TextView textView, ImageView imageView, boolean z4) {
            boolean z6;
            Drawable drawable;
            b bVar = this.f4852a;
            Drawable drawableMutate = (bVar == null || (drawable = bVar.f4862a) == null) ? null : drawable.mutate();
            TabLayout tabLayout = TabLayout.this;
            if (drawableMutate != null) {
                f0.b.h(drawableMutate, tabLayout.m);
                PorterDuff.Mode mode = tabLayout.f4841q;
                if (mode != null) {
                    f0.b.i(drawableMutate, mode);
                }
            }
            b bVar2 = this.f4852a;
            CharSequence charSequence = bVar2 != null ? bVar2.f4863b : null;
            if (imageView != null) {
                if (drawableMutate != null) {
                    imageView.setImageDrawable(drawableMutate);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequence);
            if (textView != null) {
                if (zIsEmpty) {
                    z6 = false;
                } else {
                    this.f4852a.getClass();
                    z6 = true;
                }
                textView.setText(!zIsEmpty ? charSequence : null);
                textView.setVisibility(z6 ? 0 : 8);
                if (!zIsEmpty) {
                    setVisibility(0);
                }
            } else {
                z6 = false;
            }
            if (z4 && imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int iF = (z6 && imageView.getVisibility() == 0) ? (int) d0.f(getContext(), 8) : 0;
                if (tabLayout.D) {
                    if (iF != o.b(marginLayoutParams)) {
                        o.g(marginLayoutParams, iF);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (iF != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = iF;
                    o.g(marginLayoutParams, 0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            b bVar3 = this.f4852a;
            CharSequence charSequence2 = bVar3 != null ? bVar3.f4864c : null;
            if (zIsEmpty) {
                charSequence = charSequence2;
            }
            no.nordicsemi.android.support.v18.scanner.b.m0(this, charSequence);
        }

        public int getContentHeight() {
            View[] viewArr = {this.f4853b, this.f4854c, this.f};
            int iMax = 0;
            int iMin = 0;
            boolean z4 = false;
            for (int i3 = 0; i3 < 3; i3++) {
                View view = viewArr[i3];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z4 ? Math.min(iMin, view.getTop()) : view.getTop();
                    iMax = z4 ? Math.max(iMax, view.getBottom()) : view.getBottom();
                    z4 = true;
                }
            }
            return iMax - iMin;
        }

        public int getContentWidth() {
            View[] viewArr = {this.f4853b, this.f4854c, this.f};
            int iMax = 0;
            int iMin = 0;
            boolean z4 = false;
            for (int i3 = 0; i3 < 3; i3++) {
                View view = viewArr[i3];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z4 ? Math.min(iMin, view.getLeft()) : view.getLeft();
                    iMax = z4 ? Math.max(iMax, view.getRight()) : view.getRight();
                    z4 = true;
                }
            }
            return iMax - iMin;
        }

        public b getTab() {
            return this.f4852a;
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            c4.a aVar = this.f4856e;
            if (aVar != null && aVar.isVisible()) {
                accessibilityNodeInfo.setContentDescription(((Object) getContentDescription()) + ", " + ((Object) this.f4856e.c()));
            }
            accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) a5.e.a(0, 1, this.f4852a.f4865d, 1, false, isSelected()).f193a);
            if (isSelected()) {
                accessibilityNodeInfo.setClickable(false);
                accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) o0.g.f9365g.f9373a);
            }
            accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(com.yscoco.kanha.R.string.item_view_role_description));
        }

        @Override // android.widget.LinearLayout, android.view.View
        public final void onMeasure(int i3, int i6) {
            int size = View.MeasureSpec.getSize(i3);
            int mode = View.MeasureSpec.getMode(i3);
            TabLayout tabLayout = TabLayout.this;
            int tabMaxWidth = tabLayout.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i3 = View.MeasureSpec.makeMeasureSpec(tabLayout.f4845u, Integer.MIN_VALUE);
            }
            super.onMeasure(i3, i6);
            if (this.f4853b != null) {
                float f = tabLayout.f4842r;
                int i7 = this.f4860j;
                ImageView imageView = this.f4854c;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f4853b;
                    if (textView != null && textView.getLineCount() > 1) {
                        f = tabLayout.f4843s;
                    }
                } else {
                    i7 = 1;
                }
                float textSize = this.f4853b.getTextSize();
                int lineCount = this.f4853b.getLineCount();
                int iB = p.b(this.f4853b);
                if (f != textSize || (iB >= 0 && i7 != iB)) {
                    if (tabLayout.C == 1 && f > textSize && lineCount == 1) {
                        Layout layout = this.f4853b.getLayout();
                        if (layout == null) {
                            return;
                        }
                        if ((f / layout.getPaint().getTextSize()) * layout.getLineWidth(0) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) {
                            return;
                        }
                    }
                    this.f4853b.setTextSize(0, f);
                    this.f4853b.setMaxLines(i7);
                    super.onMeasure(i3, i6);
                }
            }
        }

        @Override // android.view.View
        public final boolean performClick() {
            boolean zPerformClick = super.performClick();
            if (this.f4852a == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            b bVar = this.f4852a;
            TabLayout tabLayout = bVar.f;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.g(bVar, true);
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z4) {
            isSelected();
            super.setSelected(z4);
            TextView textView = this.f4853b;
            if (textView != null) {
                textView.setSelected(z4);
            }
            ImageView imageView = this.f4854c;
            if (imageView != null) {
                imageView.setSelected(z4);
            }
            View view = this.f;
            if (view != null) {
                view.setSelected(z4);
            }
        }

        public void setTab(b bVar) {
            if (bVar != this.f4852a) {
                this.f4852a = bVar;
                d();
            }
        }
    }

    public TabLayout(Context context) {
        this(context, null);
    }

    private int getDefaultHeight() {
        ArrayList arrayList = this.f4828b;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            b bVar = (b) arrayList.get(i3);
            if (bVar != null && bVar.f4862a != null && !TextUtils.isEmpty(bVar.f4863b)) {
                return !this.D ? 72 : 48;
            }
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i3 = this.f4846v;
        if (i3 != -1) {
            return i3;
        }
        int i6 = this.C;
        if (i6 == 0 || i6 == 2) {
            return this.f4848x;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f4830d.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i3) {
        c5.f fVar = this.f4830d;
        int childCount = fVar.getChildCount();
        if (i3 < childCount) {
            int i6 = 0;
            while (i6 < childCount) {
                View childAt = fVar.getChildAt(i6);
                if ((i6 != i3 || childAt.isSelected()) && (i6 == i3 || !childAt.isSelected())) {
                    childAt.setSelected(i6 == i3);
                    childAt.setActivated(i6 == i3);
                } else {
                    childAt.setSelected(i6 == i3);
                    childAt.setActivated(i6 == i3);
                    if (childAt instanceof TabView) {
                        ((TabView) childAt).f();
                    }
                }
                i6++;
            }
        }
    }

    public final void a(View view) {
        if (!(view instanceof TabItem)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        TabItem tabItem = (TabItem) view;
        b bVar = (b) U.a();
        if (bVar == null) {
            bVar = new b();
            bVar.f4865d = -1;
        }
        bVar.f = this;
        d dVar = this.T;
        TabView tabView = dVar != null ? (TabView) dVar.a() : null;
        if (tabView == null) {
            tabView = new TabView(getContext());
        }
        tabView.setTab(bVar);
        tabView.setFocusable(true);
        tabView.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(bVar.f4864c)) {
            tabView.setContentDescription(bVar.f4863b);
        } else {
            tabView.setContentDescription(bVar.f4864c);
        }
        bVar.f4867g = tabView;
        CharSequence charSequence = tabItem.f4824a;
        if (charSequence != null) {
            if (TextUtils.isEmpty(bVar.f4864c) && !TextUtils.isEmpty(charSequence)) {
                bVar.f4867g.setContentDescription(charSequence);
            }
            bVar.f4863b = charSequence;
            TabView tabView2 = bVar.f4867g;
            if (tabView2 != null) {
                tabView2.d();
            }
        }
        Drawable drawable = tabItem.f4825b;
        if (drawable != null) {
            bVar.f4862a = drawable;
            TabLayout tabLayout = bVar.f;
            if (tabLayout.f4850z == 1 || tabLayout.C == 2) {
                tabLayout.j(true);
            }
            TabView tabView3 = bVar.f4867g;
            if (tabView3 != null) {
                tabView3.d();
            }
        }
        int i3 = tabItem.f4826c;
        if (i3 != 0) {
            bVar.f4866e = LayoutInflater.from(bVar.f4867g.getContext()).inflate(i3, (ViewGroup) bVar.f4867g, false);
            TabView tabView4 = bVar.f4867g;
            if (tabView4 != null) {
                tabView4.d();
            }
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            bVar.f4864c = tabItem.getContentDescription();
            TabView tabView5 = bVar.f4867g;
            if (tabView5 != null) {
                tabView5.d();
            }
        }
        ArrayList arrayList = this.f4828b;
        boolean zIsEmpty = arrayList.isEmpty();
        int size = arrayList.size();
        if (bVar.f != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        bVar.f4865d = size;
        arrayList.add(size, bVar);
        int size2 = arrayList.size();
        int i6 = -1;
        for (int i7 = size + 1; i7 < size2; i7++) {
            if (((b) arrayList.get(i7)).f4865d == this.f4827a) {
                i6 = i7;
            }
            ((b) arrayList.get(i7)).f4865d = i7;
        }
        this.f4827a = i6;
        TabView tabView6 = bVar.f4867g;
        tabView6.setSelected(false);
        tabView6.setActivated(false);
        int i8 = bVar.f4865d;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        if (this.C == 1 && this.f4850z == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
        this.f4830d.addView(tabView6, i8, layoutParams);
        if (zIsEmpty) {
            TabLayout tabLayout2 = bVar.f;
            if (tabLayout2 == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout2.g(bVar, true);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view) {
        a(view);
    }

    public final void b(int i3) {
        if (i3 == -1) {
            return;
        }
        if (getWindowToken() != null) {
            WeakHashMap weakHashMap = a1.f9068a;
            if (l0.c(this)) {
                c5.f fVar = this.f4830d;
                int childCount = fVar.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    if (fVar.getChildAt(i6).getWidth() > 0) {
                    }
                }
                int scrollX = getScrollX();
                int iD = d(i3, 0.0f);
                if (scrollX != iD) {
                    e();
                    this.N.setIntValues(scrollX, iD);
                    this.N.start();
                }
                ValueAnimator valueAnimator = fVar.f2908a;
                if (valueAnimator != null && valueAnimator.isRunning() && fVar.f2909b.f4827a != i3) {
                    fVar.f2908a.cancel();
                }
                fVar.d(i3, this.A, true);
                return;
            }
        }
        h(i3, 0.0f, true, true, true);
    }

    public final void c() {
        int i3 = this.C;
        int iMax = (i3 == 0 || i3 == 2) ? Math.max(0, this.f4849y - this.f4831e) : 0;
        WeakHashMap weakHashMap = a1.f9068a;
        c5.f fVar = this.f4830d;
        j0.k(fVar, iMax, 0, 0, 0);
        int i6 = this.C;
        if (i6 == 0) {
            int i7 = this.f4850z;
            if (i7 == 0) {
                Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
            } else if (i7 == 1) {
                fVar.setGravity(1);
            } else if (i7 == 2) {
            }
            fVar.setGravity(8388611);
        } else if (i6 == 1 || i6 == 2) {
            if (this.f4850z == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            fVar.setGravity(1);
        }
        j(true);
    }

    public final int d(int i3, float f) {
        c5.f fVar;
        View childAt;
        int i6 = this.C;
        if ((i6 != 0 && i6 != 2) || (childAt = (fVar = this.f4830d).getChildAt(i3)) == null) {
            return 0;
        }
        int i7 = i3 + 1;
        View childAt2 = i7 < fVar.getChildCount() ? fVar.getChildAt(i7) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i8 = (int) ((width + width2) * 0.5f * f);
        WeakHashMap weakHashMap = a1.f9068a;
        return j0.d(this) == 0 ? left + i8 : left - i8;
    }

    public final void e() {
        if (this.N == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.N = valueAnimator;
            valueAnimator.setInterpolator(this.J);
            this.N.setDuration(this.A);
            this.N.addUpdateListener(new b4.e(1, this));
        }
    }

    public final void f() {
        c5.f fVar = this.f4830d;
        int childCount = fVar.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                break;
            }
            TabView tabView = (TabView) fVar.getChildAt(childCount);
            fVar.removeViewAt(childCount);
            if (tabView != null) {
                tabView.setTab(null);
                tabView.setSelected(false);
                this.T.c(tabView);
            }
            requestLayout();
        }
        Iterator it = this.f4828b.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            it.remove();
            bVar.f = null;
            bVar.f4867g = null;
            bVar.f4862a = null;
            bVar.f4863b = null;
            bVar.f4864c = null;
            bVar.f4865d = -1;
            bVar.f4866e = null;
            U.c(bVar);
        }
        this.f4829c = null;
    }

    public final void g(b bVar, boolean z4) {
        TabLayout tabLayout;
        b bVar2 = this.f4829c;
        ArrayList arrayList = this.L;
        if (bVar2 == bVar) {
            if (bVar2 != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((c5.c) arrayList.get(size)).getClass();
                }
                b(bVar.f4865d);
                return;
            }
            return;
        }
        int i3 = bVar != null ? bVar.f4865d : -1;
        if (z4) {
            if ((bVar2 == null || bVar2.f4865d == -1) && i3 != -1) {
                tabLayout = this;
                tabLayout.h(i3, 0.0f, true, true, true);
            } else {
                tabLayout = this;
                b(i3);
            }
            if (i3 != -1) {
                setSelectedTabView(i3);
            }
        } else {
            tabLayout = this;
        }
        tabLayout.f4829c = bVar;
        if (bVar2 != null && bVar2.f != null) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                ((c5.c) arrayList.get(size2)).getClass();
            }
        }
        if (bVar != null) {
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                ((h) ((c5.c) arrayList.get(size3))).f2913a.setCurrentItem(bVar.f4865d);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        b bVar = this.f4829c;
        if (bVar != null) {
            return bVar.f4865d;
        }
        return -1;
    }

    public int getTabCount() {
        return this.f4828b.size();
    }

    public int getTabGravity() {
        return this.f4850z;
    }

    public ColorStateList getTabIconTint() {
        return this.m;
    }

    public int getTabIndicatorAnimationMode() {
        return this.G;
    }

    public int getTabIndicatorGravity() {
        return this.B;
    }

    public int getTabMaxWidth() {
        return this.f4845u;
    }

    public int getTabMode() {
        return this.C;
    }

    public ColorStateList getTabRippleColor() {
        return this.f4838n;
    }

    public Drawable getTabSelectedIndicator() {
        return this.f4839o;
    }

    public ColorStateList getTabTextColors() {
        return this.f4837l;
    }

    public final void h(int i3, float f, boolean z4, boolean z6, boolean z7) {
        float f3 = i3 + f;
        int iRound = Math.round(f3);
        if (iRound >= 0) {
            c5.f fVar = this.f4830d;
            if (iRound >= fVar.getChildCount()) {
                return;
            }
            if (z6) {
                fVar.f2909b.f4827a = Math.round(f3);
                ValueAnimator valueAnimator = fVar.f2908a;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    fVar.f2908a.cancel();
                }
                fVar.c(fVar.getChildAt(i3), fVar.getChildAt(i3 + 1), f);
            }
            ValueAnimator valueAnimator2 = this.N;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.N.cancel();
            }
            int iD = d(i3, f);
            int scrollX = getScrollX();
            boolean z8 = (i3 < getSelectedTabPosition() && iD >= scrollX) || (i3 > getSelectedTabPosition() && iD <= scrollX) || i3 == getSelectedTabPosition();
            WeakHashMap weakHashMap = a1.f9068a;
            if (j0.d(this) == 1) {
                z8 = (i3 < getSelectedTabPosition() && iD <= scrollX) || (i3 > getSelectedTabPosition() && iD >= scrollX) || i3 == getSelectedTabPosition();
            }
            if (z8 || this.S == 1 || z7) {
                if (i3 < 0) {
                    iD = 0;
                }
                scrollTo(iD, 0);
            }
            if (z4) {
                setSelectedTabView(iRound);
            }
        }
    }

    public final void i(ViewPager viewPager, boolean z4) {
        TabLayout tabLayout;
        ArrayList arrayList;
        ArrayList arrayList2;
        ViewPager viewPager2 = this.O;
        if (viewPager2 != null) {
            g gVar = this.P;
            if (gVar != null && (arrayList2 = viewPager2.D) != null) {
                arrayList2.remove(gVar);
            }
            c5.b bVar = this.Q;
            if (bVar != null && (arrayList = this.O.G) != null) {
                arrayList.remove(bVar);
            }
        }
        h hVar = this.M;
        ArrayList arrayList3 = this.L;
        if (hVar != null) {
            arrayList3.remove(hVar);
            this.M = null;
        }
        if (viewPager != null) {
            this.O = viewPager;
            if (this.P == null) {
                this.P = new g(this);
            }
            g gVar2 = this.P;
            gVar2.f2912c = 0;
            gVar2.f2911b = 0;
            if (viewPager.D == null) {
                viewPager.D = new ArrayList();
            }
            viewPager.D.add(gVar2);
            h hVar2 = new h(viewPager);
            this.M = hVar2;
            if (!arrayList3.contains(hVar2)) {
                arrayList3.add(hVar2);
            }
            viewPager.getAdapter();
            if (this.Q == null) {
                this.Q = new c5.b(this);
            }
            c5.b bVar2 = this.Q;
            bVar2.getClass();
            if (viewPager.G == null) {
                viewPager.G = new ArrayList();
            }
            viewPager.G.add(bVar2);
            h(viewPager.getCurrentItem(), 0.0f, true, true, true);
            tabLayout = this;
        } else {
            tabLayout = this;
            tabLayout.O = null;
            f();
        }
        tabLayout.R = z4;
    }

    public final void j(boolean z4) {
        int i3 = 0;
        while (true) {
            c5.f fVar = this.f4830d;
            if (i3 >= fVar.getChildCount()) {
                return;
            }
            View childAt = fVar.getChildAt(i3);
            childAt.setMinimumWidth(getTabMinWidth());
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (this.C == 1 && this.f4850z == 0) {
                layoutParams.width = 0;
                layoutParams.weight = 1.0f;
            } else {
                layoutParams.width = -2;
                layoutParams.weight = 0.0f;
            }
            if (z4) {
                childAt.requestLayout();
            }
            i3++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        no.nordicsemi.android.support.v18.scanner.b.l0(this);
        if (this.O == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                i((ViewPager) parent, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.R) {
            setupWithViewPager(null);
            this.R = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        TabView tabView;
        Drawable drawable;
        int i3 = 0;
        while (true) {
            c5.f fVar = this.f4830d;
            if (i3 >= fVar.getChildCount()) {
                super.onDraw(canvas);
                return;
            }
            View childAt = fVar.getChildAt(i3);
            if ((childAt instanceof TabView) && (drawable = (tabView = (TabView) childAt).f4859i) != null) {
                drawable.setBounds(tabView.getLeft(), tabView.getTop(), tabView.getRight(), tabView.getBottom());
                tabView.f4859i.draw(canvas);
            }
            i3++;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) d.a.a(1, getTabCount(), 1).f8249a);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return (getTabMode() == 0 || getTabMode() == 2) && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i3, int i6) {
        int iRound = Math.round(d0.f(getContext(), getDefaultHeight()));
        int mode = View.MeasureSpec.getMode(i6);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i6 = View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + iRound, 1073741824);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i6) >= iRound) {
            getChildAt(0).setMinimumHeight(iRound);
        }
        int size = View.MeasureSpec.getSize(i3);
        if (View.MeasureSpec.getMode(i3) != 0) {
            int iF = this.f4847w;
            if (iF <= 0) {
                iF = (int) (size - d0.f(getContext(), 56));
            }
            this.f4845u = iF;
        }
        super.onMeasure(i3, i6);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i7 = this.C;
            if (i7 == 0) {
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (i7 != 1) {
                if (i7 != 2) {
                    return;
                }
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (childAt.getMeasuredWidth() == getMeasuredWidth()) {
                return;
            }
            childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(i6, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || getTabMode() == 0 || getTabMode() == 2) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        no.nordicsemi.android.support.v18.scanner.b.j0(this, f);
    }

    public void setInlineLabel(boolean z4) {
        if (this.D == z4) {
            return;
        }
        this.D = z4;
        int i3 = 0;
        while (true) {
            c5.f fVar = this.f4830d;
            if (i3 >= fVar.getChildCount()) {
                c();
                return;
            }
            View childAt = fVar.getChildAt(i3);
            if (childAt instanceof TabView) {
                TabView tabView = (TabView) childAt;
                tabView.setOrientation(!TabLayout.this.D ? 1 : 0);
                TextView textView = tabView.f4857g;
                if (textView == null && tabView.f4858h == null) {
                    tabView.g(tabView.f4853b, tabView.f4854c, true);
                } else {
                    tabView.g(textView, tabView.f4858h, false);
                }
            }
            i3++;
        }
    }

    public void setInlineLabelResource(int i3) {
        setInlineLabel(getResources().getBoolean(i3));
    }

    @Deprecated
    public void setOnTabSelectedListener(c5.d dVar) {
        setOnTabSelectedListener((c5.c) dVar);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        e();
        this.N.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable drawableMutate = drawable.mutate();
        this.f4839o = drawableMutate;
        int i3 = this.f4840p;
        if (i3 != 0) {
            f0.b.g(drawableMutate, i3);
        } else {
            f0.b.h(drawableMutate, null);
        }
        int intrinsicHeight = this.F;
        if (intrinsicHeight == -1) {
            intrinsicHeight = this.f4839o.getIntrinsicHeight();
        }
        this.f4830d.b(intrinsicHeight);
    }

    public void setSelectedTabIndicatorColor(int i3) {
        this.f4840p = i3;
        Drawable drawable = this.f4839o;
        if (i3 != 0) {
            f0.b.g(drawable, i3);
        } else {
            f0.b.h(drawable, null);
        }
        j(false);
    }

    public void setSelectedTabIndicatorGravity(int i3) {
        if (this.B != i3) {
            this.B = i3;
            WeakHashMap weakHashMap = a1.f9068a;
            i0.k(this.f4830d);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i3) {
        this.F = i3;
        this.f4830d.b(i3);
    }

    public void setTabGravity(int i3) {
        if (this.f4850z != i3) {
            this.f4850z = i3;
            c();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.m != colorStateList) {
            this.m = colorStateList;
            ArrayList arrayList = this.f4828b;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                TabView tabView = ((b) arrayList.get(i3)).f4867g;
                if (tabView != null) {
                    tabView.d();
                }
            }
        }
    }

    public void setTabIconTintResource(int i3) {
        setTabIconTint(c0.e.c(getContext(), i3));
    }

    public void setTabIndicatorAnimationMode(int i3) {
        this.G = i3;
        if (i3 == 0) {
            this.I = new a();
            return;
        }
        if (i3 == 1) {
            this.I = new c5.a(0);
        } else {
            if (i3 == 2) {
                this.I = new c5.a(1);
                return;
            }
            throw new IllegalArgumentException(i3 + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z4) {
        this.E = z4;
        int i3 = c5.f.f2907c;
        c5.f fVar = this.f4830d;
        fVar.a(fVar.f2909b.getSelectedTabPosition());
        WeakHashMap weakHashMap = a1.f9068a;
        i0.k(fVar);
    }

    public void setTabMode(int i3) {
        if (i3 != this.C) {
            this.C = i3;
            c();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f4838n == colorStateList) {
            return;
        }
        this.f4838n = colorStateList;
        int i3 = 0;
        while (true) {
            c5.f fVar = this.f4830d;
            if (i3 >= fVar.getChildCount()) {
                return;
            }
            View childAt = fVar.getChildAt(i3);
            if (childAt instanceof TabView) {
                Context context = getContext();
                int i6 = TabView.f4851l;
                ((TabView) childAt).e(context);
            }
            i3++;
        }
    }

    public void setTabRippleColorResource(int i3) {
        setTabRippleColor(c0.e.c(getContext(), i3));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f4837l != colorStateList) {
            this.f4837l = colorStateList;
            ArrayList arrayList = this.f4828b;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                TabView tabView = ((b) arrayList.get(i3)).f4867g;
                if (tabView != null) {
                    tabView.d();
                }
            }
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(q1.a aVar) {
        f();
    }

    public void setUnboundedRipple(boolean z4) {
        if (this.H == z4) {
            return;
        }
        this.H = z4;
        int i3 = 0;
        while (true) {
            c5.f fVar = this.f4830d;
            if (i3 >= fVar.getChildCount()) {
                return;
            }
            View childAt = fVar.getChildAt(i3);
            if (childAt instanceof TabView) {
                Context context = getContext();
                int i6 = TabView.f4851l;
                ((TabView) childAt).e(context);
            }
            i3++;
        }
    }

    public void setUnboundedRippleResource(int i3) {
        setUnboundedRipple(getResources().getBoolean(i3));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        i(viewPager, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.yscoco.kanha.R.attr.tabStyle);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i3) {
        a(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(c5.c cVar) {
        c5.c cVar2 = this.K;
        ArrayList arrayList = this.L;
        if (cVar2 != null) {
            arrayList.remove(cVar2);
        }
        this.K = cVar;
        if (cVar == null || arrayList.contains(cVar)) {
            return;
        }
        arrayList.add(cVar);
    }

    public TabLayout(Context context, AttributeSet attributeSet, int i3) {
        super(d5.a.a(context, attributeSet, i3, com.yscoco.kanha.R.style.Widget_Design_TabLayout), attributeSet, i3);
        this.f4827a = -1;
        this.f4828b = new ArrayList();
        this.f4836k = -1;
        this.f4840p = 0;
        this.f4845u = Integer.MAX_VALUE;
        this.F = -1;
        this.L = new ArrayList();
        this.T = new d(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        c5.f fVar = new c5.f(this, context2);
        this.f4830d = fVar;
        super.addView(fVar, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayM = d0.m(context2, attributeSet, z3.a.f11165c0, i3, com.yscoco.kanha.R.style.Widget_Design_TabLayout, 24);
        if (getBackground() instanceof ColorDrawable) {
            ColorDrawable colorDrawable = (ColorDrawable) getBackground();
            j jVar = new j();
            jVar.m(ColorStateList.valueOf(colorDrawable.getColor()));
            jVar.k(context2);
            WeakHashMap weakHashMap = a1.f9068a;
            jVar.l(o0.i(this));
            i0.q(this, jVar);
        }
        setSelectedTabIndicator(u3.f.u(context2, typedArrayM, 5));
        setSelectedTabIndicatorColor(typedArrayM.getColor(8, 0));
        fVar.b(typedArrayM.getDimensionPixelSize(11, -1));
        setSelectedTabIndicatorGravity(typedArrayM.getInt(10, 0));
        setTabIndicatorAnimationMode(typedArrayM.getInt(7, 0));
        setTabIndicatorFullWidth(typedArrayM.getBoolean(9, true));
        int dimensionPixelSize = typedArrayM.getDimensionPixelSize(16, 0);
        this.f4833h = dimensionPixelSize;
        this.f4832g = dimensionPixelSize;
        this.f = dimensionPixelSize;
        this.f4831e = dimensionPixelSize;
        this.f4831e = typedArrayM.getDimensionPixelSize(19, dimensionPixelSize);
        this.f = typedArrayM.getDimensionPixelSize(20, dimensionPixelSize);
        this.f4832g = typedArrayM.getDimensionPixelSize(18, dimensionPixelSize);
        this.f4833h = typedArrayM.getDimensionPixelSize(17, dimensionPixelSize);
        if (o3.e.D(context2, com.yscoco.kanha.R.attr.isMaterial3Theme, false)) {
            this.f4834i = com.yscoco.kanha.R.attr.textAppearanceTitleSmall;
        } else {
            this.f4834i = com.yscoco.kanha.R.attr.textAppearanceButton;
        }
        int resourceId = typedArrayM.getResourceId(24, com.yscoco.kanha.R.style.TextAppearance_Design_Tab);
        this.f4835j = resourceId;
        int[] iArr = e.a.f8370z;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, iArr);
        try {
            float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            this.f4842r = dimensionPixelSize2;
            this.f4837l = u3.f.q(context2, typedArrayObtainStyledAttributes, 3);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayM.hasValue(22)) {
                this.f4836k = typedArrayM.getResourceId(22, resourceId);
            }
            int i6 = this.f4836k;
            int[] iArr2 = HorizontalScrollView.EMPTY_STATE_SET;
            int[] iArr3 = HorizontalScrollView.SELECTED_STATE_SET;
            if (i6 != -1) {
                TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(i6, iArr);
                try {
                    typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, (int) dimensionPixelSize2);
                    ColorStateList colorStateListQ = u3.f.q(context2, typedArrayObtainStyledAttributes2, 3);
                    if (colorStateListQ != null) {
                        this.f4837l = new ColorStateList(new int[][]{iArr3, iArr2}, new int[]{colorStateListQ.getColorForState(new int[]{R.attr.state_selected}, colorStateListQ.getDefaultColor()), this.f4837l.getDefaultColor()});
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes2.recycle();
                    throw th;
                }
            }
            if (typedArrayM.hasValue(25)) {
                this.f4837l = u3.f.q(context2, typedArrayM, 25);
            }
            if (typedArrayM.hasValue(23)) {
                this.f4837l = new ColorStateList(new int[][]{iArr3, iArr2}, new int[]{typedArrayM.getColor(23, 0), this.f4837l.getDefaultColor()});
            }
            this.m = u3.f.q(context2, typedArrayM, 3);
            this.f4841q = d0.o(typedArrayM.getInt(4, -1), null);
            this.f4838n = u3.f.q(context2, typedArrayM, 21);
            this.A = typedArrayM.getInt(6, 300);
            this.J = no.nordicsemi.android.support.v18.scanner.b.g0(context2, com.yscoco.kanha.R.attr.motionEasingEmphasizedInterpolator, a4.a.f173b);
            this.f4846v = typedArrayM.getDimensionPixelSize(14, -1);
            this.f4847w = typedArrayM.getDimensionPixelSize(13, -1);
            this.f4844t = typedArrayM.getResourceId(0, 0);
            this.f4849y = typedArrayM.getDimensionPixelSize(1, 0);
            this.C = typedArrayM.getInt(15, 1);
            this.f4850z = typedArrayM.getInt(2, 0);
            this.D = typedArrayM.getBoolean(12, false);
            this.H = typedArrayM.getBoolean(26, false);
            typedArrayM.recycle();
            Resources resources = getResources();
            this.f4843s = resources.getDimensionPixelSize(com.yscoco.kanha.R.dimen.design_tab_text_size_2line);
            this.f4848x = resources.getDimensionPixelSize(com.yscoco.kanha.R.dimen.design_tab_scrollable_min_width);
            c();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        a(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        a(view);
    }

    public void setSelectedTabIndicator(int i3) {
        if (i3 != 0) {
            setSelectedTabIndicator(u3.f.t(getContext(), i3));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }
}
