package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.internal.d0;
import com.yscoco.kanha.R;
import j.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;
import n0.o0;
import y4.j;

/* JADX INFO: loaded from: classes.dex */
public class MaterialToolbar extends Toolbar {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final ImageView.ScaleType[] f3972d0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    public Integer U;
    public boolean V;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f3973a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public ImageView.ScaleType f3974b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Boolean f3975c0;

    public MaterialToolbar(Context context) {
        this(context, null);
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f3974b0;
    }

    public Integer getNavigationIconTint() {
        return this.U;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public final void m(int i3) {
        Menu menu = getMenu();
        boolean z4 = menu instanceof k;
        if (z4) {
            ((k) menu).y();
        }
        super.m(i3);
        if (z4) {
            ((k) menu).x();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        no.nordicsemi.android.support.v18.scanner.b.l0(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        ImageView imageView;
        Drawable drawable;
        super.onLayout(z4, i3, i6, i7, i8);
        androidx.viewpager2.widget.a aVar = d0.f4499c;
        ImageView imageView2 = null;
        if (this.V || this.f3973a0) {
            ArrayList arrayListJ = d0.j(this, getTitle());
            TextView textView = arrayListJ.isEmpty() ? null : (TextView) Collections.min(arrayListJ, aVar);
            ArrayList arrayListJ2 = d0.j(this, getSubtitle());
            TextView textView2 = arrayListJ2.isEmpty() ? null : (TextView) Collections.max(arrayListJ2, aVar);
            if (textView != null || textView2 != null) {
                int measuredWidth = getMeasuredWidth();
                int i9 = measuredWidth / 2;
                int paddingLeft = getPaddingLeft();
                int paddingRight = measuredWidth - getPaddingRight();
                for (int i10 = 0; i10 < getChildCount(); i10++) {
                    View childAt = getChildAt(i10);
                    if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                        if (childAt.getRight() < i9 && childAt.getRight() > paddingLeft) {
                            paddingLeft = childAt.getRight();
                        }
                        if (childAt.getLeft() > i9 && childAt.getLeft() < paddingRight) {
                            paddingRight = childAt.getLeft();
                        }
                    }
                }
                Pair pair = new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
                if (this.V && textView != null) {
                    x(textView, pair);
                }
                if (this.f3973a0 && textView2 != null) {
                    x(textView2, pair);
                }
            }
        }
        Drawable logo = getLogo();
        if (logo != null) {
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt2 = getChildAt(i11);
                if ((childAt2 instanceof ImageView) && (drawable = (imageView = (ImageView) childAt2).getDrawable()) != null && drawable.getConstantState() != null && drawable.getConstantState().equals(logo.getConstantState())) {
                    imageView2 = imageView;
                    break;
                }
            }
        }
        if (imageView2 != null) {
            Boolean bool = this.f3975c0;
            if (bool != null) {
                imageView2.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f3974b0;
            if (scaleType != null) {
                imageView2.setScaleType(scaleType);
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        no.nordicsemi.android.support.v18.scanner.b.j0(this, f);
    }

    public void setLogoAdjustViewBounds(boolean z4) {
        Boolean bool = this.f3975c0;
        if (bool == null || bool.booleanValue() != z4) {
            this.f3975c0 = Boolean.valueOf(z4);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.f3974b0 != scaleType) {
            this.f3974b0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null && this.U != null) {
            drawable = drawable.mutate();
            f0.b.g(drawable, this.U.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i3) {
        this.U = Integer.valueOf(i3);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z4) {
        if (this.f3973a0 != z4) {
            this.f3973a0 = z4;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z4) {
        if (this.V != z4) {
            this.V = z4;
            requestLayout();
        }
    }

    public final void x(TextView textView, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = textView.getMeasuredWidth();
        int i3 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i6 = measuredWidth2 + i3;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i3, 0), Math.max(i6 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i3 += iMax;
            i6 -= iMax;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i6 - i3, 1073741824), textView.getMeasuredHeightAndState());
        }
        textView.layout(i3, textView.getTop(), i6, textView.getBottom());
    }

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    public MaterialToolbar(Context context, AttributeSet attributeSet, int i3) {
        super(d5.a.a(context, attributeSet, i3, R.style.Widget_MaterialComponents_Toolbar), attributeSet, i3);
        Context context2 = getContext();
        TypedArray typedArrayM = d0.m(context2, attributeSet, z3.a.K, i3, R.style.Widget_MaterialComponents_Toolbar, new int[0]);
        if (typedArrayM.hasValue(2)) {
            setNavigationIconTint(typedArrayM.getColor(2, -1));
        }
        this.V = typedArrayM.getBoolean(4, false);
        this.f3973a0 = typedArrayM.getBoolean(3, false);
        int i6 = typedArrayM.getInt(1, -1);
        if (i6 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f3972d0;
            if (i6 < scaleTypeArr.length) {
                this.f3974b0 = scaleTypeArr[i6];
            }
        }
        if (typedArrayM.hasValue(0)) {
            this.f3975c0 = Boolean.valueOf(typedArrayM.getBoolean(0, false));
        }
        typedArrayM.recycle();
        Drawable background = getBackground();
        if (background == null || (background instanceof ColorDrawable)) {
            j jVar = new j();
            jVar.m(ColorStateList.valueOf(background != null ? ((ColorDrawable) background).getColor() : 0));
            jVar.k(context2);
            WeakHashMap weakHashMap = a1.f9068a;
            jVar.l(o0.i(this));
            i0.q(this, jVar);
        }
    }
}
