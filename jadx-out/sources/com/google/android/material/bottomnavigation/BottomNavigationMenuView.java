package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;
import com.yscoco.kanha.R;
import j.k;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n0.a1;
import n0.j0;

/* JADX INFO: loaded from: classes.dex */
public class BottomNavigationMenuView extends NavigationBarMenuView {
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public boolean J;
    public final ArrayList K;

    public BottomNavigationMenuView(Context context) {
        super(context);
        this.K = new ArrayList();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
        Resources resources = getResources();
        this.F = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_item_max_width);
        this.G = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_item_min_width);
        this.H = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_active_item_max_width);
        this.I = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_active_item_min_width);
    }

    @Override // com.google.android.material.navigation.NavigationBarMenuView
    public final NavigationBarItemView e(Context context) {
        return new BottomNavigationItemView(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        int childCount = getChildCount();
        int i9 = i7 - i3;
        int i10 = i8 - i6;
        int measuredWidth = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                WeakHashMap weakHashMap = a1.f9068a;
                if (j0.d(this) == 1) {
                    int i12 = i9 - measuredWidth;
                    childAt.layout(i12 - childAt.getMeasuredWidth(), 0, i12, i10);
                } else {
                    childAt.layout(measuredWidth, 0, childAt.getMeasuredWidth() + measuredWidth, i10);
                }
                measuredWidth += childAt.getMeasuredWidth();
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i6) {
        int i7;
        int i8;
        k menu = getMenu();
        int size = View.MeasureSpec.getSize(i3);
        int size2 = menu.l().size();
        int childCount = getChildCount();
        ArrayList arrayList = this.K;
        arrayList.clear();
        int size3 = View.MeasureSpec.getSize(i6);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
        boolean zF = NavigationBarMenuView.f(getLabelVisibilityMode(), size2);
        int i9 = this.H;
        if (zF && this.J) {
            View childAt = getChildAt(getSelectedItemPosition());
            int visibility = childAt.getVisibility();
            int iMax = this.I;
            if (visibility != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i9, Integer.MIN_VALUE), iMakeMeasureSpec);
                iMax = Math.max(iMax, childAt.getMeasuredWidth());
            }
            int i10 = size2 - (childAt.getVisibility() != 8 ? 1 : 0);
            int iMin = Math.min(size - (this.G * i10), Math.min(iMax, i9));
            int i11 = size - iMin;
            int iMin2 = Math.min(i11 / (i10 != 0 ? i10 : 1), this.F);
            int i12 = i11 - (i10 * iMin2);
            int i13 = 0;
            while (i13 < childCount) {
                if (getChildAt(i13).getVisibility() != 8) {
                    i8 = i13 == getSelectedItemPosition() ? iMin : iMin2;
                    if (i12 > 0) {
                        i8++;
                        i12--;
                    }
                } else {
                    i8 = 0;
                }
                arrayList.add(Integer.valueOf(i8));
                i13++;
            }
        } else {
            int iMin3 = Math.min(size / (size2 != 0 ? size2 : 1), i9);
            int i14 = size - (size2 * iMin3);
            for (int i15 = 0; i15 < childCount; i15++) {
                if (getChildAt(i15).getVisibility() == 8) {
                    i7 = 0;
                } else if (i14 > 0) {
                    i7 = iMin3 + 1;
                    i14--;
                } else {
                    i7 = iMin3;
                }
                arrayList.add(Integer.valueOf(i7));
            }
        }
        int measuredWidth = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt2 = getChildAt(i16);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(((Integer) arrayList.get(i16)).intValue(), 1073741824), iMakeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                measuredWidth = childAt2.getMeasuredWidth() + measuredWidth;
            }
        }
        setMeasuredDimension(measuredWidth, size3);
    }

    public void setItemHorizontalTranslationEnabled(boolean z4) {
        this.J = z4;
    }
}
