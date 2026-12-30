package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.x;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.s2;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.internal.d0;
import com.google.android.material.internal.v;
import com.google.android.material.internal.w;
import java.util.WeakHashMap;
import n0.a1;
import n0.j0;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchView f4735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f4736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ClippableRoundedCornerLayout f4737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FrameLayout f4738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FrameLayout f4739e;
    public final MaterialToolbar f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Toolbar f4740g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f4741h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final EditText f4742i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ImageButton f4743j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final View f4744k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TouchObserverFrameLayout f4745l;
    public SearchBar m;

    public q(SearchView searchView) {
        this.f4735a = searchView;
        this.f4736b = searchView.f4682a;
        this.f4737c = searchView.f4683b;
        this.f4738d = searchView.f4686e;
        this.f4739e = searchView.f;
        this.f = searchView.f4687g;
        this.f4740g = searchView.f4688h;
        this.f4741h = searchView.f4689i;
        this.f4742i = searchView.f4690j;
        this.f4743j = searchView.f4691k;
        this.f4744k = searchView.f4692l;
        this.f4745l = searchView.m;
    }

    public static void a(q qVar, float f) {
        ActionMenuView actionMenuViewG;
        qVar.f4743j.setAlpha(f);
        qVar.f4744k.setAlpha(f);
        qVar.f4745l.setAlpha(f);
        if (!qVar.f4735a.f4700u || (actionMenuViewG = d0.g(qVar.f)) == null) {
            return;
        }
        actionMenuViewG.setAlpha(f);
    }

    public final void b(AnimatorSet animatorSet) {
        ImageButton imageButtonI = d0.i(this.f);
        if (imageButtonI == null) {
            return;
        }
        Drawable drawableR = m2.a.R(imageButtonI.getDrawable());
        if (!this.f4735a.f4699t) {
            if (drawableR instanceof g.a) {
                g.a aVar = (g.a) drawableR;
                if (aVar.f8455i != 1.0f) {
                    aVar.f8455i = 1.0f;
                    aVar.invalidateSelf();
                }
            }
            if (drawableR instanceof com.google.android.material.internal.e) {
                ((com.google.android.material.internal.e) drawableR).a(1.0f);
                return;
            }
            return;
        }
        if (drawableR instanceof g.a) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new k(0, (g.a) drawableR));
            animatorSet.playTogether(valueAnimatorOfFloat);
        }
        if (drawableR instanceof com.google.android.material.internal.e) {
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.addUpdateListener(new k(1, (com.google.android.material.internal.e) drawableR));
            animatorSet.playTogether(valueAnimatorOfFloat2);
        }
    }

    public final AnimatorSet c(boolean z4) {
        int i3;
        AnimatorSet animatorSet = new AnimatorSet();
        TimeInterpolator timeInterpolator = z4 ? a4.a.f172a : a4.a.f173b;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z4 ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(w.a(z4, timeInterpolator));
        valueAnimatorOfFloat.addUpdateListener(new com.google.android.material.internal.h(new x(14), this.f4736b));
        SearchView searchView = this.f4735a;
        Rect rect = new Rect(searchView.getLeft(), searchView.getTop(), searchView.getRight(), searchView.getBottom());
        int[] iArr = new int[2];
        this.m.getLocationOnScreen(iArr);
        int i6 = iArr[0];
        int i7 = iArr[1];
        int[] iArr2 = new int[2];
        this.f4737c.getLocationOnScreen(iArr2);
        int i8 = i6 - iArr2[0];
        int i9 = i7 - iArr2[1];
        Rect rect2 = new Rect(i8, i9, this.m.getWidth() + i8, this.m.getHeight() + i9);
        final Rect rect3 = new Rect(rect2);
        final float cornerSize = this.m.getCornerSize();
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new v(rect3), rect2, rect);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.j
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                q qVar = this.f4724a;
                qVar.getClass();
                float animatedFraction = (1.0f - valueAnimator.getAnimatedFraction()) * cornerSize;
                ClippableRoundedCornerLayout clippableRoundedCornerLayout = qVar.f4737c;
                clippableRoundedCornerLayout.getClass();
                Rect rect4 = rect3;
                RectF rectF = new RectF(rect4.left, rect4.top, rect4.right, rect4.bottom);
                if (clippableRoundedCornerLayout.f4421a == null) {
                    clippableRoundedCornerLayout.f4421a = new Path();
                }
                clippableRoundedCornerLayout.f4421a.reset();
                clippableRoundedCornerLayout.f4421a.addRoundRect(rectF, animatedFraction, animatedFraction, Path.Direction.CW);
                clippableRoundedCornerLayout.f4421a.close();
                clippableRoundedCornerLayout.invalidate();
            }
        });
        valueAnimatorOfObject.setDuration(z4 ? 300L : 250L);
        a1.a aVar = a4.a.f173b;
        valueAnimatorOfObject.setInterpolator(w.a(z4, aVar));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(z4 ? 50L : 42L);
        valueAnimatorOfFloat2.setStartDelay(z4 ? 250L : 0L);
        LinearInterpolator linearInterpolator = a4.a.f172a;
        valueAnimatorOfFloat2.setInterpolator(w.a(z4, linearInterpolator));
        valueAnimatorOfFloat2.addUpdateListener(new com.google.android.material.internal.h(new x(14), this.f4743j));
        AnimatorSet animatorSet2 = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat3.setDuration(z4 ? 150L : 83L);
        valueAnimatorOfFloat3.setStartDelay(z4 ? 75L : 0L);
        valueAnimatorOfFloat3.setInterpolator(w.a(z4, linearInterpolator));
        View view = this.f4744k;
        TouchObserverFrameLayout touchObserverFrameLayout = this.f4745l;
        valueAnimatorOfFloat3.addUpdateListener(new com.google.android.material.internal.h(new x(14), view, touchObserverFrameLayout));
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat((touchObserverFrameLayout.getHeight() * 0.050000012f) / 2.0f, 0.0f);
        valueAnimatorOfFloat4.setDuration(z4 ? 300L : 250L);
        valueAnimatorOfFloat4.setInterpolator(w.a(z4, aVar));
        valueAnimatorOfFloat4.addUpdateListener(com.google.android.material.internal.h.a(view));
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.95f, 1.0f);
        valueAnimatorOfFloat5.setDuration(z4 ? 300L : 250L);
        valueAnimatorOfFloat5.setInterpolator(w.a(z4, aVar));
        valueAnimatorOfFloat5.addUpdateListener(new com.google.android.material.internal.h(new x(13), touchObserverFrameLayout));
        int i10 = 2;
        animatorSet2.playTogether(valueAnimatorOfFloat3, valueAnimatorOfFloat4, valueAnimatorOfFloat5);
        AnimatorSet animatorSet3 = new AnimatorSet();
        MaterialToolbar materialToolbar = this.f;
        View viewI = d0.i(materialToolbar);
        if (viewI == null) {
            i3 = 1;
        } else {
            ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(e(viewI), 0.0f);
            valueAnimatorOfFloat6.addUpdateListener(new com.google.android.material.internal.h(new x(11), viewI));
            i10 = 2;
            ValueAnimator valueAnimatorOfFloat7 = ValueAnimator.ofFloat(f(), 0.0f);
            i3 = 1;
            valueAnimatorOfFloat7.addUpdateListener(com.google.android.material.internal.h.a(viewI));
            animatorSet3.playTogether(valueAnimatorOfFloat6, valueAnimatorOfFloat7);
        }
        b(animatorSet3);
        View viewG = d0.g(materialToolbar);
        if (viewG != null) {
            float[] fArr = new float[i10];
            fArr[0] = d(viewG);
            fArr[i3] = 0.0f;
            ValueAnimator valueAnimatorOfFloat8 = ValueAnimator.ofFloat(fArr);
            View[] viewArr = new View[i3];
            viewArr[0] = viewG;
            int i11 = i3;
            valueAnimatorOfFloat8.addUpdateListener(new com.google.android.material.internal.h(new x(11), viewArr));
            float[] fArr2 = new float[2];
            fArr2[0] = f();
            fArr2[i11] = 0.0f;
            ValueAnimator valueAnimatorOfFloat9 = ValueAnimator.ofFloat(fArr2);
            View[] viewArr2 = new View[i11];
            viewArr2[0] = viewG;
            valueAnimatorOfFloat9.addUpdateListener(com.google.android.material.internal.h.a(viewArr2));
            Animator[] animatorArr = new Animator[2];
            animatorArr[0] = valueAnimatorOfFloat8;
            animatorArr[i11] = valueAnimatorOfFloat9;
            animatorSet3.playTogether(animatorArr);
        }
        animatorSet3.setDuration(z4 ? 300L : 250L);
        animatorSet3.setInterpolator(w.a(z4, aVar));
        Animator animatorH = h(z4, false, this.f4738d);
        Toolbar toolbar = this.f4740g;
        Animator animatorH2 = h(z4, false, toolbar);
        ValueAnimator valueAnimatorOfFloat10 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat10.setDuration(z4 ? 300L : 250L);
        valueAnimatorOfFloat10.setInterpolator(w.a(z4, aVar));
        if (searchView.f4700u) {
            valueAnimatorOfFloat10.addUpdateListener(new c5.e(d0.g(toolbar), d0.g(materialToolbar)));
        }
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfObject, valueAnimatorOfFloat2, animatorSet2, animatorSet3, animatorH, animatorH2, valueAnimatorOfFloat10, h(z4, true, this.f4742i), h(z4, true, this.f4741h));
        animatorSet.addListener(new s2(this, z4));
        return animatorSet;
    }

    public final int d(View view) {
        int iB = n0.o.b((ViewGroup.MarginLayoutParams) view.getLayoutParams());
        return d0.l(this.m) ? this.m.getLeft() - iB : (this.m.getRight() - this.f4735a.getWidth()) + iB;
    }

    public final int e(View view) {
        int iC = n0.o.c((ViewGroup.MarginLayoutParams) view.getLayoutParams());
        SearchBar searchBar = this.m;
        WeakHashMap weakHashMap = a1.f9068a;
        int iF = j0.f(searchBar);
        return d0.l(this.m) ? ((this.m.getWidth() - this.m.getRight()) + iC) - iF : (this.m.getLeft() - iC) + iF;
    }

    public final int f() {
        FrameLayout frameLayout = this.f4739e;
        return ((this.m.getBottom() + this.m.getTop()) / 2) - ((frameLayout.getBottom() + frameLayout.getTop()) / 2);
    }

    public final AnimatorSet g(boolean z4) {
        AnimatorSet animatorSet = new AnimatorSet();
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.f4737c;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(clippableRoundedCornerLayout.getHeight(), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.h.a(clippableRoundedCornerLayout));
        animatorSet.playTogether(valueAnimatorOfFloat);
        b(animatorSet);
        animatorSet.setInterpolator(w.a(z4, a4.a.f173b));
        animatorSet.setDuration(z4 ? 350L : 300L);
        return animatorSet;
    }

    public final AnimatorSet h(boolean z4, boolean z6, View view) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(z6 ? e(view) : d(view), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new com.google.android.material.internal.h(new x(11), view));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f(), 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(com.google.android.material.internal.h.a(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(z4 ? 300L : 250L);
        animatorSet.setInterpolator(w.a(z4, a4.a.f173b));
        return animatorSet;
    }
}
