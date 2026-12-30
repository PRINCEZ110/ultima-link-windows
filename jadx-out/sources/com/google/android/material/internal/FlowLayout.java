package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.yscoco.kanha.R;
import java.util.WeakHashMap;
import n0.a1;
import n0.j0;

/* JADX INFO: loaded from: classes.dex */
public class FlowLayout extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4425d;

    public FlowLayout(Context context) {
        this(context, null);
    }

    public boolean a() {
        return this.f4424c;
    }

    public int getItemSpacing() {
        return this.f4423b;
    }

    public int getLineSpacing() {
        return this.f4422a;
    }

    public int getRowCount() {
        return this.f4425d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        int iB;
        int iC;
        if (getChildCount() == 0) {
            this.f4425d = 0;
            return;
        }
        this.f4425d = 1;
        WeakHashMap weakHashMap = a1.f9068a;
        boolean z6 = j0.d(this) == 1;
        int paddingRight = z6 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = z6 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int i9 = (i7 - i3) - paddingLeft;
        int measuredWidth = paddingRight;
        int i10 = paddingTop;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 8) {
                childAt.setTag(R.id.row_index_key, -1);
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    iC = n0.o.c(marginLayoutParams);
                    iB = n0.o.b(marginLayoutParams);
                } else {
                    iB = 0;
                    iC = 0;
                }
                int measuredWidth2 = childAt.getMeasuredWidth() + measuredWidth + iC;
                if (!this.f4424c && measuredWidth2 > i9) {
                    i10 = this.f4422a + paddingTop;
                    this.f4425d++;
                    measuredWidth = paddingRight;
                }
                childAt.setTag(R.id.row_index_key, Integer.valueOf(this.f4425d - 1));
                int i12 = measuredWidth + iC;
                int measuredWidth3 = childAt.getMeasuredWidth() + i12;
                int measuredHeight = childAt.getMeasuredHeight() + i10;
                if (z6) {
                    childAt.layout(i9 - measuredWidth3, i10, (i9 - measuredWidth) - iC, measuredHeight);
                } else {
                    childAt.layout(i12, i10, measuredWidth3, measuredHeight);
                }
                measuredWidth += childAt.getMeasuredWidth() + iC + iB + this.f4423b;
                paddingTop = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i6) {
        int i7;
        int i8;
        int i9;
        int size = View.MeasureSpec.getSize(i3);
        int mode = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i6);
        int mode2 = View.MeasureSpec.getMode(i6);
        int i10 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i10 - getPaddingRight();
        int i11 = paddingTop;
        int i12 = 0;
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i3, i6);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i9 = marginLayoutParams.leftMargin;
                    i8 = marginLayoutParams.rightMargin;
                } else {
                    i8 = 0;
                    i9 = 0;
                }
                int i14 = i8;
                if (childAt.getMeasuredWidth() + paddingLeft + i9 > paddingRight && !a()) {
                    paddingLeft = getPaddingLeft();
                    i11 = paddingTop + this.f4422a;
                }
                int measuredWidth = childAt.getMeasuredWidth() + paddingLeft + i9;
                int measuredHeight = childAt.getMeasuredHeight() + i11;
                if (measuredWidth > i12) {
                    i12 = measuredWidth;
                }
                int measuredWidth2 = childAt.getMeasuredWidth() + i9 + i14 + this.f4423b + paddingLeft;
                if (i13 == getChildCount() - 1) {
                    i12 += i14;
                }
                paddingLeft = measuredWidth2;
                paddingTop = measuredHeight;
            }
        }
        int paddingRight2 = getPaddingRight() + i12;
        int paddingBottom = getPaddingBottom() + paddingTop;
        if (mode != Integer.MIN_VALUE) {
            i7 = 1073741824;
            if (mode != 1073741824) {
                size = paddingRight2;
            }
        } else {
            i7 = 1073741824;
            size = Math.min(paddingRight2, size);
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(paddingBottom, size2);
        } else if (mode2 != i7) {
            size2 = paddingBottom;
        }
        setMeasuredDimension(size, size2);
    }

    public void setItemSpacing(int i3) {
        this.f4423b = i3;
    }

    public void setLineSpacing(int i3) {
        this.f4422a = i3;
    }

    public void setSingleLine(boolean z4) {
        this.f4424c = z4;
    }

    public FlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlowLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f4424c = false;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, z3.a.f11185t, 0, 0);
        this.f4422a = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f4423b = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }
}
