package com.google.android.material.search;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.d0;
import com.yscoco.kanha.R;
import com.yscoco.kanha.constant.BundleConstant;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;
import n0.j0;
import n0.o0;

/* JADX INFO: loaded from: classes.dex */
public class SearchBar extends Toolbar {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final /* synthetic */ int f4667n0 = 0;
    public final TextView U;
    public final boolean V;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final boolean f4668a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final y4.f f4669b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final Drawable f4670c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final boolean f4671d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final boolean f4672e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public View f4673f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Integer f4674g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Drawable f4675h0;
    public int i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f4676j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final y4.j f4677k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final AccessibilityManager f4678l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final a f4679m0;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new c();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f4680c;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4680c = parcel.readString();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeString(this.f4680c);
        }
    }

    public SearchBar(Context context) {
        this(context, null);
    }

    private void setNavigationIconDecorative(boolean z4) {
        ImageButton imageButtonI = d0.i(this);
        if (imageButtonI == null) {
            return;
        }
        imageButtonI.setClickable(!z4);
        imageButtonI.setFocusable(!z4);
        Drawable background = imageButtonI.getBackground();
        if (background != null) {
            this.f4675h0 = background;
        }
        imageButtonI.setBackgroundDrawable(z4 ? null : this.f4675h0);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (this.V && this.f4673f0 == null && !(view instanceof ActionMenuView)) {
            this.f4673f0 = view;
            view.setAlpha(0.0f);
        }
        super.addView(view, i3, layoutParams);
    }

    public View getCenterView() {
        return this.f4673f0;
    }

    public float getCompatElevation() {
        y4.j jVar = this.f4677k0;
        if (jVar != null) {
            return jVar.f10934a.m;
        }
        WeakHashMap weakHashMap = a1.f9068a;
        return o0.i(this);
    }

    public float getCornerSize() {
        return this.f4677k0.i();
    }

    public CharSequence getHint() {
        return this.U.getHint();
    }

    public int getMenuResId() {
        return this.i0;
    }

    public int getStrokeColor() {
        return this.f4677k0.f10934a.f10920d.getDefaultColor();
    }

    public float getStrokeWidth() {
        return this.f4677k0.f10934a.f10925j;
    }

    public CharSequence getText() {
        return this.U.getText();
    }

    public TextView getTextView() {
        return this.U;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public final void m(int i3) {
        super.m(i3);
        this.i0 = i3;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        no.nordicsemi.android.support.v18.scanner.b.k0(this, this.f4677k0);
        if (this.f4668a0 && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.m3_searchbar_margin_horizontal);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.m3_searchbar_margin_vertical);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            int i3 = marginLayoutParams.leftMargin;
            if (i3 == 0) {
                i3 = dimensionPixelSize;
            }
            marginLayoutParams.leftMargin = i3;
            int i6 = marginLayoutParams.topMargin;
            if (i6 == 0) {
                i6 = dimensionPixelSize2;
            }
            marginLayoutParams.topMargin = i6;
            int i7 = marginLayoutParams.rightMargin;
            if (i7 != 0) {
                dimensionPixelSize = i7;
            }
            marginLayoutParams.rightMargin = dimensionPixelSize;
            int i8 = marginLayoutParams.bottomMargin;
            if (i8 != 0) {
                dimensionPixelSize2 = i8;
            }
            marginLayoutParams.bottomMargin = dimensionPixelSize2;
        }
        x();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getCanonicalName());
        CharSequence text = getText();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        if (Build.VERSION.SDK_INT >= 26) {
            accessibilityNodeInfo.setHintText(getHint());
            accessibilityNodeInfo.setShowingHintText(zIsEmpty);
        }
        if (zIsEmpty) {
            text = getHint();
        }
        accessibilityNodeInfo.setText(text);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        super.onLayout(z4, i3, i6, i7, i8);
        View view = this.f4673f0;
        if (view == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
        int i9 = measuredWidth + measuredWidth2;
        int measuredHeight = this.f4673f0.getMeasuredHeight();
        int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
        int i10 = measuredHeight + measuredHeight2;
        View view2 = this.f4673f0;
        WeakHashMap weakHashMap = a1.f9068a;
        if (j0.d(this) == 1) {
            view2.layout(getMeasuredWidth() - i9, measuredHeight2, getMeasuredWidth() - measuredWidth2, i10);
        } else {
            view2.layout(measuredWidth2, measuredHeight2, i9, i10);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onMeasure(int i3, int i6) {
        super.onMeasure(i3, i6);
        View view = this.f4673f0;
        if (view != null) {
            view.measure(i3, i6);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f1527a);
        setText(savedState.f4680c);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        CharSequence text = getText();
        savedState.f4680c = text == null ? null : text.toString();
        return savedState;
    }

    public void setCenterView(View view) {
        View view2 = this.f4673f0;
        if (view2 != null) {
            removeView(view2);
            this.f4673f0 = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z4) {
        this.f4676j0 = z4;
        x();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        y4.j jVar = this.f4677k0;
        if (jVar != null) {
            jVar.l(f);
        }
    }

    public void setHint(CharSequence charSequence) {
        this.U.setHint(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        int iP;
        if (this.f4671d0 && drawable != null) {
            Integer num = this.f4674g0;
            if (num != null) {
                iP = num.intValue();
            } else {
                iP = u3.f.p(this, drawable == this.f4670c0 ? R.attr.colorOnSurfaceVariant : R.attr.colorOnSurface);
            }
            drawable = drawable.mutate();
            f0.b.g(drawable, iP);
        }
        super.setNavigationIcon(drawable);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        if (this.f4672e0) {
            return;
        }
        super.setNavigationOnClickListener(onClickListener);
        setNavigationIconDecorative(onClickListener == null);
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z4) {
        this.f4669b0.getClass();
    }

    public void setStrokeColor(int i3) {
        if (getStrokeColor() != i3) {
            this.f4677k0.r(ColorStateList.valueOf(i3));
        }
    }

    public void setStrokeWidth(float f) {
        if (getStrokeWidth() != f) {
            this.f4677k0.s(f);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    public void setText(CharSequence charSequence) {
        this.U.setText(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    public final void x() {
        if (getLayoutParams() instanceof b4.d) {
            b4.d dVar = (b4.d) getLayoutParams();
            if (this.f4676j0) {
                if (dVar.f2653a == 0) {
                    dVar.f2653a = 53;
                }
            } else if (dVar.f2653a == 53) {
                dVar.f2653a = 0;
            }
        }
    }

    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f4681g;

        public ScrollingViewBehavior() {
            this.f4681g = false;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, y.b
        public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            super.d(coordinatorLayout, view, view2);
            if (!this.f4681g && (view2 instanceof AppBarLayout)) {
                this.f4681g = true;
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                appBarLayout.setBackgroundColor(0);
                appBarLayout.setTargetElevation(0.0f);
            }
            return false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4681g = false;
        }
    }

    public SearchBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialSearchBarStyle);
    }

    public void setHint(int i3) {
        this.U.setHint(i3);
    }

    public void setText(int i3) {
        this.U.setText(i3);
    }

    public SearchBar(Context context, AttributeSet attributeSet, int i3) {
        super(d5.a.a(context, attributeSet, i3, R.style.Widget_Material3_SearchBar), attributeSet, i3);
        this.i0 = -1;
        int i6 = 0;
        this.f4679m0 = new a(i6, this);
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", BundleConstant.TITLE) == null) {
                if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "subtitle") != null) {
                    throw new UnsupportedOperationException("SearchBar does not support subtitle. Use hint or text instead.");
                }
            } else {
                throw new UnsupportedOperationException("SearchBar does not support title. Use hint or text instead.");
            }
        }
        Drawable drawableT = u3.f.t(context2, R.drawable.ic_search_black_24);
        this.f4670c0 = drawableT;
        y4.f fVar = new y4.f(12);
        new LinkedHashSet();
        new LinkedHashSet();
        new LinkedHashSet();
        this.f4669b0 = fVar;
        TypedArray typedArrayM = d0.m(context2, attributeSet, z3.a.T, i3, R.style.Widget_Material3_SearchBar, new int[0]);
        y4.p pVarA = y4.p.d(context2, attributeSet, i3, R.style.Widget_Material3_SearchBar).a();
        float dimension = typedArrayM.getDimension(5, 0.0f);
        this.f4668a0 = typedArrayM.getBoolean(3, true);
        this.f4676j0 = typedArrayM.getBoolean(4, true);
        boolean z4 = typedArrayM.getBoolean(7, false);
        this.f4672e0 = typedArrayM.getBoolean(6, false);
        this.f4671d0 = typedArrayM.getBoolean(11, true);
        if (typedArrayM.hasValue(8)) {
            this.f4674g0 = Integer.valueOf(typedArrayM.getColor(8, -1));
        }
        int resourceId = typedArrayM.getResourceId(0, -1);
        String string = typedArrayM.getString(1);
        String string2 = typedArrayM.getString(2);
        float dimension2 = typedArrayM.getDimension(10, -1.0f);
        int color = typedArrayM.getColor(9, 0);
        typedArrayM.recycle();
        if (!z4) {
            setNavigationIcon(getNavigationIcon() != null ? getNavigationIcon() : drawableT);
            setNavigationIconDecorative(true);
        }
        setClickable(true);
        setFocusable(true);
        LayoutInflater.from(context2).inflate(R.layout.mtrl_search_bar, this);
        this.V = true;
        TextView textView = (TextView) findViewById(R.id.search_bar_text_view);
        this.U = textView;
        WeakHashMap weakHashMap = a1.f9068a;
        o0.s(this, dimension);
        if (resourceId != -1) {
            textView.setTextAppearance(resourceId);
        }
        setText(string);
        setHint(string2);
        if (getNavigationIcon() == null) {
            n0.o.h((ViewGroup.MarginLayoutParams) textView.getLayoutParams(), getResources().getDimensionPixelSize(R.dimen.m3_searchbar_text_margin_start_no_navigation_icon));
        }
        y4.j jVar = new y4.j(pVarA);
        this.f4677k0 = jVar;
        jVar.k(getContext());
        this.f4677k0.l(dimension);
        if (dimension2 >= 0.0f) {
            y4.j jVar2 = this.f4677k0;
            jVar2.s(dimension2);
            jVar2.r(ColorStateList.valueOf(color));
        }
        int iP = u3.f.p(this, R.attr.colorSurface);
        int iP2 = u3.f.p(this, R.attr.colorControlHighlight);
        this.f4677k0.m(ColorStateList.valueOf(iP));
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iP2);
        y4.j jVar3 = this.f4677k0;
        i0.q(this, new RippleDrawable(colorStateListValueOf, jVar3, jVar3));
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f4678l0 = accessibilityManager;
        if (accessibilityManager != null) {
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                setFocusableInTouchMode(true);
            }
            addOnAttachStateChangeListener(new b(i6, this));
        }
    }
}
