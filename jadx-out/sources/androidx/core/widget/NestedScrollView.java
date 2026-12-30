package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.recyclerview.widget.y0;
import com.yscoco.lib.util.LicenseUtil;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;
import n0.o0;
import n0.x;

/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements x, n0.u {
    public static final float A = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final j B = new j(0);
    public static final int[] C = {R.attr.fillViewport};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f1470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f1471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OverScroller f1472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EdgeEffect f1473e;
    public final EdgeEffect f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1474g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1475h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1476i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f1477j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1478k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public VelocityTracker f1479l;
    public boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1480n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f1481o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f1482p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f1483q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1484r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int[] f1485s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int[] f1486t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1487u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1488v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public SavedState f1489w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final y0 f1490x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final n0.v f1491y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f1492z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new m();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1493a;

        public final String toString() {
            StringBuilder sb = new StringBuilder("HorizontalScrollView.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" scrollPosition=");
            return a3.n.l(sb, this.f1493a, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f1493a);
        }
    }

    public NestedScrollView(Context context) {
        this(context, null);
    }

    private float getVerticalScrollFactorCompat() {
        if (this.f1492z == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f1492z = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f1492z;
    }

    public static boolean m(View view, NestedScrollView nestedScrollView) {
        if (view == nestedScrollView) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && m((View) parent, nestedScrollView);
    }

    @Override // n0.w
    public final void a(View view, View view2, int i3, int i6) {
        y0 y0Var = this.f1490x;
        if (i6 == 1) {
            y0Var.f2318b = i3;
        } else {
            y0Var.f2317a = i3;
        }
        u(2, i6);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // n0.w
    public final void b(View view, int i3) {
        y0 y0Var = this.f1490x;
        if (i3 == 1) {
            y0Var.f2318b = 0;
        } else {
            y0Var.f2317a = 0;
        }
        w(i3);
    }

    @Override // n0.w
    public final void c(View view, int i3, int i6, int[] iArr, int i7) {
        this.f1491y.c(i3, i6, iArr, null, i7);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:28:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00da  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e0  */
    @Override // android.view.View
    public final void computeScroll() {
        int iRound;
        int[] iArr;
        int i3;
        int scrollRange;
        int overScrollMode;
        OverScroller overScroller = this.f1472d;
        if (overScroller.isFinished()) {
            return;
        }
        overScroller.computeScrollOffset();
        int currY = overScroller.getCurrY();
        int i6 = currY - this.f1488v;
        int height = getHeight();
        EdgeEffect edgeEffect = this.f1473e;
        EdgeEffect edgeEffect2 = this.f;
        if (i6 <= 0 || o3.e.l(edgeEffect) == 0.0f) {
            if (i6 < 0 && o3.e.l(edgeEffect2) != 0.0f) {
                float f = height;
                iRound = Math.round(o3.e.s(edgeEffect2, (i6 * 4.0f) / f, 0.5f) * (f / 4.0f));
                if (iRound != i6) {
                    edgeEffect2.finish();
                }
            }
            int i7 = i6;
            this.f1488v = currY;
            iArr = this.f1486t;
            iArr[1] = 0;
            this.f1491y.c(0, i7, iArr, null, 1);
            i3 = i7 - iArr[1];
            scrollRange = getScrollRange();
            if (i3 != 0) {
                int scrollY = getScrollY();
                q(i3, getScrollX(), scrollY, scrollRange);
                int scrollY2 = getScrollY() - scrollY;
                int i8 = i3 - scrollY2;
                iArr[1] = 0;
                this.f1491y.d(0, scrollY2, 0, i8, this.f1485s, 1, iArr);
                i3 = i8 - iArr[1];
            }
            if (i3 != 0) {
                overScrollMode = getOverScrollMode();
                if (overScrollMode != 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    if (i3 < 0) {
                        if (edgeEffect.isFinished()) {
                            edgeEffect.onAbsorb((int) overScroller.getCurrVelocity());
                        }
                    } else if (edgeEffect2.isFinished()) {
                        edgeEffect2.onAbsorb((int) overScroller.getCurrVelocity());
                    }
                }
                overScroller.abortAnimation();
                w(1);
            }
            if (!overScroller.isFinished()) {
                w(1);
            } else {
                WeakHashMap weakHashMap = a1.f9068a;
                i0.k(this);
            }
        }
        iRound = Math.round(o3.e.s(edgeEffect, ((-i6) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
        if (iRound != i6) {
            edgeEffect.finish();
        }
        i6 -= iRound;
        int i9 = i6;
        this.f1488v = currY;
        iArr = this.f1486t;
        iArr[1] = 0;
        this.f1491y.c(0, i9, iArr, null, 1);
        i3 = i9 - iArr[1];
        scrollRange = getScrollRange();
        if (i3 != 0) {
            int scrollY3 = getScrollY();
            q(i3, getScrollX(), scrollY3, scrollRange);
            int scrollY4 = getScrollY() - scrollY3;
            int i10 = i3 - scrollY4;
            iArr[1] = 0;
            this.f1491y.d(0, scrollY4, 0, i10, this.f1485s, 1, iArr);
            i3 = i10 - iArr[1];
        }
        if (i3 != 0) {
            overScrollMode = getOverScrollMode();
            if (overScrollMode != 0) {
                if (i3 < 0) {
                    if (edgeEffect.isFinished()) {
                        edgeEffect.onAbsorb((int) overScroller.getCurrVelocity());
                    }
                } else if (edgeEffect2.isFinished()) {
                    edgeEffect2.onAbsorb((int) overScroller.getCurrVelocity());
                }
            } else if (i3 < 0) {
                if (edgeEffect.isFinished()) {
                    edgeEffect.onAbsorb((int) overScroller.getCurrVelocity());
                }
            } else if (edgeEffect2.isFinished()) {
                edgeEffect2.onAbsorb((int) overScroller.getCurrVelocity());
            }
            overScroller.abortAnimation();
            w(1);
        }
        if (!overScroller.isFinished()) {
            w(1);
        } else {
            WeakHashMap weakHashMap2 = a1.f9068a;
            i0.k(this);
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? (scrollY - iMax) + bottom : bottom;
    }

    public final boolean d(int i3) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i3);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !n(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i3 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i3 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i3 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            f(maxScrollAmount);
        } else {
            Rect rect = this.f1471c;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            f(e(rect));
            viewFindNextFocus.requestFocus(i3);
        }
        if (viewFindFocus == null || !viewFindFocus.isFocused() || n(viewFindFocus, 0, getHeight())) {
            return true;
        }
        int descendantFocusability = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(descendantFocusability);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || h(keyEvent);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f3, boolean z4) {
        return this.f1491y.a(f, f3, z4);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f3) {
        return this.f1491y.b(f, f3);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i3, int i6, int[] iArr, int[] iArr2) {
        return this.f1491y.c(i3, i6, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i3, int i6, int i7, int i8, int[] iArr) {
        return this.f1491y.d(i3, i6, i7, i8, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f1473e;
        int paddingLeft2 = 0;
        if (!edgeEffect.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (k.a(this)) {
                width -= getPaddingRight() + getPaddingLeft();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (k.a(this)) {
                height -= getPaddingBottom() + getPaddingTop();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                WeakHashMap weakHashMap = a1.f9068a;
                i0.k(this);
            }
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect2 = this.f;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (k.a(this)) {
            width2 -= getPaddingRight() + getPaddingLeft();
            paddingLeft2 = getPaddingLeft();
        }
        if (k.a(this)) {
            height2 -= getPaddingBottom() + getPaddingTop();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            WeakHashMap weakHashMap2 = a1.f9068a;
            i0.k(this);
        }
        canvas.restoreToCount(iSave2);
    }

    public final int e(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i3 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i6 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i3 - verticalFadingEdgeLength : i3;
        int i7 = rect.bottom;
        if (i7 > i6 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i6, (childAt.getBottom() + layoutParams.bottomMargin) - i3);
        }
        if (rect.top >= scrollY || i7 >= i6) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i6 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    public final void f(int i3) {
        if (i3 != 0) {
            if (this.f1480n) {
                t(0, i3, false);
            } else {
                scrollBy(0, i3);
            }
        }
    }

    @Override // n0.x
    public final void g(View view, int i3, int i6, int i7, int i8, int i9, int[] iArr) {
        o(iArr, i8, i9);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        y0 y0Var = this.f1490x;
        return y0Var.f2318b | y0Var.f2317a;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public final boolean h(KeyEvent keyEvent) {
        Rect rect = this.f1471c;
        rect.setEmpty();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                if (keyEvent.getAction() == 0) {
                    int keyCode = keyEvent.getKeyCode();
                    if (keyCode == 19) {
                        return !keyEvent.isAltPressed() ? d(33) : l(33);
                    }
                    if (keyCode == 20) {
                        return !keyEvent.isAltPressed() ? d(130) : l(130);
                    }
                    if (keyCode == 62) {
                        int i3 = keyEvent.isShiftPressed() ? 33 : 130;
                        boolean z4 = i3 == 130;
                        int height = getHeight();
                        if (z4) {
                            rect.top = getScrollY() + height;
                            int childCount = getChildCount();
                            if (childCount > 0) {
                                View childAt2 = getChildAt(childCount - 1);
                                int paddingBottom = getPaddingBottom() + childAt2.getBottom() + ((FrameLayout.LayoutParams) childAt2.getLayoutParams()).bottomMargin;
                                if (rect.top + height > paddingBottom) {
                                    rect.top = paddingBottom - height;
                                }
                            }
                        } else {
                            int scrollY = getScrollY() - height;
                            rect.top = scrollY;
                            if (scrollY < 0) {
                                rect.top = 0;
                            }
                        }
                        int i6 = rect.top;
                        int i7 = height + i6;
                        rect.bottom = i7;
                        r(i3, i6, i7);
                        return false;
                    }
                }
                return false;
            }
        }
        if (isFocused() && keyEvent.getKeyCode() != 4) {
            View viewFindFocus = findFocus();
            if (viewFindFocus == this) {
                viewFindFocus = null;
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
            if (viewFindNextFocus != null && viewFindNextFocus != this && viewFindNextFocus.requestFocus(130)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f1491y.f(0);
    }

    @Override // n0.w
    public final void i(View view, int i3, int i6, int i7, int i8, int i9) {
        o(null, i8, i9);
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f1491y.f9149d;
    }

    @Override // n0.w
    public final boolean j(View view, View view2, int i3, int i6) {
        return (i3 & 2) != 0;
    }

    public final void k(int i3) {
        if (getChildCount() > 0) {
            this.f1472d.fling(getScrollX(), getScrollY(), 0, i3, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            u(2, 1);
            this.f1488v = getScrollY();
            WeakHashMap weakHashMap = a1.f9068a;
            i0.k(this);
        }
    }

    public final boolean l(int i3) {
        int childCount;
        boolean z4 = i3 == 130;
        int height = getHeight();
        Rect rect = this.f1471c;
        rect.top = 0;
        rect.bottom = height;
        if (z4 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return r(i3, rect.top, rect.bottom);
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i3, int i6) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i3, int i6, int i7, int i8) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i6, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public final boolean n(View view, int i3, int i6) {
        Rect rect = this.f1471c;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i3 >= getScrollY() && rect.top - i3 <= getScrollY() + i6;
    }

    public final void o(int[] iArr, int i3, int i6) {
        int scrollY = getScrollY();
        scrollBy(0, i3);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f1491y.d(0, scrollY2, 0, i3 - scrollY2, null, i6, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1476i = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue;
        boolean z4;
        int i3 = 0;
        if (motionEvent.getAction() == 8 && !this.f1478k) {
            if (o3.e.r(motionEvent, 2)) {
                axisValue = motionEvent.getAxisValue(9);
            } else {
                axisValue = o3.e.r(motionEvent, 4194304) ? motionEvent.getAxisValue(26) : 0.0f;
            }
            if (axisValue != 0.0f) {
                int verticalScrollFactorCompat = (int) (axisValue * getVerticalScrollFactorCompat());
                int scrollRange = getScrollRange();
                int scrollY = getScrollY();
                int i6 = scrollY - verticalScrollFactorCompat;
                if (i6 < 0) {
                    int overScrollMode = getOverScrollMode();
                    if ((overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !o3.e.r(motionEvent, 8194)) {
                        float height = (-i6) / getHeight();
                        EdgeEffect edgeEffect = this.f1473e;
                        o3.e.s(edgeEffect, height, 0.5f);
                        edgeEffect.onRelease();
                        invalidate();
                        z4 = 1;
                    } else {
                        z4 = 0;
                    }
                } else if (i6 > scrollRange) {
                    int overScrollMode2 = getOverScrollMode();
                    if ((overScrollMode2 == 0 || (overScrollMode2 == 1 && getScrollRange() > 0)) && !o3.e.r(motionEvent, 8194)) {
                        float height2 = (i6 - scrollRange) / getHeight();
                        EdgeEffect edgeEffect2 = this.f;
                        o3.e.s(edgeEffect2, height2, 0.5f);
                        edgeEffect2.onRelease();
                        invalidate();
                        i3 = 1;
                    }
                    z4 = i3;
                    i3 = scrollRange;
                } else {
                    z4 = 0;
                    i3 = i6;
                }
                if (i3 == scrollY) {
                    return z4;
                }
                super.scrollTo(getScrollX(), i3);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0083  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x0117  */
    /* JADX WARN: Code duplicated, block: B:70:0x012b  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int action = motionEvent.getAction();
        boolean z4 = true;
        if (action == 2 && this.f1478k) {
            return true;
        }
        int i3 = action & 255;
        if (i3 == 0) {
            int y6 = (int) motionEvent.getY();
            int x6 = (int) motionEvent.getX();
            int childCount = getChildCount();
            OverScroller overScroller = this.f1472d;
            if (childCount > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y6 < childAt.getTop() - scrollY || y6 >= childAt.getBottom() - scrollY || x6 < childAt.getLeft() || x6 >= childAt.getRight()) {
                    if (!v(motionEvent) && overScroller.isFinished()) {
                        z4 = false;
                    }
                    this.f1478k = z4;
                    velocityTracker = this.f1479l;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.f1479l = null;
                    }
                } else {
                    this.f1474g = y6;
                    this.f1484r = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker3 = this.f1479l;
                    if (velocityTracker3 == null) {
                        this.f1479l = VelocityTracker.obtain();
                    } else {
                        velocityTracker3.clear();
                    }
                    this.f1479l.addMovement(motionEvent);
                    overScroller.computeScrollOffset();
                    if (!v(motionEvent) && overScroller.isFinished()) {
                        z4 = false;
                    }
                    this.f1478k = z4;
                    u(2, 0);
                }
            } else {
                if (!v(motionEvent)) {
                    z4 = false;
                }
                this.f1478k = z4;
                velocityTracker = this.f1479l;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f1479l = null;
                }
            }
        } else if (i3 == 1) {
            this.f1478k = false;
            this.f1484r = -1;
            velocityTracker2 = this.f1479l;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f1479l = null;
            }
            if (this.f1472d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                WeakHashMap weakHashMap = a1.f9068a;
                i0.k(this);
            }
            w(0);
        } else if (i3 == 2) {
            int i6 = this.f1484r;
            if (i6 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i6);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + i6 + " in onInterceptTouchEvent");
                } else {
                    int y7 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y7 - this.f1474g) > this.f1481o && (2 & getNestedScrollAxes()) == 0) {
                        this.f1478k = true;
                        this.f1474g = y7;
                        if (this.f1479l == null) {
                            this.f1479l = VelocityTracker.obtain();
                        }
                        this.f1479l.addMovement(motionEvent);
                        this.f1487u = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i3 == 3) {
            this.f1478k = false;
            this.f1484r = -1;
            velocityTracker2 = this.f1479l;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f1479l = null;
            }
            if (this.f1472d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                WeakHashMap weakHashMap2 = a1.f9068a;
                i0.k(this);
            }
            w(0);
        } else if (i3 == 6) {
            p(motionEvent);
        }
        return this.f1478k;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        int measuredHeight;
        super.onLayout(z4, i3, i6, i7, i8);
        int i9 = 0;
        this.f1475h = false;
        View view = this.f1477j;
        if (view != null && m(view, this)) {
            View view2 = this.f1477j;
            Rect rect = this.f1471c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iE = e(rect);
            if (iE != 0) {
                scrollBy(0, iE);
            }
        }
        this.f1477j = null;
        if (!this.f1476i) {
            if (this.f1489w != null) {
                scrollTo(getScrollX(), this.f1489w.f1493a);
                this.f1489w = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                measuredHeight = 0;
            }
            int paddingTop = ((i8 - i6) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < measuredHeight && scrollY >= 0) {
                i9 = paddingTop + scrollY > measuredHeight ? measuredHeight - paddingTop : scrollY;
            }
            if (i9 != scrollY) {
                scrollTo(getScrollX(), i9);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f1476i = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i3, int i6) {
        super.onMeasure(i3, i6);
        if (this.m && View.MeasureSpec.getMode(i6) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f3, boolean z4) {
        if (z4) {
            return false;
        }
        dispatchNestedFling(0.0f, f3, true);
        k((int) f3);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f3) {
        return this.f1491y.b(f, f3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i3, int i6, int[] iArr) {
        this.f1491y.c(i3, i6, iArr, null, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i3, int i6, int i7, int i8) {
        o(null, i8, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i3) {
        a(view, view2, i3, 0);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i3, int i6, boolean z4, boolean z6) {
        super.scrollTo(i3, i6);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i3, Rect rect) {
        if (i3 == 2) {
            i3 = 130;
        } else if (i3 == 1) {
            i3 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i3) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i3);
        if (viewFindNextFocus != null && n(viewFindNextFocus, 0, getHeight())) {
            return viewFindNextFocus.requestFocus(i3, rect);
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
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f1489w = savedState;
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f1493a = getScrollY();
        return savedState;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i3, int i6, int i7, int i8) {
        super.onScrollChanged(i3, i6, i7, i8);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i6, int i7, int i8) {
        super.onSizeChanged(i3, i6, i7, i8);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !n(viewFindFocus, 0, i8)) {
            return;
        }
        Rect rect = this.f1471c;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        f(e(rect));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i3) {
        return j(view, view2, i3, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        b(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:117:0x027b  */
    /* JADX WARN: Code duplicated, block: B:119:0x0283  */
    /* JADX WARN: Code duplicated, block: B:49:0x0123  */
    /* JADX WARN: Code duplicated, block: B:52:0x012b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0133  */
    /* JADX WARN: Code duplicated, block: B:56:0x0139  */
    /* JADX WARN: Code duplicated, block: B:59:0x0140  */
    /* JADX WARN: Code duplicated, block: B:61:0x0144  */
    /* JADX WARN: Code duplicated, block: B:64:0x014a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0164  */
    /* JADX WARN: Code duplicated, block: B:74:0x018d  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:83:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:91:0x0210  */
    /* JADX WARN: Code duplicated, block: B:97:0x0226  */
    /* JADX WARN: Code duplicated, block: B:99:0x0229  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        boolean z4;
        int i3;
        float f;
        float fS;
        int iRound;
        int i6;
        int i7;
        boolean zC;
        int[] iArr;
        int[] iArr2;
        int i8;
        int scrollY;
        int scrollRange;
        int overScrollMode;
        boolean z6;
        boolean z7;
        boolean z8;
        int i9;
        int i10;
        int iAbs;
        int i11;
        ViewParent parent2;
        if (this.f1479l == null) {
            this.f1479l = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1487u = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        float f3 = 0.0f;
        motionEventObtain.offsetLocation(0.0f, this.f1487u);
        if (actionMasked != 0) {
            n0.v vVar = this.f1491y;
            EdgeEffect edgeEffect = this.f1473e;
            EdgeEffect edgeEffect2 = this.f;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f1479l;
                velocityTracker.computeCurrentVelocity(LicenseUtil.VALIDATE_LINE, this.f1483q);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f1484r);
                if (Math.abs(yVelocity) >= this.f1482p) {
                    if (o3.e.l(edgeEffect) == 0.0f) {
                        if (o3.e.l(edgeEffect2) != 0.0f) {
                            int i12 = -yVelocity;
                            if (s(edgeEffect2, i12)) {
                                edgeEffect2.onAbsorb(i12);
                            } else {
                                k(i12);
                            }
                        } else {
                            z4 = false;
                        }
                        if (!z4) {
                            i3 = -yVelocity;
                            f = i3;
                            if (!vVar.b(0.0f, f)) {
                                dispatchNestedFling(0.0f, f, true);
                                k(i3);
                            }
                        }
                    } else if (s(edgeEffect, yVelocity)) {
                        edgeEffect.onAbsorb(yVelocity);
                    } else {
                        k(-yVelocity);
                    }
                    z4 = true;
                    if (!z4) {
                        i3 = -yVelocity;
                        f = i3;
                        if (!vVar.b(0.0f, f)) {
                            dispatchNestedFling(0.0f, f, true);
                            k(i3);
                        }
                    }
                } else if (this.f1472d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    WeakHashMap weakHashMap = a1.f9068a;
                    i0.k(this);
                }
                this.f1484r = -1;
                this.f1478k = false;
                VelocityTracker velocityTracker2 = this.f1479l;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f1479l = null;
                }
                w(0);
                edgeEffect.onRelease();
                edgeEffect2.onRelease();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f1484r);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f1484r + " in onTouchEvent");
                } else {
                    int y6 = (int) motionEvent.getY(iFindPointerIndex);
                    int i13 = this.f1474g - y6;
                    float x6 = motionEvent.getX(iFindPointerIndex) / getWidth();
                    float height = i13 / getHeight();
                    if (o3.e.l(edgeEffect) != 0.0f) {
                        fS = -o3.e.s(edgeEffect, -height, x6);
                        if (o3.e.l(edgeEffect) == 0.0f) {
                            edgeEffect.onRelease();
                        }
                    } else if (o3.e.l(edgeEffect2) != 0.0f) {
                        fS = o3.e.s(edgeEffect2, height, 1.0f - x6);
                        if (o3.e.l(edgeEffect2) == 0.0f) {
                            edgeEffect2.onRelease();
                        }
                    } else {
                        iRound = Math.round(f3 * getHeight());
                        if (iRound != 0) {
                            invalidate();
                        }
                        i6 = i13 - iRound;
                        if (!this.f1478k) {
                            iAbs = Math.abs(i6);
                            i11 = this.f1481o;
                            if (iAbs > i11) {
                                parent2 = getParent();
                                if (parent2 != null) {
                                    parent2.requestDisallowInterceptTouchEvent(true);
                                }
                                this.f1478k = true;
                                if (i6 > 0) {
                                    i6 -= i11;
                                } else {
                                    i6 += i11;
                                }
                            }
                        }
                        i7 = i6;
                        if (this.f1478k) {
                            zC = this.f1491y.c(0, i7, this.f1486t, this.f1485s, 0);
                            iArr = this.f1486t;
                            iArr2 = this.f1485s;
                            if (zC) {
                                i7 -= iArr[1];
                                this.f1487u += iArr2[1];
                            }
                            i8 = i7;
                            this.f1474g = y6 - iArr2[1];
                            scrollY = getScrollY();
                            scrollRange = getScrollRange();
                            overScrollMode = getOverScrollMode();
                            if (overScrollMode != 0 || (overScrollMode == 1 && scrollRange > 0)) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (q(i8, 0, getScrollY(), scrollRange) || vVar.f(0)) {
                                z7 = false;
                            } else {
                                z7 = true;
                            }
                            int scrollY2 = getScrollY() - scrollY;
                            iArr[1] = 0;
                            this.f1491y.d(0, scrollY2, 0, i8 - scrollY2, this.f1485s, 0, iArr);
                            int i14 = this.f1474g;
                            int i15 = iArr2[1];
                            this.f1474g = i14 - i15;
                            this.f1487u += i15;
                            if (z6) {
                                i9 = i8 - iArr[1];
                                i10 = scrollY + i9;
                                if (i10 < 0) {
                                    o3.e.s(edgeEffect, (-i9) / getHeight(), motionEvent.getX(iFindPointerIndex) / getWidth());
                                    if (!edgeEffect2.isFinished()) {
                                        edgeEffect2.onRelease();
                                    }
                                } else if (i10 > scrollRange) {
                                    o3.e.s(edgeEffect2, i9 / getHeight(), 1.0f - (motionEvent.getX(iFindPointerIndex) / getWidth()));
                                    if (!edgeEffect.isFinished()) {
                                        edgeEffect.onRelease();
                                    }
                                }
                                if (edgeEffect.isFinished() || !edgeEffect2.isFinished()) {
                                    WeakHashMap weakHashMap2 = a1.f9068a;
                                    i0.k(this);
                                    z8 = false;
                                } else {
                                    z8 = z7;
                                }
                            } else {
                                z8 = z7;
                            }
                            if (z8) {
                                this.f1479l.clear();
                            }
                        }
                    }
                    f3 = fS;
                    iRound = Math.round(f3 * getHeight());
                    if (iRound != 0) {
                        invalidate();
                    }
                    i6 = i13 - iRound;
                    if (!this.f1478k) {
                        iAbs = Math.abs(i6);
                        i11 = this.f1481o;
                        if (iAbs > i11) {
                            parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            this.f1478k = true;
                            if (i6 > 0) {
                                i6 -= i11;
                            } else {
                                i6 += i11;
                            }
                        }
                    }
                    i7 = i6;
                    if (this.f1478k) {
                        zC = this.f1491y.c(0, i7, this.f1486t, this.f1485s, 0);
                        iArr = this.f1486t;
                        iArr2 = this.f1485s;
                        if (zC) {
                            i7 -= iArr[1];
                            this.f1487u += iArr2[1];
                        }
                        i8 = i7;
                        this.f1474g = y6 - iArr2[1];
                        scrollY = getScrollY();
                        scrollRange = getScrollRange();
                        overScrollMode = getOverScrollMode();
                        if (overScrollMode != 0) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (q(i8, 0, getScrollY(), scrollRange)) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        int scrollY3 = getScrollY() - scrollY;
                        iArr[1] = 0;
                        this.f1491y.d(0, scrollY3, 0, i8 - scrollY3, this.f1485s, 0, iArr);
                        int i16 = this.f1474g;
                        int i17 = iArr2[1];
                        this.f1474g = i16 - i17;
                        this.f1487u += i17;
                        if (z6) {
                            z8 = z7;
                        } else {
                            i9 = i8 - iArr[1];
                            i10 = scrollY + i9;
                            if (i10 < 0) {
                                o3.e.s(edgeEffect, (-i9) / getHeight(), motionEvent.getX(iFindPointerIndex) / getWidth());
                                if (!edgeEffect2.isFinished()) {
                                    edgeEffect2.onRelease();
                                }
                            } else if (i10 > scrollRange) {
                                o3.e.s(edgeEffect2, i9 / getHeight(), 1.0f - (motionEvent.getX(iFindPointerIndex) / getWidth()));
                                if (!edgeEffect.isFinished()) {
                                    edgeEffect.onRelease();
                                }
                            }
                            if (edgeEffect.isFinished()) {
                            }
                            WeakHashMap weakHashMap3 = a1.f9068a;
                            i0.k(this);
                            z8 = false;
                        }
                        if (z8) {
                            this.f1479l.clear();
                        }
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f1478k && getChildCount() > 0) {
                    if (this.f1472d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                        WeakHashMap weakHashMap4 = a1.f9068a;
                        i0.k(this);
                    }
                }
                this.f1484r = -1;
                this.f1478k = false;
                VelocityTracker velocityTracker3 = this.f1479l;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f1479l = null;
                }
                w(0);
                edgeEffect.onRelease();
                edgeEffect2.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f1474g = (int) motionEvent.getY(actionIndex);
                this.f1484r = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                p(motionEvent);
                this.f1474g = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f1484r));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f1478k && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            OverScroller overScroller = this.f1472d;
            if (!overScroller.isFinished()) {
                overScroller.abortAnimation();
                w(1);
            }
            this.f1474g = (int) motionEvent.getY();
            this.f1484r = motionEvent.getPointerId(0);
            u(2, 0);
        }
        VelocityTracker velocityTracker4 = this.f1479l;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    public final void p(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f1484r) {
            int i3 = actionIndex == 0 ? 1 : 0;
            this.f1474g = (int) motionEvent.getY(i3);
            this.f1484r = motionEvent.getPointerId(i3);
            VelocityTracker velocityTracker = this.f1479l;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean q(int i3, int i6, int i7, int i8) {
        int i9;
        boolean z4;
        int i10;
        boolean z6;
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i11 = i7 + i3;
        if (i6 <= 0 && i6 >= 0) {
            i9 = i6;
            z4 = false;
        } else {
            i9 = 0;
            z4 = true;
        }
        if (i11 <= i8) {
            if (i11 < 0) {
                i10 = 0;
            } else {
                i10 = i11;
                z6 = false;
            }
            if (z6 && !this.f1491y.f(1)) {
                this.f1472d.springBack(i9, i10, 0, 0, 0, getScrollRange());
            }
            super.scrollTo(i9, i10);
            return !z4 || z6;
        }
        i10 = i8;
        z6 = true;
        if (z6) {
            this.f1472d.springBack(i9, i10, 0, 0, 0, getScrollRange());
        }
        super.scrollTo(i9, i10);
        if (z4) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    public final boolean r(int i3, int i6, int i7) {
        boolean z4;
        int height = getHeight();
        int scrollY = getScrollY();
        int i8 = height + scrollY;
        boolean z6 = i3 == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z7 = false;
        for (int i9 = 0; i9 < size; i9++) {
            View view2 = focusables.get(i9);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i6 < bottom && top < i7) {
                boolean z8 = i6 < top && bottom < i7;
                if (view == null) {
                    view = view2;
                    z7 = z8;
                } else {
                    boolean z9 = (z6 && top < view.getTop()) || (!z6 && bottom > view.getBottom());
                    if (z7) {
                        if (z8 && z9) {
                            view = view2;
                        }
                    } else if (z8) {
                        view = view2;
                        z7 = true;
                    } else if (z9) {
                        view = view2;
                    }
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i6 < scrollY || i7 > i8) {
            f(z6 ? i6 - scrollY : i7 - i8);
            z4 = true;
        } else {
            z4 = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i3);
        }
        return z4;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.f1475h) {
            this.f1477j = view2;
        } else {
            Rect rect = this.f1471c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iE = e(rect);
            if (iE != 0) {
                scrollBy(0, iE);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z4) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iE = e(rect);
        boolean z6 = iE != 0;
        if (z6) {
            if (z4) {
                scrollBy(0, iE);
                return z6;
            }
            t(0, iE, false);
        }
        return z6;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z4) {
        VelocityTracker velocityTracker;
        if (z4 && (velocityTracker = this.f1479l) != null) {
            velocityTracker.recycle();
            this.f1479l = null;
        }
        super.requestDisallowInterceptTouchEvent(z4);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f1475h = true;
        super.requestLayout();
    }

    public final boolean s(EdgeEffect edgeEffect, int i3) {
        if (i3 > 0) {
            return true;
        }
        float fL = o3.e.l(edgeEffect) * getHeight();
        float fAbs = Math.abs(-i3) * 0.35f;
        float f = this.f1469a * 0.015f;
        double dLog = Math.log(fAbs / f);
        double d3 = A;
        return ((float) (Math.exp((d3 / (d3 - 1.0d)) * dLog) * ((double) f))) < fL;
    }

    @Override // android.view.View
    public final void scrollTo(int i3, int i6) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i3 < 0) {
                i3 = 0;
            } else if (width + i3 > width2) {
                i3 = width2 - width;
            }
            if (height >= height2 || i6 < 0) {
                i6 = 0;
            } else if (height + i6 > height2) {
                i6 = height2 - height;
            }
            if (i3 == getScrollX() && i6 == getScrollY()) {
                return;
            }
            super.scrollTo(i3, i6);
        }
    }

    public void setFillViewport(boolean z4) {
        if (z4 != this.m) {
            this.m = z4;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z4) {
        n0.v vVar = this.f1491y;
        if (vVar.f9149d) {
            ViewGroup viewGroup = vVar.f9148c;
            WeakHashMap weakHashMap = a1.f9068a;
            o0.z(viewGroup);
        }
        vVar.f9149d = z4;
    }

    public void setOnScrollChangeListener(l lVar) {
    }

    public void setSmoothScrollingEnabled(boolean z4) {
        this.f1480n = z4;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i3) {
        return this.f1491y.g(i3, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        w(0);
    }

    public final void t(int i3, int i6, boolean z4) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f1470b > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iMax = Math.max(0, Math.min(i6 + scrollY, Math.max(0, height - height2))) - scrollY;
            this.f1472d.startScroll(getScrollX(), scrollY, 0, iMax, 250);
            if (z4) {
                u(2, 1);
            } else {
                w(1);
            }
            this.f1488v = getScrollY();
            WeakHashMap weakHashMap = a1.f9068a;
            i0.k(this);
        } else {
            OverScroller overScroller = this.f1472d;
            if (!overScroller.isFinished()) {
                overScroller.abortAnimation();
                w(1);
            }
            scrollBy(i3, i6);
        }
        this.f1470b = AnimationUtils.currentAnimationTimeMillis();
    }

    public final void u(int i3, int i6) {
        this.f1491y.g(2, i6);
    }

    public final boolean v(MotionEvent motionEvent) {
        boolean z4;
        EdgeEffect edgeEffect = this.f1473e;
        if (o3.e.l(edgeEffect) != 0.0f) {
            o3.e.s(edgeEffect, 0.0f, motionEvent.getX() / getWidth());
            z4 = true;
        } else {
            z4 = false;
        }
        EdgeEffect edgeEffect2 = this.f;
        if (o3.e.l(edgeEffect2) == 0.0f) {
            return z4;
        }
        o3.e.s(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    public final void w(int i3) {
        this.f1491y.h(i3);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.yscoco.kanha.R.attr.nestedScrollViewStyle);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i3) {
        EdgeEffect edgeEffect;
        EdgeEffect edgeEffect2;
        super(context, attributeSet, i3);
        this.f1471c = new Rect();
        this.f1475h = true;
        this.f1476i = false;
        this.f1477j = null;
        this.f1478k = false;
        this.f1480n = true;
        this.f1484r = -1;
        this.f1485s = new int[2];
        this.f1486t = new int[2];
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 31) {
            edgeEffect = f.a(context, attributeSet);
        } else {
            edgeEffect = new EdgeEffect(context);
        }
        this.f1473e = edgeEffect;
        if (i6 >= 31) {
            edgeEffect2 = f.a(context, attributeSet);
        } else {
            edgeEffect2 = new EdgeEffect(context);
        }
        this.f = edgeEffect2;
        this.f1469a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.f1472d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f1481o = viewConfiguration.getScaledTouchSlop();
        this.f1482p = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f1483q = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C, i3, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f1490x = new y0();
        this.f1491y = new n0.v(this);
        setNestedScrollingEnabled(true);
        a1.p(this, B);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i3) {
        if (getChildCount() <= 0) {
            super.addView(view, i3);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i3, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
