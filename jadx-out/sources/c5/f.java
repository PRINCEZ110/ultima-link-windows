package c5;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.internal.d0;
import com.google.android.material.tabs.TabLayout;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;

/* JADX INFO: loaded from: classes.dex */
public final class f extends LinearLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f2907c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ValueAnimator f2908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TabLayout f2909b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(TabLayout tabLayout, Context context) {
        super(context);
        this.f2909b = tabLayout;
        setWillNotDraw(false);
    }

    public final void a(int i3) {
        TabLayout tabLayout = this.f2909b;
        if (tabLayout.S == 0 || (tabLayout.getTabSelectedIndicator().getBounds().left == -1 && tabLayout.getTabSelectedIndicator().getBounds().right == -1)) {
            View childAt = getChildAt(i3);
            com.google.android.material.tabs.a aVar = tabLayout.I;
            Drawable drawable = tabLayout.f4839o;
            aVar.getClass();
            RectF rectFA = com.google.android.material.tabs.a.a(tabLayout, childAt);
            drawable.setBounds((int) rectFA.left, drawable.getBounds().top, (int) rectFA.right, drawable.getBounds().bottom);
            tabLayout.f4827a = i3;
        }
    }

    public final void b(int i3) {
        TabLayout tabLayout = this.f2909b;
        Rect bounds = tabLayout.f4839o.getBounds();
        tabLayout.f4839o.setBounds(bounds.left, 0, bounds.right, i3);
        requestLayout();
    }

    public final void c(View view, View view2, float f) {
        TabLayout tabLayout = this.f2909b;
        if (view == null || view.getWidth() <= 0) {
            Drawable drawable = tabLayout.f4839o;
            drawable.setBounds(-1, drawable.getBounds().top, -1, tabLayout.f4839o.getBounds().bottom);
        } else {
            tabLayout.I.b(tabLayout, view, view2, f, tabLayout.f4839o);
        }
        WeakHashMap weakHashMap = a1.f9068a;
        i0.k(this);
    }

    public final void d(int i3, int i6, boolean z4) {
        TabLayout tabLayout = this.f2909b;
        if (tabLayout.f4827a == i3) {
            return;
        }
        View childAt = getChildAt(tabLayout.getSelectedTabPosition());
        View childAt2 = getChildAt(i3);
        if (childAt2 == null) {
            a(tabLayout.getSelectedTabPosition());
            return;
        }
        tabLayout.f4827a = i3;
        e eVar = new e(this, childAt, childAt2);
        if (!z4) {
            this.f2908a.removeAllUpdateListeners();
            this.f2908a.addUpdateListener(eVar);
            return;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f2908a = valueAnimator;
        valueAnimator.setInterpolator(tabLayout.J);
        valueAnimator.setDuration(i6);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.addUpdateListener(eVar);
        valueAnimator.start();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int height;
        TabLayout tabLayout = this.f2909b;
        int iHeight = tabLayout.f4839o.getBounds().height();
        if (iHeight < 0) {
            iHeight = tabLayout.f4839o.getIntrinsicHeight();
        }
        int i3 = tabLayout.B;
        if (i3 == 0) {
            height = getHeight() - iHeight;
            iHeight = getHeight();
        } else if (i3 != 1) {
            height = 0;
            if (i3 != 2) {
                iHeight = i3 != 3 ? 0 : getHeight();
            }
        } else {
            height = (getHeight() - iHeight) / 2;
            iHeight = (getHeight() + iHeight) / 2;
        }
        if (tabLayout.f4839o.getBounds().width() > 0) {
            Rect bounds = tabLayout.f4839o.getBounds();
            tabLayout.f4839o.setBounds(bounds.left, height, bounds.right, iHeight);
            tabLayout.f4839o.draw(canvas);
        }
        super.draw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        super.onLayout(z4, i3, i6, i7, i8);
        ValueAnimator valueAnimator = this.f2908a;
        TabLayout tabLayout = this.f2909b;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            d(tabLayout.getSelectedTabPosition(), -1, false);
            return;
        }
        if (tabLayout.f4827a == -1) {
            tabLayout.f4827a = tabLayout.getSelectedTabPosition();
        }
        a(tabLayout.f4827a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i3, int i6) {
        super.onMeasure(i3, i6);
        if (View.MeasureSpec.getMode(i3) != 1073741824) {
            return;
        }
        TabLayout tabLayout = this.f2909b;
        boolean z4 = true;
        if (tabLayout.f4850z == 1 || tabLayout.C == 2) {
            int childCount = getChildCount();
            int iMax = 0;
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                if (childAt.getVisibility() == 0) {
                    iMax = Math.max(iMax, childAt.getMeasuredWidth());
                }
            }
            if (iMax <= 0) {
                return;
            }
            if (iMax * childCount <= getMeasuredWidth() - (((int) d0.f(getContext(), 16)) * 2)) {
                boolean z6 = false;
                for (int i8 = 0; i8 < childCount; i8++) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i8).getLayoutParams();
                    if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                        layoutParams.width = iMax;
                        layoutParams.weight = 0.0f;
                        z6 = true;
                    }
                }
                z4 = z6;
            } else {
                tabLayout.f4850z = 0;
                tabLayout.j(false);
            }
            if (z4) {
                super.onMeasure(i3, i6);
            }
        }
    }
}
