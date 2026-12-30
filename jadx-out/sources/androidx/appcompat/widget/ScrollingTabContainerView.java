package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.AdapterView;
import android.widget.HorizontalScrollView;
import android.widget.SpinnerAdapter;
import com.yscoco.kanha.R;

/* JADX INFO: loaded from: classes.dex */
public class ScrollingTabContainerView extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayoutCompat f640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AppCompatSpinner f641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f643e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f644g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f645h;

    static {
        new DecelerateInterpolator();
    }

    public ScrollingTabContainerView(Context context) {
        super(context);
        new s2(0, this);
        setHorizontalScrollBarEnabled(false);
        com.airbnb.lottie.c cVarA = com.airbnb.lottie.c.a(context);
        setContentHeight(cVarA.c());
        this.f = cVarA.f2969a.getResources().getDimensionPixelSize(R.dimen.abc_action_bar_stacked_tab_max_width);
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(getContext(), null, R.attr.actionBarTabBarStyle);
        linearLayoutCompat.setMeasureWithLargestChildEnabled(true);
        linearLayoutCompat.setGravity(17);
        linearLayoutCompat.setLayoutParams(new y1(-2, -1));
        this.f640b = linearLayoutCompat;
        addView(linearLayoutCompat, new ViewGroup.LayoutParams(-2, -1));
    }

    public final void a() {
        AppCompatSpinner appCompatSpinner = this.f641c;
        if (appCompatSpinner == null || appCompatSpinner.getParent() != this) {
            return;
        }
        removeView(this.f641c);
        addView(this.f640b, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f641c.getSelectedItemPosition());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        i iVar = this.f639a;
        if (iVar != null) {
            post(iVar);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        com.airbnb.lottie.c cVarA = com.airbnb.lottie.c.a(getContext());
        setContentHeight(cVarA.c());
        this.f = cVarA.f2969a.getResources().getDimensionPixelSize(R.dimen.abc_action_bar_stacked_tab_max_width);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i iVar = this.f639a;
        if (iVar != null) {
            removeCallbacks(iVar);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i3, long j2) {
        ((r2) view).getClass();
        throw null;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i3, int i6) {
        int mode = View.MeasureSpec.getMode(i3);
        boolean z4 = mode == 1073741824;
        setFillViewport(z4);
        LinearLayoutCompat linearLayoutCompat = this.f640b;
        int childCount = linearLayoutCompat.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f643e = -1;
        } else {
            if (childCount > 2) {
                this.f643e = (int) (View.MeasureSpec.getSize(i3) * 0.4f);
            } else {
                this.f643e = View.MeasureSpec.getSize(i3) / 2;
            }
            this.f643e = Math.min(this.f643e, this.f);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f644g, 1073741824);
        if (z4 || !this.f642d) {
            a();
        } else {
            linearLayoutCompat.measure(0, iMakeMeasureSpec);
            if (linearLayoutCompat.getMeasuredWidth() > View.MeasureSpec.getSize(i3)) {
                AppCompatSpinner appCompatSpinner = this.f641c;
                if (appCompatSpinner == null || appCompatSpinner.getParent() != this) {
                    if (this.f641c == null) {
                        AppCompatSpinner appCompatSpinner2 = new AppCompatSpinner(getContext(), null, R.attr.actionDropDownStyle);
                        appCompatSpinner2.setLayoutParams(new y1(-2, -1));
                        appCompatSpinner2.setOnItemSelectedListener(this);
                        this.f641c = appCompatSpinner2;
                    }
                    removeView(linearLayoutCompat);
                    addView(this.f641c, new ViewGroup.LayoutParams(-2, -1));
                    if (this.f641c.getAdapter() == null) {
                        this.f641c.setAdapter((SpinnerAdapter) new q2(this));
                    }
                    Runnable runnable = this.f639a;
                    if (runnable != null) {
                        removeCallbacks(runnable);
                        this.f639a = null;
                    }
                    this.f641c.setSelection(this.f645h);
                }
            } else {
                a();
            }
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i3, iMakeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (!z4 || measuredWidth == measuredWidth2) {
            return;
        }
        setTabSelected(this.f645h);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }

    public void setAllowCollapse(boolean z4) {
        this.f642d = z4;
    }

    public void setContentHeight(int i3) {
        this.f644g = i3;
        requestLayout();
    }

    public void setTabSelected(int i3) {
        this.f645h = i3;
        LinearLayoutCompat linearLayoutCompat = this.f640b;
        int childCount = linearLayoutCompat.getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = linearLayoutCompat.getChildAt(i6);
            boolean z4 = i6 == i3;
            childAt.setSelected(z4);
            if (z4) {
                View childAt2 = linearLayoutCompat.getChildAt(i3);
                Runnable runnable = this.f639a;
                if (runnable != null) {
                    removeCallbacks(runnable);
                }
                i iVar = new i(1, this, childAt2);
                this.f639a = iVar;
                post(iVar);
            }
            i6++;
        }
        AppCompatSpinner appCompatSpinner = this.f641c;
        if (appCompatSpinner == null || i3 < 0) {
            return;
        }
        appCompatSpinner.setSelection(i3);
    }
}
