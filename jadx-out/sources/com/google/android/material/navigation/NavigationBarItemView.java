package com.google.android.material.navigation;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.w2;
import j.m;
import j.y;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import n0.a1;
import n0.c0;
import n0.i0;
import n0.l0;
import n0.q0;

/* JADX INFO: loaded from: classes.dex */
public abstract class NavigationBarItemView extends FrameLayout implements y {
    public static final int[] E = {R.attr.state_checked};
    public static final b F = new b();
    public static final c G = new c();
    public int A;
    public boolean B;
    public int C;
    public c4.a D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f4575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f4576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4578e;
    public float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f4579g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f4580h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4581i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4582j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final FrameLayout f4583k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final View f4584l;
    public final ImageView m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ViewGroup f4585n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final TextView f4586o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final TextView f4587p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4588q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public m f4589r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f4590s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Drawable f4591t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Drawable f4592u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ValueAnimator f4593v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public b f4594w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f4595x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f4596y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f4597z;

    public NavigationBarItemView(Context context) {
        super(context);
        this.f4574a = false;
        this.f4588q = -1;
        this.f4594w = F;
        this.f4595x = 0.0f;
        this.f4596y = false;
        this.f4597z = 0;
        this.A = 0;
        this.B = false;
        this.C = 0;
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.f4583k = (FrameLayout) findViewById(com.yscoco.kanha.R.id.navigation_bar_item_icon_container);
        this.f4584l = findViewById(com.yscoco.kanha.R.id.navigation_bar_item_active_indicator_view);
        ImageView imageView = (ImageView) findViewById(com.yscoco.kanha.R.id.navigation_bar_item_icon_view);
        this.m = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(com.yscoco.kanha.R.id.navigation_bar_item_labels_group);
        this.f4585n = viewGroup;
        TextView textView = (TextView) findViewById(com.yscoco.kanha.R.id.navigation_bar_item_small_label_view);
        this.f4586o = textView;
        TextView textView2 = (TextView) findViewById(com.yscoco.kanha.R.id.navigation_bar_item_large_label_view);
        this.f4587p = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.f4577d = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.f4578e = viewGroup.getPaddingBottom();
        WeakHashMap weakHashMap = a1.f9068a;
        i0.s(textView, 2);
        i0.s(textView2, 2);
        setFocusable(true);
        a(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new w2(1, this));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    public static void e(TextView textView, int i3) {
        int iRound;
        textView.setTextAppearance(i3);
        Context context = textView.getContext();
        if (i3 == 0) {
            iRound = 0;
        } else {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, z3.a.f11167d0);
            TypedValue typedValue = new TypedValue();
            boolean value = typedArrayObtainStyledAttributes.getValue(0, typedValue);
            typedArrayObtainStyledAttributes.recycle();
            if (value) {
                iRound = typedValue.getComplexUnit() == 2 ? Math.round(TypedValue.complexToFloat(typedValue.data) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
            } else {
                iRound = 0;
            }
        }
        if (iRound != 0) {
            textView.setTextSize(0, iRound);
        }
    }

    public static void f(View view, float f, float f3, int i3) {
        view.setScaleX(f);
        view.setScaleY(f3);
        view.setVisibility(i3);
    }

    public static void g(View view, int i3, int i6) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i3;
        layoutParams.bottomMargin = i3;
        layoutParams.gravity = i6;
        view.setLayoutParams(layoutParams);
    }

    private View getIconOrContainer() {
        FrameLayout frameLayout = this.f4583k;
        return frameLayout != null ? frameLayout : this.m;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i3 = 0;
        for (int i6 = 0; i6 < iIndexOfChild; i6++) {
            View childAt = viewGroup.getChildAt(i6);
            if ((childAt instanceof NavigationBarItemView) && childAt.getVisibility() == 0) {
                i3++;
            }
        }
        return i3;
    }

    private int getSuggestedIconHeight() {
        c4.a aVar = this.D;
        int minimumHeight = aVar != null ? aVar.getMinimumHeight() / 2 : 0;
        return this.m.getMeasuredWidth() + Math.max(minimumHeight, ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin) + minimumHeight;
    }

