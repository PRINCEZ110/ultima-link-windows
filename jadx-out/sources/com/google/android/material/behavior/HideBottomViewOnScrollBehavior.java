package com.google.android.material.behavior;

import a3.n;
import a4.a;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.appcompat.widget.c;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.yscoco.kanha.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import y.b;

/* JADX INFO: loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TimeInterpolator f4011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TimeInterpolator f4012e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ViewPropertyAnimator f4015i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f4008a = new LinkedHashSet();
    public int f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4013g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4014h = 0;

    public HideBottomViewOnScrollBehavior() {
    }

    @Override // y.b
    public boolean h(CoordinatorLayout coordinatorLayout, View view, int i3) {
        this.f = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.f4009b = no.nordicsemi.android.support.v18.scanner.b.f0(view.getContext(), R.attr.motionDurationLong2, 225);
        this.f4010c = no.nordicsemi.android.support.v18.scanner.b.f0(view.getContext(), R.attr.motionDurationMedium4, 175);
        this.f4011d = no.nordicsemi.android.support.v18.scanner.b.g0(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, a.f175d);
        this.f4012e = no.nordicsemi.android.support.v18.scanner.b.g0(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, a.f174c);
        return false;
    }

    @Override // y.b
    public final void l(CoordinatorLayout coordinatorLayout, View view, int i3, int i6, int i7, int[] iArr) {
        LinkedHashSet linkedHashSet = this.f4008a;
        if (i3 > 0) {
            if (this.f4013g == 1) {
                return;
            }
            ViewPropertyAnimator viewPropertyAnimator = this.f4015i;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                view.clearAnimation();
            }
            this.f4013g = 1;
            Iterator it = linkedHashSet.iterator();
            if (it.hasNext()) {
                throw n.d(it);
            }
            this.f4015i = view.animate().translationY(this.f + this.f4014h).setInterpolator(this.f4012e).setDuration(this.f4010c).setListener(new c(4, this));
            return;
        }
        if (i3 >= 0 || this.f4013g == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.f4015i;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
            view.clearAnimation();
        }
        this.f4013g = 2;
        Iterator it2 = linkedHashSet.iterator();
        if (it2.hasNext()) {
            throw n.d(it2);
        }
        this.f4015i = view.animate().translationY(0).setInterpolator(this.f4011d).setDuration(this.f4009b).setListener(new c(4, this));
    }

    @Override // y.b
    public boolean p(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i3, int i6) {
        return i3 == 2;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
    }
}
