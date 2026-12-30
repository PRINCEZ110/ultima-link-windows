package b4;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.search.SearchBar;
import java.util.WeakHashMap;
import n0.a1;
import n0.g2;
import n0.i0;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f2667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f2668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2669e;
    public int f;

    public j() {
        this.f2667c = new Rect();
        this.f2668d = new Rect();
        this.f2669e = 0;
    }

    @Override // y.b
    public final boolean i(CoordinatorLayout coordinatorLayout, View view, int i3, int i6, int i7) {
        AppBarLayout appBarLayoutV;
        g2 lastWindowInsets;
        int i8 = view.getLayoutParams().height;
        if ((i8 != -1 && i8 != -2) || (appBarLayoutV = AppBarLayout.ScrollingViewBehavior.v(coordinatorLayout.o(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i7);
        if (size > 0) {
            WeakHashMap weakHashMap = a1.f9068a;
            if (i0.b(appBarLayoutV) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
                size += lastWindowInsets.a() + lastWindowInsets.d();
            }
        } else {
            size = coordinatorLayout.getHeight();
        }
        int totalScrollRange = appBarLayoutV.getTotalScrollRange() + size;
        int measuredHeight = appBarLayoutV.getMeasuredHeight();
        if (this instanceof SearchBar.ScrollingViewBehavior) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(0.0f);
            totalScrollRange -= measuredHeight;
        }
        coordinatorLayout.w(i3, i6, View.MeasureSpec.makeMeasureSpec(totalScrollRange, i8 == -1 ? 1073741824 : Integer.MIN_VALUE), view);
        return true;
    }

    @Override // b4.k
    public final void t(CoordinatorLayout coordinatorLayout, View view, int i3) {
        AppBarLayout appBarLayoutV = AppBarLayout.ScrollingViewBehavior.v(coordinatorLayout.o(view));
        if (appBarLayoutV == null) {
            coordinatorLayout.v(view, i3);
            this.f2669e = 0;
            return;
        }
        y.e eVar = (y.e) view.getLayoutParams();
        int paddingLeft = coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
        int bottom = appBarLayoutV.getBottom() + ((ViewGroup.MarginLayoutParams) eVar).topMargin;
        int width = (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
        int bottom2 = ((appBarLayoutV.getBottom() + coordinatorLayout.getHeight()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
        Rect rect = this.f2667c;
        rect.set(paddingLeft, bottom, width, bottom2);
        g2 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null) {
            WeakHashMap weakHashMap = a1.f9068a;
            if (i0.b(coordinatorLayout) && !i0.b(view)) {
                rect.left = lastWindowInsets.b() + rect.left;
                rect.right -= lastWindowInsets.c();
            }
        }
        int i6 = eVar.f10788c;
        if (i6 == 0) {
            i6 = 8388659;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        Rect rect2 = this.f2668d;
        n0.m.b(i6, measuredWidth, measuredHeight, rect, rect2, i3);
        int iU = u(appBarLayoutV);
        view.layout(rect2.left, rect2.top - iU, rect2.right, rect2.bottom - iU);
        this.f2669e = rect2.top - appBarLayoutV.getBottom();
    }

    public final int u(View view) {
        int i3;
        if (this.f == 0) {
            return 0;
        }
        float f = 0.0f;
        if (view instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int totalScrollRange = appBarLayout.getTotalScrollRange();
            int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
            y.b bVar = ((y.e) appBarLayout.getLayoutParams()).f10786a;
            int iU = bVar instanceof AppBarLayout.BaseBehavior ? ((AppBarLayout.BaseBehavior) bVar).u() : 0;
            if ((downNestedPreScrollRange == 0 || totalScrollRange + iU > downNestedPreScrollRange) && (i3 = totalScrollRange - downNestedPreScrollRange) != 0) {
                f = (iU / i3) + 1.0f;
            }
        }
        int i6 = this.f;
        return m2.a.d((int) (f * i6), 0, i6);
    }

    public j(int i3) {
        super(0);
        this.f2667c = new Rect();
        this.f2668d = new Rect();
        this.f2669e = 0;
    }
}