    private int getSuggestedIconWidth() {
        c4.a aVar = this.D;
        int minimumWidth = aVar == null ? 0 : aVar.getMinimumWidth() - this.D.f2883e.f2891b.f4002r.intValue();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams();
        return Math.max(minimumWidth, layoutParams.rightMargin) + this.m.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.leftMargin);
    }

    public static void i(View view, int i3) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i3);
    }

    public final void a(float f, float f3) {
        this.f = f - f3;
        this.f4579g = (f3 * 1.0f) / f;
        this.f4580h = (f * 1.0f) / f3;
    }

    @Override // j.y
    public final void b(m mVar) {
        this.f4589r = mVar;
        setCheckable(mVar.isCheckable());
        setChecked(mVar.isChecked());
        setEnabled(mVar.isEnabled());
        setIcon(mVar.getIcon());
        setTitle(mVar.f8790e);
        setId(mVar.f8786a);
        if (!TextUtils.isEmpty(mVar.f8800q)) {
            setContentDescription(mVar.f8800q);
        }
        no.nordicsemi.android.support.v18.scanner.b.m0(this, !TextUtils.isEmpty(mVar.f8801r) ? mVar.f8801r : mVar.f8790e);
        setVisibility(mVar.isVisible() ? 0 : 8);
        this.f4574a = true;
    }

    public final void c() {
        Drawable rippleDrawable = this.f4576c;
        ColorStateList colorStateList = this.f4575b;
        FrameLayout frameLayout = this.f4583k;
        RippleDrawable rippleDrawable2 = null;
        boolean z4 = true;
        if (colorStateList != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.f4596y && getActiveIndicatorDrawable() != null && frameLayout != null && activeIndicatorDrawable != null) {
                rippleDrawable2 = new RippleDrawable(w4.a.c(this.f4575b), null, activeIndicatorDrawable);
                z4 = false;
            } else if (rippleDrawable == null) {
                rippleDrawable = new RippleDrawable(w4.a.a(this.f4575b), null, null);
            }
        }
        if (frameLayout != null) {
            WeakHashMap weakHashMap = a1.f9068a;
            i0.q(frameLayout, rippleDrawable2);
        }
        WeakHashMap weakHashMap2 = a1.f9068a;
        i0.q(this, rippleDrawable);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(z4);
        }
    }

    public final void d(float f, float f3) {
        View view = this.f4584l;
        if (view != null) {
            b bVar = this.f4594w;
            bVar.getClass();
            view.setScaleX(a4.a.a(0.4f, 1.0f, f));
            view.setScaleY(bVar.a(f, f3));
            view.setAlpha(a4.a.b(0.0f, 1.0f, f3 == 0.0f ? 0.8f : 0.0f, f3 == 0.0f ? 1.0f : 0.2f, f));
        }
        this.f4595x = f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.f4583k;
        if (frameLayout != null && this.f4596y) {
            frameLayout.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public Drawable getActiveIndicatorDrawable() {
        View view = this.f4584l;
        if (view == null) {
            return null;
        }
        return view.getBackground();
    }

    public c4.a getBadge() {
        return this.D;
    }

    public int getItemBackgroundResId() {
        return com.yscoco.kanha.R.drawable.mtrl_navigation_bar_item_background;
    }

    @Override // j.y
    public m getItemData() {
        return this.f4589r;
    }

    public int getItemDefaultMarginResId() {
        return com.yscoco.kanha.R.dimen.mtrl_navigation_bar_item_default_margin;
    }

    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.f4588q;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        ViewGroup viewGroup = this.f4585n;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        return viewGroup.getMeasuredHeight() + getSuggestedIconHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        ViewGroup viewGroup = this.f4585n;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), viewGroup.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
    }

    public final void h(int i3) {
        View view = this.f4584l;
        if (view == null) {
            return;
        }
        int iMin = Math.min(this.f4597z, i3 - (this.C * 2));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.height = (this.B && this.f4581i == 2) ? iMin : this.A;
        layoutParams.width = iMin;
        view.setLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 1);
        m mVar = this.f4589r;
        if (mVar != null && mVar.isCheckable() && this.f4589r.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, E);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        c4.a aVar = this.D;
        if (aVar != null && aVar.isVisible()) {
            m mVar = this.f4589r;
            CharSequence charSequence = mVar.f8790e;
            if (!TextUtils.isEmpty(mVar.f8800q)) {
                charSequence = this.f4589r.f8800q;
            }
            accessibilityNodeInfo.setContentDescription(((Object) charSequence) + ", " + ((Object) this.D.c()));
        }
        accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) a5.e.a(0, 1, getItemVisiblePosition(), 1, false, isSelected()).f193a);
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) o0.g.f9365g.f9373a);
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(com.yscoco.kanha.R.string.item_view_role_description));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i6, int i7, int i8) {
        super.onSizeChanged(i3, i6, i7, i8);
        post(new a3.m(i3, 4, this));
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        View view = this.f4584l;
        if (view == null) {
            return;
        }
        view.setBackgroundDrawable(drawable);
        c();
    }

    public void setActiveIndicatorEnabled(boolean z4) {
        this.f4596y = z4;
        c();
        View view = this.f4584l;
        if (view != null) {
            view.setVisibility(z4 ? 0 : 8);
            requestLayout();
        }
    }

    public void setActiveIndicatorHeight(int i3) {
        this.A = i3;
        h(getWidth());
    }

    public void setActiveIndicatorMarginHorizontal(int i3) {
        this.C = i3;
        h(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z4) {
        this.B = z4;
    }

    public void setActiveIndicatorWidth(int i3) {
        this.f4597z = i3;
        h(getWidth());
    }

    public void setBadge(c4.a aVar) {
        c4.a aVar2 = this.D;
        if (aVar2 == aVar) {
            return;
        }
        ImageView imageView = this.m;
        if (aVar2 != null && imageView != null) {
            Log.w("NavigationBar", "Multiple badges shouldn't be attached to one item.");
            if (this.D != null) {
                setClipChildren(true);
                setClipToPadding(true);
                c4.a aVar3 = this.D;
                if (aVar3 != null) {
                    WeakReference weakReference = aVar3.m;
                    if ((weakReference != null ? (FrameLayout) weakReference.get() : null) != null) {
                        WeakReference weakReference2 = aVar3.m;
                        (weakReference2 != null ? (FrameLayout) weakReference2.get() : null).setForeground(null);
                    } else {
                        imageView.getOverlay().remove(aVar3);
                    }
                }
                this.D = null;
            }
        }
        this.D = aVar;
        if (imageView == null || aVar == null) {
            return;
        }
        setClipChildren(false);
        setClipToPadding(false);
        c4.a aVar4 = this.D;
        Rect rect = new Rect();
        imageView.getDrawingRect(rect);
        aVar4.setBounds(rect);
        aVar4.f(imageView, null);
        WeakReference weakReference3 = aVar4.m;
        if ((weakReference3 != null ? (FrameLayout) weakReference3.get() : null) == null) {
            imageView.getOverlay().add(aVar4);
        } else {
            WeakReference weakReference4 = aVar4.m;
            (weakReference4 != null ? (FrameLayout) weakReference4.get() : null).setForeground(aVar4);
        }
    }

    public void setCheckable(boolean z4) {
        refreshDrawableState();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0095  */
    public void setChecked(boolean z4) {
        TextView textView = this.f4587p;
        textView.setPivotX(textView.getWidth() / 2);
        textView.setPivotY(textView.getBaseline());
        TextView textView2 = this.f4586o;
        textView2.setPivotX(textView2.getWidth() / 2);
        textView2.setPivotY(textView2.getBaseline());
        float f = z4 ? 1.0f : 0.0f;
        if (this.f4596y && this.f4574a) {
            WeakHashMap weakHashMap = a1.f9068a;
            if (l0.b(this)) {
                ValueAnimator valueAnimator = this.f4593v;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.f4593v = null;
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f4595x, f);
                this.f4593v = valueAnimatorOfFloat;
                valueAnimatorOfFloat.addUpdateListener(new a(this, f));
                this.f4593v.setInterpolator(no.nordicsemi.android.support.v18.scanner.b.g0(getContext(), com.yscoco.kanha.R.attr.motionEasingEmphasizedInterpolator, a4.a.f173b));
                this.f4593v.setDuration(no.nordicsemi.android.support.v18.scanner.b.f0(getContext(), com.yscoco.kanha.R.attr.motionDurationLong2, getResources().getInteger(com.yscoco.kanha.R.integer.material_motion_duration_long_1)));
                this.f4593v.start();
            } else {
                d(f, f);
            }
        } else {
            d(f, f);
        }
        int i3 = this.f4581i;
        ViewGroup viewGroup = this.f4585n;
        if (i3 != -1) {
            if (i3 == 0) {
                if (z4) {
                    g(getIconOrContainer(), this.f4577d, 49);
                    i(viewGroup, this.f4578e);
                    textView.setVisibility(0);
                } else {
                    g(getIconOrContainer(), this.f4577d, 17);
                    i(viewGroup, 0);
                    textView.setVisibility(4);
                }
                textView2.setVisibility(4);
            } else if (i3 == 1) {
                i(viewGroup, this.f4578e);
                if (z4) {
                    g(getIconOrContainer(), (int) (this.f4577d + this.f), 49);
                    f(textView, 1.0f, 1.0f, 0);
                    float f3 = this.f4579g;
                    f(textView2, f3, f3, 4);
                } else {
                    g(getIconOrContainer(), this.f4577d, 49);
                    float f7 = this.f4580h;
                    f(textView, f7, f7, 4);
                    f(textView2, 1.0f, 1.0f, 0);
                }
            } else if (i3 == 2) {
                g(getIconOrContainer(), this.f4577d, 17);
                textView.setVisibility(8);
                textView2.setVisibility(8);
            }
        } else if (this.f4582j) {
            if (z4) {
                g(getIconOrContainer(), this.f4577d, 49);
                i(viewGroup, this.f4578e);
                textView.setVisibility(0);
            } else {
                g(getIconOrContainer(), this.f4577d, 17);
                i(viewGroup, 0);
                textView.setVisibility(4);
            }
            textView2.setVisibility(4);
        } else {
            i(viewGroup, this.f4578e);
            if (z4) {
                g(getIconOrContainer(), (int) (this.f4577d + this.f), 49);
                f(textView, 1.0f, 1.0f, 0);
                float f8 = this.f4579g;
                f(textView2, f8, f8, 4);
            } else {
                g(getIconOrContainer(), this.f4577d, 49);
                float f9 = this.f4580h;
                f(textView, f9, f9, 4);
                f(textView2, 1.0f, 1.0f, 0);
            }
        }
        refreshDrawableState();
        setSelected(z4);
    }

    @Override // android.view.View
    public void setEnabled(boolean z4) {
        super.setEnabled(z4);
        this.f4586o.setEnabled(z4);
        this.f4587p.setEnabled(z4);
        this.m.setEnabled(z4);
        if (!z4) {
            WeakHashMap weakHashMap = a1.f9068a;
            q0.d(this, null);
        } else {
            PointerIcon pointerIconB = c0.b(getContext(), 1002);
            WeakHashMap weakHashMap2 = a1.f9068a;
            q0.d(this, pointerIconB);
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.f4591t) {
            return;
        }
        this.f4591t = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = drawable.mutate();
            this.f4592u = drawable;
            ColorStateList colorStateList = this.f4590s;
            if (colorStateList != null) {
                f0.b.h(drawable, colorStateList);
            }
        }
        this.m.setImageDrawable(drawable);
    }

    public void setIconSize(int i3) {
        ImageView imageView = this.m;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = i3;
        layoutParams.height = i3;
        imageView.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.f4590s = colorStateList;
        if (this.f4589r == null || (drawable = this.f4592u) == null) {
            return;
        }
        f0.b.h(drawable, colorStateList);
        this.f4592u.invalidateSelf();
    }

    public void setItemBackground(int i3) {
        setItemBackground(i3 == 0 ? null : c0.c.b(getContext(), i3));
    }

    public void setItemPaddingBottom(int i3) {
        if (this.f4578e != i3) {
            this.f4578e = i3;
            m mVar = this.f4589r;
            if (mVar != null) {
                setChecked(mVar.isChecked());
            }
        }
    }

    public void setItemPaddingTop(int i3) {
        if (this.f4577d != i3) {
            this.f4577d = i3;
            m mVar = this.f4589r;
            if (mVar != null) {
                setChecked(mVar.isChecked());
            }
        }
    }

    public void setItemPosition(int i3) {
        this.f4588q = i3;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f4575b = colorStateList;
        c();
    }

    public void setLabelVisibilityMode(int i3) {
        if (this.f4581i != i3) {
            this.f4581i = i3;
            if (this.B && i3 == 2) {
                this.f4594w = G;
            } else {
                this.f4594w = F;
            }
            h(getWidth());
            m mVar = this.f4589r;
            if (mVar != null) {
                setChecked(mVar.isChecked());
            }
        }
    }

    public void setShifting(boolean z4) {
        if (this.f4582j != z4) {
            this.f4582j = z4;
            m mVar = this.f4589r;
            if (mVar != null) {
                setChecked(mVar.isChecked());
            }
        }
    }

    public void setTextAppearanceActive(int i3) {
        TextView textView = this.f4587p;
        e(textView, i3);
        a(this.f4586o.getTextSize(), textView.getTextSize());
        textView.setTypeface(textView.getTypeface(), 1);
    }

    public void setTextAppearanceInactive(int i3) {
        TextView textView = this.f4586o;
        e(textView, i3);
        a(textView.getTextSize(), this.f4587p.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f4586o.setTextColor(colorStateList);
            this.f4587p.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f4586o.setText(charSequence);
        this.f4587p.setText(charSequence);
        m mVar = this.f4589r;
        if (mVar == null || TextUtils.isEmpty(mVar.f8800q)) {
            setContentDescription(charSequence);
        }
        m mVar2 = this.f4589r;
        if (mVar2 != null && !TextUtils.isEmpty(mVar2.f8801r)) {
            charSequence = this.f4589r.f8801r;
        }
        no.nordicsemi.android.support.v18.scanner.b.m0(this, charSequence);
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.f4576c = drawable;
        c();
    }
}
