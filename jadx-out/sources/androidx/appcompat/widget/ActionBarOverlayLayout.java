package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import com.jieli.bluetooth.constant.GattError;
import com.yscoco.kanha.R;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements k1, n0.w, n0.x {
    public static final int[] B = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public final androidx.recyclerview.widget.y0 A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ContentFrameLayout f517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContainer f518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l1 f519e;
    public Drawable f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f520g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f521h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f522i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f523j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f524k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f525l;
    public int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Rect f526n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Rect f527o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f528p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public n0.g2 f529q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public n0.g2 f530r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public n0.g2 f531s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public n0.g2 f532t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public e f533u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public OverScroller f534v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ViewPropertyAnimator f535w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final c f536x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final d f537y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final d f538z;

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    public static boolean d(View view, Rect rect, boolean z4) {
        boolean z6;
        f fVar = (f) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) fVar).leftMargin;
        int i6 = rect.left;
        if (i3 != i6) {
            ((ViewGroup.MarginLayoutParams) fVar).leftMargin = i6;
            z6 = true;
        } else {
            z6 = false;
        }
        int i7 = ((ViewGroup.MarginLayoutParams) fVar).topMargin;
        int i8 = rect.top;
        if (i7 != i8) {
            ((ViewGroup.MarginLayoutParams) fVar).topMargin = i8;
            z6 = true;
        }
        int i9 = ((ViewGroup.MarginLayoutParams) fVar).rightMargin;
        int i10 = rect.right;
        if (i9 != i10) {
            ((ViewGroup.MarginLayoutParams) fVar).rightMargin = i10;
            z6 = true;
        }
        if (z4) {
            int i11 = ((ViewGroup.MarginLayoutParams) fVar).bottomMargin;
            int i12 = rect.bottom;
            if (i11 != i12) {
                ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = i12;
                return true;
            }
        }
        return z6;
    }

    @Override // n0.w
    public final void a(View view, View view2, int i3, int i6) {
        if (i6 == 0) {
            onNestedScrollAccepted(view, view2, i3);
        }
    }

    @Override // n0.w
    public final void b(View view, int i3) {
        if (i3 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // n0.w
    public final void c(View view, int i3, int i6, int[] iArr, int i7) {
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof f;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f == null || this.f520g) {
            return;
        }
        if (this.f518d.getVisibility() == 0) {
            translationY = (int) (this.f518d.getTranslationY() + this.f518d.getBottom() + 0.5f);
        } else {
            translationY = 0;
        }
        this.f.setBounds(0, translationY, getWidth(), this.f.getIntrinsicHeight() + translationY);
        this.f.draw(canvas);
    }

    public final void e() {
        removeCallbacks(this.f537y);
        removeCallbacks(this.f538z);
        ViewPropertyAnimator viewPropertyAnimator = this.f535w;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void f(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(B);
        this.f515a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f520g = context.getApplicationInfo().targetSdkVersion < 19;
        this.f534v = new OverScroller(context);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // n0.x
    public final void g(View view, int i3, int i6, int i7, int i8, int i9, int[] iArr) {
        i(view, i3, i6, i7, i8, i9);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f518d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        androidx.recyclerview.widget.y0 y0Var = this.A;
        return y0Var.f2318b | y0Var.f2317a;
    }

    public CharSequence getTitle() {
        k();
        return ((z3) this.f519e).f1022a.getTitle();
    }

    public final void h(int i3) {
        k();
        if (i3 == 2) {
            ((z3) this.f519e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i3 == 5) {
            ((z3) this.f519e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i3 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // n0.w
    public final void i(View view, int i3, int i6, int i7, int i8, int i9) {
        if (i9 == 0) {
            onNestedScroll(view, i3, i6, i7, i8);
        }
    }

    @Override // n0.w
    public final boolean j(View view, View view2, int i3, int i6) {
        return i6 == 0 && onStartNestedScroll(view, view2, i3);
    }

    public final void k() {
        l1 wrapper;
        if (this.f517c == null) {
            this.f517c = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f518d = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof l1) {
                wrapper = (l1) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f519e = wrapper;
        }
    }

    public final void l(Menu menu, j.w wVar) {
        k();
        z3 z3Var = (z3) this.f519e;
        Toolbar toolbar = z3Var.f1022a;
        if (z3Var.m == null) {
            m mVar = new m(toolbar.getContext());
            z3Var.m = mVar;
            mVar.f862i = R.id.action_menu_presenter;
        }
        m mVar2 = z3Var.m;
        mVar2.f859e = wVar;
        j.k kVar = (j.k) menu;
        if (kVar == null && toolbar.f693a == null) {
            return;
        }
        toolbar.f();
        j.k kVar2 = toolbar.f693a.f540p;
        if (kVar2 == kVar) {
            return;
        }
        if (kVar2 != null) {
            kVar2.r(toolbar.L);
            kVar2.r(toolbar.M);
        }
        if (toolbar.M == null) {
            toolbar.M = new t3(toolbar);
        }
        mVar2.f870r = true;
        if (kVar != null) {
            kVar.b(mVar2, toolbar.f701j);
            kVar.b(toolbar.M, toolbar.f701j);
        } else {
            mVar2.h(toolbar.f701j, null);
            toolbar.M.h(toolbar.f701j, null);
            mVar2.f(true);
            toolbar.M.f(true);
        }
        toolbar.f693a.setPopupTheme(toolbar.f702k);
        toolbar.f693a.setPresenter(mVar2);
        toolbar.L = mVar2;
        toolbar.w();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        k();
        n0.g2 g2VarH = n0.g2.h(this, windowInsets);
        boolean zD = d(this.f518d, new Rect(g2VarH.b(), g2VarH.d(), g2VarH.c(), g2VarH.a()), false);
        WeakHashMap weakHashMap = n0.a1.f9068a;
        Rect rect = this.f526n;
        n0.o0.b(this, g2VarH, rect);
        int i3 = rect.left;
        int i6 = rect.top;
        int i7 = rect.right;
        int i8 = rect.bottom;
        n0.e2 e2Var = g2VarH.f9096a;
        n0.g2 g2VarL = e2Var.l(i3, i6, i7, i8);
        this.f529q = g2VarL;
        boolean z4 = true;
        if (!this.f530r.equals(g2VarL)) {
            this.f530r = this.f529q;
            zD = true;
        }
        Rect rect2 = this.f527o;
        if (rect2.equals(rect)) {
            z4 = zD;
        } else {
            rect2.set(rect);
        }
        if (z4) {
            requestLayout();
        }
        return e2Var.a().f9096a.c().f9096a.b().g();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        f(getContext());
        WeakHashMap weakHashMap = n0.a1.f9068a;
        n0.m0.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i10 = ((ViewGroup.MarginLayoutParams) fVar).leftMargin + paddingLeft;
                int i11 = ((ViewGroup.MarginLayoutParams) fVar).topMargin + paddingTop;
                childAt.layout(i10, i11, measuredWidth + i10, measuredHeight + i11);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i6) {
        int measuredHeight;
        n0.y1 w1Var;
        k();
        measureChildWithMargins(this.f518d, i3, 0, i6, 0);
        f fVar = (f) this.f518d.getLayoutParams();
        int iMax = Math.max(0, this.f518d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
        int iMax2 = Math.max(0, this.f518d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f518d.getMeasuredState());
        WeakHashMap weakHashMap = n0.a1.f9068a;
        boolean z4 = (n0.i0.g(this) & GattError.GATT_CONN_CANCEL) != 0;
        if (z4) {
            measuredHeight = this.f515a;
            if (this.f522i && this.f518d.getTabContainer() != null) {
                measuredHeight += this.f515a;
            }
        } else {
            measuredHeight = this.f518d.getVisibility() != 8 ? this.f518d.getMeasuredHeight() : 0;
        }
        Rect rect = this.f526n;
        Rect rect2 = this.f528p;
        rect2.set(rect);
        n0.g2 g2Var = this.f529q;
        this.f531s = g2Var;
        if (this.f521h || z4) {
            e0.c cVarB = e0.c.b(g2Var.b(), this.f531s.d() + measuredHeight, this.f531s.c(), this.f531s.a());
            n0.g2 g2Var2 = this.f531s;
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 30) {
                w1Var = new n0.x1(g2Var2);
            } else {
                w1Var = i7 >= 29 ? new n0.w1(g2Var2) : new n0.u1(g2Var2);
            }
            w1Var.g(cVarB);
            this.f531s = w1Var.b();
        } else {
            rect2.top += measuredHeight;
            rect2.bottom = rect2.bottom;
            this.f531s = g2Var.f9096a.l(0, measuredHeight, 0, 0);
        }
        d(this.f517c, rect2, true);
        if (!this.f532t.equals(this.f531s)) {
            n0.g2 g2Var3 = this.f531s;
            this.f532t = g2Var3;
            n0.a1.b(this.f517c, g2Var3);
        }
        measureChildWithMargins(this.f517c, i3, 0, i6, 0);
        f fVar2 = (f) this.f517c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f517c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar2).leftMargin + ((ViewGroup.MarginLayoutParams) fVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f517c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar2).topMargin + ((ViewGroup.MarginLayoutParams) fVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f517c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i3, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i6, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f3, boolean z4) {
        if (!this.f523j || !z4) {
            return false;
        }
        this.f534v.fling(0, 0, 0, (int) f3, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f534v.getFinalY() > this.f518d.getHeight()) {
            e();
            this.f538z.run();
        } else {
            e();
            this.f537y.run();
        }
        this.f524k = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f3) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i3, int i6, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i3, int i6, int i7, int i8) {
        int i9 = this.f525l + i6;
        this.f525l = i9;
        setActionBarHideOffset(i9);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i3) {
        androidx.appcompat.app.x0 x0Var;
        i.k kVar;
        this.A.f2317a = i3;
        this.f525l = getActionBarHideOffset();
        e();
        e eVar = this.f533u;
        if (eVar == null || (kVar = (x0Var = (androidx.appcompat.app.x0) eVar).f450s) == null) {
            return;
        }
        kVar.a();
        x0Var.f450s = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i3) {
        if ((i3 & 2) == 0 || this.f518d.getVisibility() != 0) {
            return false;
        }
        return this.f523j;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f523j || this.f524k) {
            return;
        }
        if (this.f525l <= this.f518d.getHeight()) {
            e();
            postDelayed(this.f537y, 600L);
        } else {
            e();
            postDelayed(this.f538z, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i3) {
        super.onWindowSystemUiVisibilityChanged(i3);
        k();
        int i6 = this.m ^ i3;
        this.m = i3;
        boolean z4 = (i3 & 4) == 0;
        boolean z6 = (i3 & GattError.GATT_CONN_CANCEL) != 0;
        e eVar = this.f533u;
        if (eVar != null) {
            androidx.appcompat.app.x0 x0Var = (androidx.appcompat.app.x0) eVar;
            x0Var.f446o = !z6;
            if (z4 || !z6) {
                if (x0Var.f447p) {
                    x0Var.f447p = false;
                    x0Var.s(true);
                }
            } else if (!x0Var.f447p) {
                x0Var.f447p = true;
                x0Var.s(true);
            }
        }
        if ((i6 & GattError.GATT_CONN_CANCEL) == 0 || this.f533u == null) {
            return;
        }
        WeakHashMap weakHashMap = n0.a1.f9068a;
        n0.m0.c(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i3) {
        super.onWindowVisibilityChanged(i3);
        this.f516b = i3;
        e eVar = this.f533u;
        if (eVar != null) {
            ((androidx.appcompat.app.x0) eVar).f445n = i3;
        }
    }

    public void setActionBarHideOffset(int i3) {
        e();
        this.f518d.setTranslationY(-Math.max(0, Math.min(i3, this.f518d.getHeight())));
    }

    public void setActionBarVisibilityCallback(e eVar) {
        this.f533u = eVar;
        if (getWindowToken() != null) {
            ((androidx.appcompat.app.x0) this.f533u).f445n = this.f516b;
            int i3 = this.m;
            if (i3 != 0) {
                onWindowSystemUiVisibilityChanged(i3);
                WeakHashMap weakHashMap = n0.a1.f9068a;
                n0.m0.c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z4) {
        this.f522i = z4;
    }

    public void setHideOnContentScrollEnabled(boolean z4) {
        if (z4 != this.f523j) {
            this.f523j = z4;
            if (z4) {
                return;
            }
            e();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i3) {
        k();
        z3 z3Var = (z3) this.f519e;
        z3Var.f1025d = i3 != 0 ? u3.f.t(z3Var.f1022a.getContext(), i3) : null;
        z3Var.c();
    }

    public void setLogo(int i3) {
        k();
        z3 z3Var = (z3) this.f519e;
        z3Var.f1026e = i3 != 0 ? u3.f.t(z3Var.f1022a.getContext(), i3) : null;
        z3Var.c();
    }

    public void setOverlayMode(boolean z4) {
        this.f521h = z4;
        this.f520g = z4 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z4) {
    }

    public void setUiOptions(int i3) {
    }

    @Override // androidx.appcompat.widget.k1
    public void setWindowCallback(Window.Callback callback) {
        k();
        ((z3) this.f519e).f1031k = callback;
    }

    @Override // androidx.appcompat.widget.k1
    public void setWindowTitle(CharSequence charSequence) {
        k();
        z3 z3Var = (z3) this.f519e;
        if (z3Var.f1027g) {
            return;
        }
        Toolbar toolbar = z3Var.f1022a;
        z3Var.f1028h = charSequence;
        if ((z3Var.f1023b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (z3Var.f1027g) {
                n0.a1.q(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f516b = 0;
        this.f526n = new Rect();
        this.f527o = new Rect();
        this.f528p = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        n0.g2 g2Var = n0.g2.f9095b;
        this.f529q = g2Var;
        this.f530r = g2Var;
        this.f531s = g2Var;
        this.f532t = g2Var;
        this.f536x = new c(0, this);
        this.f537y = new d(this, 0);
        this.f538z = new d(this, 1);
        f(context);
        this.A = new androidx.recyclerview.widget.y0();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new f(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        k();
        z3 z3Var = (z3) this.f519e;
        z3Var.f1025d = drawable;
        z3Var.c();
    }
}
