package androidx.viewpager.widget;

import a0.u;
import a3.l;
import a3.n;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.customview.view.AbsSavedState;
import c0.c;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;
import n0.o0;
import q1.e;
import q1.f;
import q1.g;
import q1.h;
import q1.i;
import q1.j;

/* JADX INFO: loaded from: classes.dex */
public class ViewPager extends ViewGroup {
    public static final int[] J = {R.attr.layout_gravity};
    public static final e K = new e(0);
    public boolean A;
    public boolean B;
    public int C;
    public ArrayList D;
    public j E;
    public j F;
    public ArrayList G;
    public final l H;
    public int I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f2488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f2489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f2490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Scroller f2491e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f2492g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f2493h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f2494i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2495j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2496k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2497l;
    public int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2498n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f2499o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2500p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2501q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2502r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f2503s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f2504t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f2505u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f2506v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public VelocityTracker f2507w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f2508x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public EdgeEffect f2509y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public EdgeEffect f2510z;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2511c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Parcelable f2512d;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f2511c = parcel.readInt();
            this.f2512d = parcel.readParcelable(classLoader);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("FragmentPager.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" position=");
            return n.l(sb, this.f2511c, "}");
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f2511c);
            parcel.writeParcelable(this.f2512d, i3);
        }
    }

    public ViewPager(Context context) {
        super(context);
        this.f2487a = new ArrayList();
        this.f2488b = new g();
        this.f2489c = new Rect();
        this.f2490d = null;
        this.f2493h = -3.4028235E38f;
        this.f2494i = Float.MAX_VALUE;
        this.m = 1;
        this.f2506v = -1;
        this.A = true;
        this.H = new l(15, this);
        this.I = 0;
        g();
    }

    public static boolean b(int i3, int i6, int i7, View view, boolean z4) {
        int i8;
        if (!(view instanceof ViewGroup)) {
            return z4 ? false : false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int scrollX = view.getScrollX();
        int scrollY = view.getScrollY();
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            int i9 = i6 + scrollX;
            if (i9 < childAt.getLeft() || i9 >= childAt.getRight() || (i8 = i7 + scrollY) < childAt.getTop() || i8 >= childAt.getBottom() || !b(i3, i9 - childAt.getLeft(), i8 - childAt.getTop(), childAt, true)) {
            }
        }
        if (z4 || !view.canScrollHorizontally(-i3)) {
        }
        return true;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z4) {
        if (this.f2497l != z4) {
            this.f2497l = z4;
        }
    }

    public final boolean a(int i3) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
            break;
        }
        if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(viewFindFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        sb.append(" => ");
                        sb.append(parent2.getClass().getSimpleName());
                    }
                    Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                    viewFindFocus = null;
                    break;
                }
                if (parent == this) {
                    break;
                }
                parent = parent.getParent();
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i3);
        boolean zRequestFocus = false;
        if (viewFindNextFocus != null && viewFindNextFocus != viewFindFocus) {
            Rect rect = this.f2489c;
            if (i3 == 17) {
                int i6 = d(viewFindNextFocus, rect).left;
                int i7 = d(viewFindFocus, rect).left;
                if (viewFindFocus == null || i6 < i7) {
                    zRequestFocus = viewFindNextFocus.requestFocus();
                }
            } else if (i3 == 66) {
                int i8 = d(viewFindNextFocus, rect).left;
                int i9 = d(viewFindFocus, rect).left;
                if (viewFindFocus == null || i8 > i9) {
                    zRequestFocus = viewFindNextFocus.requestFocus();
                }
            }
        } else if (i3 != 17) {
        }
        if (zRequestFocus) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i3));
        }
        return zRequestFocus;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i3, int i6) {
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                if (getChildAt(i7).getVisibility() == 0) {
                    e();
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i6 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList arrayList) {
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            if (getChildAt(i3).getVisibility() == 0) {
                e();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateDefaultLayoutParams();
        }
        h hVar = (h) layoutParams;
        boolean z4 = hVar.f9908a | (view.getClass().getAnnotation(f.class) != null);
        hVar.f9908a = z4;
        if (!this.f2496k) {
            super.addView(view, i3, layoutParams);
        } else {
            if (z4) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            addViewInLayout(view, i3, layoutParams);
        }
    }

    public final void c(boolean z4) {
        int i3 = 0;
        boolean z6 = this.I == 2;
        if (z6) {
            setScrollingCacheEnabled(false);
            if (!this.f2491e.isFinished()) {
                this.f2491e.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f2491e.getCurrX();
                int currY = this.f2491e.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        i(currX);
                    }
                }
            }
        }
        while (true) {
            ArrayList arrayList = this.f2487a;
            if (i3 >= arrayList.size()) {
                break;
            }
            ((g) arrayList.get(i3)).getClass();
            i3++;
        }
        if (z6) {
            l lVar = this.H;
            if (!z4) {
                lVar.run();
            } else {
                WeakHashMap weakHashMap = a1.f9068a;
                i0.m(this, lVar);
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i3) {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof h) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.f2491e.isFinished() || !this.f2491e.computeScrollOffset()) {
            c(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f2491e.getCurrX();
        int currY = this.f2491e.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!i(currX)) {
                this.f2491e.abortAnimation();
                scrollTo(0, currY);
            }
        }
        WeakHashMap weakHashMap = a1.f9068a;
        i0.k(this);
    }

    public final Rect d(View view, Rect rect) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left = viewGroup.getLeft() + rect.left;
            rect.right = viewGroup.getRight() + rect.right;
            rect.top = viewGroup.getTop() + rect.top;
            rect.bottom = viewGroup.getBottom() + rect.bottom;
            parent = viewGroup.getParent();
        }
        return rect;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003c  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zA;
        if (!super.dispatchKeyEvent(keyEvent)) {
            if (keyEvent.getAction() != 0) {
                zA = false;
            } else {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 21) {
                    if (keyCode != 22) {
                        if (keyCode != 61) {
                            zA = false;
                        } else if (keyEvent.hasNoModifiers()) {
                            zA = a(2);
                        } else if (keyEvent.hasModifiers(1)) {
                            zA = a(1);
                        } else {
                            zA = false;
                        }
                    } else if (keyEvent.hasModifiers(2)) {
                        zA = false;
                    } else {
                        zA = a(66);
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    zA = false;
                } else {
                    zA = a(17);
                }
            }
            if (!zA) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            if (getChildAt(i3).getVisibility() == 0) {
                e();
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        boolean zDraw = false;
        if (getOverScrollMode() != 0) {
            this.f2509y.finish();
            this.f2510z.finish();
        } else {
            if (!this.f2509y.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate(getPaddingTop() + (-height), this.f2493h * width);
                this.f2509y.setSize(height, width);
                zDraw = this.f2509y.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.f2510z.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f2494i + 1.0f)) * width2);
                this.f2510z.setSize(height2, width2);
                zDraw |= this.f2510z.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        }
        if (zDraw) {
            WeakHashMap weakHashMap = a1.f9068a;
            i0.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f2492g;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    public final void e() {
        ArrayList arrayList = this.f2487a;
        if (arrayList.size() <= 0) {
            return;
        }
        ((g) arrayList.get(0)).getClass();
        throw null;
    }

    public final g f() {
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f2487a;
            if (i3 >= arrayList.size()) {
                return null;
            }
            g gVar = (g) arrayList.get(i3);
            if (gVar.f9906a == 0) {
                return gVar;
            }
            i3++;
        }
    }

    public final void g() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f2491e = new Scroller(context, K);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.f2502r = viewConfiguration.getScaledPagingTouchSlop();
        viewConfiguration.getScaledMaximumFlingVelocity();
        this.f2509y = new EdgeEffect(context);
        this.f2510z = new EdgeEffect(context);
        this.f2508x = (int) (2.0f * f);
        this.f2500p = (int) (f * 16.0f);
        a1.p(this, new com.google.android.material.button.e(6, this));
        if (i0.c(this) == 0) {
            i0.s(this, 1);
        }
        o0.u(this, new u(this));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new h(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public q1.a getAdapter() {
        return null;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i3, int i6) {
        throw null;
    }

    public int getCurrentItem() {
        return 0;
    }

    public int getOffscreenPageLimit() {
        return this.m;
    }

    public int getPageMargin() {
        return this.f;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    public final void h(int i3, float f, int i6) {
        int iMax;
        int width;
        int left;
        if (this.C > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                h hVar = (h) childAt.getLayoutParams();
                if (hVar.f9908a) {
                    int i8 = hVar.f9909b & 7;
                    if (i8 != 1) {
                        if (i8 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i8 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    } else {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i9 = iMax;
                    width = paddingLeft;
                    paddingLeft = i9;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                    paddingLeft = width;
                }
            }
        }
        j jVar = this.E;
        if (jVar != null) {
            jVar.b(i3, f);
        }
        ArrayList arrayList = this.D;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                j jVar2 = (j) this.D.get(i10);
                if (jVar2 != null) {
                    jVar2.b(i3, f);
                }
            }
        }
        j jVar3 = this.F;
        if (jVar3 != null) {
            jVar3.b(i3, f);
        }
        this.B = true;
    }

    public final boolean i(int i3) {
        int i6;
        ArrayList arrayList = this.f2487a;
        if (arrayList.size() == 0) {
            if (!this.A) {
                this.B = false;
                h(0, 0.0f, 0);
                if (!this.B) {
                    throw new IllegalStateException("onPageScrolled did not call superclass implementation");
                }
            }
            return false;
        }
        int clientWidth = getClientWidth();
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f = clientWidth > 0 ? this.f / clientWidth : 0.0f;
        int i7 = -1;
        boolean z4 = true;
        float f3 = 0.0f;
        int i8 = 0;
        g gVar = null;
        while (i8 < arrayList.size()) {
            g gVar2 = (g) arrayList.get(i8);
            if (!z4 && gVar2.f9906a != (i6 = i7 + 1)) {
                g gVar3 = this.f2488b;
                gVar3.f9907b = f3 + 0.0f + f;
                gVar3.f9906a = i6;
                throw null;
            }
            f3 = gVar2.f9907b;
            float f7 = f3 + 0.0f + f;
            if (!z4 && scrollX < f3) {
                break;
            }
            if (scrollX < f7 || i8 == arrayList.size() - 1) {
                gVar = gVar2;
                break;
            }
            i7 = gVar2.f9906a;
            i8++;
            z4 = false;
            gVar = gVar2;
        }
        int clientWidth2 = getClientWidth();
        int i9 = this.f;
        int i10 = clientWidth2 + i9;
        float f8 = clientWidth2;
        int i11 = gVar.f9906a;
        float f9 = ((i3 / f8) - gVar.f9907b) / (0.0f + (i9 / f8));
        this.B = false;
        h(i11, f9, (int) (i10 * f9));
        if (this.B) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    public final void j(int i3, int i6, int i7, int i8) {
        if (i6 > 0 && !this.f2487a.isEmpty()) {
            if (!this.f2491e.isFinished()) {
                this.f2491e.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i6 - getPaddingLeft()) - getPaddingRight()) + i8)) * (((i3 - getPaddingLeft()) - getPaddingRight()) + i7)), getScrollY());
                return;
            }
        }
        g gVarF = f();
        int iMin = (int) ((gVarF != null ? Math.min(gVarF.f9907b, this.f2494i) : 0.0f) * ((i3 - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            c(false);
            scrollTo(iMin, getScrollY());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.H);
        Scroller scroller = this.f2491e;
        if (scroller != null && !scroller.isFinished()) {
            this.f2491e.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f <= 0 || this.f2492g == null) {
            return;
        }
        this.f2487a.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001a, code lost:
    
        if (r13.f2499o != false) goto L84;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instruction units count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        boolean z6;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i9 = i7 - i3;
        int i10 = i8 - i6;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i11 = 0;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                h hVar = (h) childAt.getLayoutParams();
                if (hVar.f9908a) {
                    int i13 = hVar.f9909b;
                    int i14 = i13 & 7;
                    int i15 = i13 & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
                    if (i14 != 1) {
                        if (i14 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i14 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i9 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i15 != 16) {
                            if (i15 != 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i15 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i10 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i16 = paddingLeft + scrollX;
                            childAt.layout(i16, paddingTop, childAt.getMeasuredWidth() + i16, childAt.getMeasuredHeight() + paddingTop);
                            i11++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i10 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i17 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i17;
                        int i18 = paddingLeft + scrollX;
                        childAt.layout(i18, paddingTop, childAt.getMeasuredWidth() + i18, childAt.getMeasuredHeight() + paddingTop);
                        i11++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i9 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i19 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i19;
                    if (i15 != 16) {
                        if (i15 != 48) {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                        } else if (i15 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            iMax2 = (i10 - paddingBottom) - childAt.getMeasuredHeight();
                            paddingBottom += childAt.getMeasuredHeight();
                        }
                        int i110 = paddingLeft + scrollX;
                        childAt.layout(i110, paddingTop, childAt.getMeasuredWidth() + i110, childAt.getMeasuredHeight() + paddingTop);
                        i11++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax2 = Math.max((i10 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    }
                    int i111 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i111;
                    int i112 = paddingLeft + scrollX;
                    childAt.layout(i112, paddingTop, childAt.getMeasuredWidth() + i112, childAt.getMeasuredHeight() + paddingTop);
                    i11++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt2 = getChildAt(i20);
            if (childAt2.getVisibility() != 8 && !((h) childAt2.getLayoutParams()).f9908a) {
                e();
            }
        }
        this.C = i11;
        if (this.A) {
            g gVarF = f();
            int iMax3 = gVarF != null ? (int) (Math.max(this.f2493h, Math.min(gVarF.f9907b, this.f2494i)) * getClientWidth()) : 0;
            z6 = false;
            c(false);
            scrollTo(iMax3, 0);
            i(iMax3);
        } else {
            z6 = false;
        }
        this.A = z6;
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i6) {
        h hVar;
        h hVar2;
        int i7;
        setMeasuredDimension(View.getDefaultSize(0, i3), View.getDefaultSize(0, i6));
        int measuredWidth = getMeasuredWidth();
        this.f2501q = Math.min(measuredWidth / 10, this.f2500p);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i8 = 0;
        while (true) {
            int i9 = 1073741824;
            if (i8 >= childCount) {
                break;
            }
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8 && (hVar2 = (h) childAt.getLayoutParams()) != null && hVar2.f9908a) {
                int i10 = hVar2.f9909b;
                int i11 = i10 & 7;
                int i12 = i10 & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
                boolean z4 = true;
                boolean z6 = i12 == 48 || i12 == 80;
                if (i11 != 3 && i11 != 5) {
                    z4 = false;
                }
                int i13 = Integer.MIN_VALUE;
                if (z6) {
                    i7 = Integer.MIN_VALUE;
                    i13 = 1073741824;
                } else {
                    i7 = z4 ? 1073741824 : Integer.MIN_VALUE;
                }
                int i14 = ((ViewGroup.LayoutParams) hVar2).width;
                if (i14 != -2) {
                    if (i14 == -1) {
                        i14 = paddingLeft;
                    }
                    i13 = 1073741824;
                } else {
                    i14 = paddingLeft;
                }
                int i15 = ((ViewGroup.LayoutParams) hVar2).height;
                if (i15 == -2) {
                    i15 = measuredHeight;
                    i9 = i7;
                } else if (i15 == -1) {
                    i15 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i14, i13), View.MeasureSpec.makeMeasureSpec(i15, i9));
                if (z6) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z4) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i8++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f2495j = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f2496k = false;
        int childCount2 = getChildCount();
        for (int i16 = 0; i16 < childCount2; i16++) {
            View childAt2 = getChildAt(i16);
            if (childAt2.getVisibility() != 8 && ((hVar = (h) childAt2.getLayoutParams()) == null || !hVar.f9908a)) {
                hVar.getClass();
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * 0.0f), 1073741824), this.f2495j);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i3, Rect rect) {
        int i6;
        int i7;
        int i8;
        int childCount = getChildCount();
        if ((i3 & 2) != 0) {
            i7 = 1;
            i8 = childCount;
            i6 = 0;
        } else {
            i6 = childCount - 1;
            i7 = -1;
            i8 = -1;
        }
        while (i6 != i8) {
            if (getChildAt(i6).getVisibility() == 0) {
                e();
            }
            i6 += i7;
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f1527a);
        this.f2490d = savedState.f2512d;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f2511c = 0;
        return savedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i6, int i7, int i8) {
        super.onSizeChanged(i3, i6, i7, i8);
        if (i3 != i7) {
            int i9 = this.f;
            j(i3, i7, i9, i9);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            motionEvent.getEdgeFlags();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.f2496k) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(q1.a aVar) {
        ArrayList arrayList = this.G;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.G.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((i) this.G.get(i3)).c(this);
        }
    }

    public void setCurrentItem(int i3) {
        setScrollingCacheEnabled(false);
    }

    public void setOffscreenPageLimit(int i3) {
        if (i3 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i3 + " too small; defaulting to 1");
            i3 = 1;
        }
        if (i3 != this.m) {
            this.m = i3;
        }
    }

    @Deprecated
    public void setOnPageChangeListener(j jVar) {
        this.E = jVar;
    }

    public void setPageMargin(int i3) {
        int i6 = this.f;
        this.f = i3;
        int width = getWidth();
        j(width, width, i3, i6);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f2492g = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i3) {
        if (this.I == i3) {
            return;
        }
        this.I = i3;
        j jVar = this.E;
        if (jVar != null) {
            jVar.a(i3);
        }
        ArrayList arrayList = this.D;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                j jVar2 = (j) this.D.get(i6);
                if (jVar2 != null) {
                    jVar2.a(i3);
                }
            }
        }
        j jVar3 = this.F;
        if (jVar3 != null) {
            jVar3.a(i3);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f2492g;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        h hVar = new h(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, J);
        hVar.f9909b = typedArrayObtainStyledAttributes.getInteger(0, 48);
        typedArrayObtainStyledAttributes.recycle();
        return hVar;
    }

    public void setPageMarginDrawable(int i3) {
        setPageMarginDrawable(c.b(getContext(), i3));
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2487a = new ArrayList();
        this.f2488b = new g();
        this.f2489c = new Rect();
        this.f2490d = null;
        this.f2493h = -3.4028235E38f;
        this.f2494i = Float.MAX_VALUE;
        this.m = 1;
        this.f2506v = -1;
        this.A = true;
        this.H = new l(15, this);
        this.I = 0;
        g();
    }
}
