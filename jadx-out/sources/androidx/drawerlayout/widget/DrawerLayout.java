package androidx.drawerlayout.widget;

import a2.c;
import a3.n;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import androidx.core.widget.j;
import androidx.customview.view.AbsSavedState;
import androidx.recyclerview.widget.t1;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n0.a1;
import n0.g2;
import n0.i0;
import n0.j0;
import n0.o0;
import o0.g;
import s0.d;
import v0.b;

/* JADX INFO: loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {
    public static final int[] C = {R.attr.colorPrimaryDark};
    public static final int[] D = {R.attr.layout_gravity};
    public static final boolean E;
    public static final boolean F;
    public static final boolean G;
    public Matrix A;
    public final c B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f1549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f1550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1553e;
    public final Paint f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f1554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f1555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v0.d f1556i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final v0.d f1557j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1558k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1559l;
    public boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1560n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1561o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1562p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1563q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1564r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ArrayList f1565s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f1566t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f1567u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Drawable f1568v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public WindowInsets f1569w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f1570x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ArrayList f1571y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Rect f1572z;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1573c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1574d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1575e;
        public int f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f1576g;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1573c = 0;
            this.f1573c = parcel.readInt();
            this.f1574d = parcel.readInt();
            this.f1575e = parcel.readInt();
            this.f = parcel.readInt();
            this.f1576g = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f1573c);
            parcel.writeInt(this.f1574d);
            parcel.writeInt(this.f1575e);
            parcel.writeInt(this.f);
            parcel.writeInt(this.f1576g);
        }
    }

    static {
        int i3 = Build.VERSION.SDK_INT;
        E = true;
        F = true;
        G = i3 >= 29;
    }

    public DrawerLayout(Context context) {
        this(context, null);
    }

    public static boolean h(View view) {
        WeakHashMap weakHashMap = a1.f9068a;
        return (i0.c(view) == 4 || i0.c(view) == 2) ? false : true;
    }

    public static boolean i(View view) {
        return ((v0.c) view.getLayoutParams()).f10625a == 0;
    }

    public static boolean j(View view) {
        if (k(view)) {
            return (((v0.c) view.getLayoutParams()).f10628d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public static boolean k(View view) {
        int i3 = ((v0.c) view.getLayoutParams()).f10625a;
        WeakHashMap weakHashMap = a1.f9068a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i3, j0.d(view));
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    public final boolean a(View view, int i3) {
        return (g(view) & i3) == i3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i3, int i6) {
        ArrayList arrayList2;
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        int i7 = 0;
        boolean z4 = false;
        while (true) {
            arrayList2 = this.f1571y;
            if (i7 >= childCount) {
                break;
            }
            View childAt = getChildAt(i7);
            if (!k(childAt)) {
                arrayList2.add(childAt);
            } else if (j(childAt)) {
                childAt.addFocusables(arrayList, i3, i6);
                z4 = true;
            }
            i7++;
        }
        if (!z4) {
            int size = arrayList2.size();
            for (int i8 = 0; i8 < size; i8++) {
                View view = (View) arrayList2.get(i8);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i3, i6);
                }
            }
        }
        arrayList2.clear();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        View childAt;
        super.addView(view, i3, layoutParams);
        int childCount = getChildCount();
        int i6 = 0;
        while (true) {
            if (i6 >= childCount) {
                childAt = null;
                break;
            }
            childAt = getChildAt(i6);
            if ((((v0.c) childAt.getLayoutParams()).f10628d & 1) == 1) {
                break;
            } else {
                i6++;
            }
        }
        if (childAt != null || k(view)) {
            WeakHashMap weakHashMap = a1.f9068a;
            i0.s(view, 4);
        } else {
            WeakHashMap weakHashMap2 = a1.f9068a;
            i0.s(view, 1);
        }
        if (E) {
            return;
        }
        a1.p(view, this.f1549a);
    }

    public final void b(View view) {
        if (!k(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        v0.c cVar = (v0.c) view.getLayoutParams();
        if (this.m) {
            cVar.f10626b = 0.0f;
            cVar.f10628d = 0;
        } else {
            cVar.f10628d |= 4;
            if (a(view, 3)) {
                this.f1554g.s(view, -view.getWidth(), view.getTop());
            } else {
                this.f1555h.s(view, getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    public final void c(boolean z4) {
        int childCount = getChildCount();
        boolean zS = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            v0.c cVar = (v0.c) childAt.getLayoutParams();
            if (k(childAt) && (!z4 || cVar.f10627c)) {
                zS |= a(childAt, 3) ? this.f1554g.s(childAt, -childAt.getWidth(), childAt.getTop()) : this.f1555h.s(childAt, getWidth(), childAt.getTop());
                cVar.f10627c = false;
            }
        }
        v0.d dVar = this.f1556i;
        dVar.f10632k.removeCallbacks(dVar.f10631j);
        v0.d dVar2 = this.f1557j;
        dVar2.f10632k.removeCallbacks(dVar2.f10631j);
        if (zS) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof v0.c) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i3 = 0; i3 < childCount; i3++) {
            fMax = Math.max(fMax, ((v0.c) getChildAt(i3).getLayoutParams()).f10626b);
        }
        this.f1553e = fMax;
        boolean zG = this.f1554g.g();
        boolean zG2 = this.f1555h.g();
        if (zG || zG2) {
            WeakHashMap weakHashMap = a1.f9068a;
            i0.k(this);
        }
    }

    public final View d(int i3) {
        WeakHashMap weakHashMap = a1.f9068a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i3, j0.d(this)) & 7;
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if ((g(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean zDispatchGenericMotionEvent;
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f1553e <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x6 = motionEvent.getX();
        float y6 = motionEvent.getY();
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            View childAt = getChildAt(i3);
            if (this.f1572z == null) {
                this.f1572z = new Rect();
            }
            childAt.getHitRect(this.f1572z);
            if (this.f1572z.contains((int) x6, (int) y6) && !i(childAt)) {
                if (childAt.getMatrix().isIdentity()) {
                    float scrollX = getScrollX() - childAt.getLeft();
                    float scrollY = getScrollY() - childAt.getTop();
                    motionEvent.offsetLocation(scrollX, scrollY);
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEvent);
                    motionEvent.offsetLocation(-scrollX, -scrollY);
                } else {
                    float scrollX2 = getScrollX() - childAt.getLeft();
                    float scrollY2 = getScrollY() - childAt.getTop();
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(scrollX2, scrollY2);
                    Matrix matrix = childAt.getMatrix();
                    if (!matrix.isIdentity()) {
                        if (this.A == null) {
                            this.A = new Matrix();
                        }
                        matrix.invert(this.A);
                        motionEventObtain.transform(this.A);
                    }
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (zDispatchGenericMotionEvent) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j2) {
        Drawable background;
        int height = getHeight();
        boolean zI = i(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i3 = 0;
        if (zI) {
            int childCount = getChildCount();
            int i6 = 0;
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                if (childAt != view && childAt.getVisibility() == 0 && (background = childAt.getBackground()) != null && background.getOpacity() == -1 && k(childAt) && childAt.getHeight() >= height) {
                    if (a(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i6) {
                            i6 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i6, 0, width, getHeight());
            i3 = i6;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j2);
        canvas.restoreToCount(iSave);
        float f = this.f1553e;
        if (f > 0.0f && zI) {
            int i8 = this.f1552d;
            Paint paint = this.f;
            paint.setColor((((int) ((((-16777216) & i8) >>> 24) * f)) << 24) | (i8 & 16777215));
            canvas.drawRect(i3, 0.0f, width, getHeight(), paint);
        }
        return zDrawChild;
    }

    public final View e() {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (k(childAt)) {
                if (!k(childAt)) {
                    throw new IllegalArgumentException("View " + childAt + " is not a drawer");
                }
                if (((v0.c) childAt.getLayoutParams()).f10626b > 0.0f) {
                    return childAt;
                }
            }
        }
        return null;
    }

    public final int f(View view) {
        if (!k(view)) {
            throw new IllegalArgumentException("View " + view + " is not a drawer");
        }
        int i3 = ((v0.c) view.getLayoutParams()).f10625a;
        WeakHashMap weakHashMap = a1.f9068a;
        int iD = j0.d(this);
        if (i3 == 3) {
            int i6 = this.f1560n;
            if (i6 != 3) {
                return i6;
            }
            int i7 = iD == 0 ? this.f1562p : this.f1563q;
            if (i7 != 3) {
                return i7;
            }
            return 0;
        }
        if (i3 == 5) {
            int i8 = this.f1561o;
            if (i8 != 3) {
                return i8;
            }
            int i9 = iD == 0 ? this.f1563q : this.f1562p;
            if (i9 != 3) {
                return i9;
            }
            return 0;
        }
        if (i3 == 8388611) {
            int i10 = this.f1562p;
            if (i10 != 3) {
                return i10;
            }
            int i11 = iD == 0 ? this.f1560n : this.f1561o;
            if (i11 != 3) {
                return i11;
            }
            return 0;
        }
        if (i3 != 8388613) {
            return 0;
        }
        int i12 = this.f1563q;
        if (i12 != 3) {
            return i12;
        }
        int i13 = iD == 0 ? this.f1561o : this.f1560n;
        if (i13 != 3) {
            return i13;
        }
        return 0;
    }

    public final int g(View view) {
        int i3 = ((v0.c) view.getLayoutParams()).f10625a;
        WeakHashMap weakHashMap = a1.f9068a;
        return Gravity.getAbsoluteGravity(i3, j0.d(this));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        v0.c cVar = new v0.c(-1, -1);
        cVar.f10625a = 0;
        return cVar;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof v0.c) {
            v0.c cVar = (v0.c) layoutParams;
            v0.c cVar2 = new v0.c(cVar);
            cVar2.f10625a = 0;
            cVar2.f10625a = cVar.f10625a;
            return cVar2;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            v0.c cVar3 = new v0.c((ViewGroup.MarginLayoutParams) layoutParams);
            cVar3.f10625a = 0;
            return cVar3;
        }
        v0.c cVar4 = new v0.c(layoutParams);
        cVar4.f10625a = 0;
        return cVar4;
    }

    public float getDrawerElevation() {
        if (F) {
            return this.f1550b;
        }
        return 0.0f;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f1568v;
    }

    public final void l(View view) {
        if (!k(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        v0.c cVar = (v0.c) view.getLayoutParams();
        if (this.m) {
            cVar.f10626b = 1.0f;
            cVar.f10628d = 1;
            p(view, true);
            o(view);
        } else {
            cVar.f10628d |= 2;
            if (a(view, 3)) {
                this.f1554g.s(view, 0, view.getTop());
            } else {
                this.f1555h.s(view, getWidth() - view.getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    public final void m(int i3, int i6) {
        View viewD;
        WeakHashMap weakHashMap = a1.f9068a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i6, j0.d(this));
        if (i6 == 3) {
            this.f1560n = i3;
        } else if (i6 == 5) {
            this.f1561o = i3;
        } else if (i6 == 8388611) {
            this.f1562p = i3;
        } else if (i6 == 8388613) {
            this.f1563q = i3;
        }
        if (i3 != 0) {
            (absoluteGravity == 3 ? this.f1554g : this.f1555h).a();
        }
        if (i3 != 1) {
            if (i3 == 2 && (viewD = d(absoluteGravity)) != null) {
                l(viewD);
                return;
            }
            return;
        }
        View viewD2 = d(absoluteGravity);
        if (viewD2 != null) {
            b(viewD2);
        }
    }

    public final void n(View view, float f) {
        int size;
        v0.c cVar = (v0.c) view.getLayoutParams();
        if (f == cVar.f10626b) {
            return;
        }
        cVar.f10626b = f;
        ArrayList arrayList = this.f1565s;
        if (arrayList == null || (size = arrayList.size() - 1) < 0) {
            return;
        }
        this.f1565s.get(size).getClass();
        throw new ClassCastException();
    }

    public final void o(View view) {
        g gVar = g.f9370l;
        a1.l(view, gVar.a());
        if (!j(view) || f(view) == 2) {
            return;
        }
        a1.n(view, gVar, null, this.B);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.m = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.m = true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f1570x || this.f1568v == null) {
            return;
        }
        WindowInsets windowInsets = this.f1569w;
        int systemWindowInsetTop = windowInsets != null ? windowInsets.getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f1568v.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f1568v.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005e  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z4;
        View viewH;
        int actionMasked = motionEvent.getActionMasked();
        d dVar = this.f1554g;
        boolean zR = dVar.r(motionEvent) | this.f1555h.r(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                c(true);
                this.f1564r = false;
            } else if (actionMasked == 2) {
                int length = dVar.f10109d.length;
                for (int i3 = 0; i3 < length; i3++) {
                    if ((dVar.f10115k & (1 << i3)) != 0) {
                        float f = dVar.f[i3] - dVar.f10109d[i3];
                        float f3 = dVar.f10111g[i3] - dVar.f10110e[i3];
                        float f7 = (f3 * f3) + (f * f);
                        int i6 = dVar.f10107b;
                        if (f7 > i6 * i6) {
                            v0.d dVar2 = this.f1556i;
                            dVar2.f10632k.removeCallbacks(dVar2.f10631j);
                            v0.d dVar3 = this.f1557j;
                            dVar3.f10632k.removeCallbacks(dVar3.f10631j);
                            break;
                        }
                    }
                }
            } else if (actionMasked == 3) {
                c(true);
                this.f1564r = false;
            }
            z4 = false;
        } else {
            float x6 = motionEvent.getX();
            float y6 = motionEvent.getY();
            this.f1566t = x6;
            this.f1567u = y6;
            z4 = this.f1553e > 0.0f && (viewH = dVar.h((int) x6, (int) y6)) != null && i(viewH);
            this.f1564r = false;
        }
        if (!zR && !z4) {
            int childCount = getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                if (!((v0.c) getChildAt(i7).getLayoutParams()).f10627c) {
                }
            }
            if (!this.f1564r) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i3, KeyEvent keyEvent) {
        if (i3 != 4 || e() == null) {
            return super.onKeyDown(i3, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i3, KeyEvent keyEvent) {
        if (i3 != 4) {
            return super.onKeyUp(i3, keyEvent);
        }
        View viewE = e();
        if (viewE != null && f(viewE) == 0) {
            c(false);
        }
        return viewE != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        WindowInsets rootWindowInsets;
        float f;
        int i9;
        boolean z6 = true;
        this.f1559l = true;
        int i10 = i7 - i3;
        int childCount = getChildCount();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                v0.c cVar = (v0.c) childAt.getLayoutParams();
                if (i(childAt)) {
                    int i12 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
                    childAt.layout(i12, ((ViewGroup.MarginLayoutParams) cVar).topMargin, childAt.getMeasuredWidth() + i12, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) cVar).topMargin);
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (a(childAt, 3)) {
                        float f3 = measuredWidth;
                        i9 = (-measuredWidth) + ((int) (cVar.f10626b * f3));
                        f = (measuredWidth + i9) / f3;
                    } else {
                        float f7 = measuredWidth;
                        int i13 = i10 - ((int) (cVar.f10626b * f7));
                        f = (i10 - i13) / f7;
                        i9 = i13;
                    }
                    boolean z7 = f != cVar.f10626b ? z6 : false;
                    int i14 = cVar.f10625a & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
                    if (i14 == 16) {
                        int i15 = i8 - i6;
                        int i16 = (i15 - measuredHeight) / 2;
                        int i17 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
                        if (i16 < i17) {
                            i16 = i17;
                        } else {
                            int i18 = i16 + measuredHeight;
                            int i19 = i15 - ((ViewGroup.MarginLayoutParams) cVar).bottomMargin;
                            if (i18 > i19) {
                                i16 = i19 - measuredHeight;
                            }
                        }
                        childAt.layout(i9, i16, measuredWidth + i9, measuredHeight + i16);
                    } else if (i14 != 80) {
                        int i20 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
                        childAt.layout(i9, i20, measuredWidth + i9, measuredHeight + i20);
                    } else {
                        int i21 = i8 - i6;
                        childAt.layout(i9, (i21 - ((ViewGroup.MarginLayoutParams) cVar).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i9, i21 - ((ViewGroup.MarginLayoutParams) cVar).bottomMargin);
                    }
                    if (z7) {
                        n(childAt, f);
                    }
                    int i22 = cVar.f10626b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i22) {
                        childAt.setVisibility(i22);
                    }
                }
            }
            i11++;
            z6 = true;
        }
        if (G && (rootWindowInsets = getRootWindowInsets()) != null) {
            e0.c cVarI = g2.h(null, rootWindowInsets).f9096a.i();
            d dVar = this.f1554g;
            dVar.f10118o = Math.max(dVar.f10119p, cVarI.f8373a);
            d dVar2 = this.f1555h;
            dVar2.f10118o = Math.max(dVar2.f10119p, cVarI.f8375c);
        }
        this.f1559l = false;
        this.m = false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    @Override // android.view.View
    public final void onMeasure(int i3, int i6) {
        boolean z4;
        int mode = View.MeasureSpec.getMode(i3);
        int mode2 = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i6);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        if (this.f1569w != null) {
            WeakHashMap weakHashMap = a1.f9068a;
            if (i0.b(this)) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        WeakHashMap weakHashMap2 = a1.f9068a;
        int iD = j0.d(this);
        int childCount = getChildCount();
        boolean z6 = false;
        boolean z7 = false;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                v0.c cVar = (v0.c) childAt.getLayoutParams();
                if (z4) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(cVar.f10625a, iD);
                    if (i0.b(childAt)) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets = this.f1569w;
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = this.f1569w;
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) cVar).leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) cVar).topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) cVar).rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) cVar).bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (i(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) cVar).leftMargin) - ((ViewGroup.MarginLayoutParams) cVar).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) cVar).topMargin) - ((ViewGroup.MarginLayoutParams) cVar).bottomMargin, 1073741824));
                } else {
                    if (!k(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i7 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (F) {
                        float fI = o0.i(childAt);
                        float f = this.f1550b;
                        if (fI != f) {
                            o0.s(childAt, f);
                        }
                    }
                    int iG = g(childAt);
                    int i8 = iG & 7;
                    boolean z8 = i8 == 3;
                    if ((z8 && z6) || (!z8 && z7)) {
                        throw new IllegalStateException(n.m(new StringBuilder("Child drawer has absolute gravity "), (iG & 3) != 3 ? (iG & 5) == 5 ? "RIGHT" : Integer.toHexString(i8) : "LEFT", " but this DrawerLayout already has a drawer view along that edge"));
                    }
                    if (z8) {
                        z6 = true;
                    } else {
                        z7 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i3, this.f1551c + ((ViewGroup.MarginLayoutParams) cVar).leftMargin + ((ViewGroup.MarginLayoutParams) cVar).rightMargin, ((ViewGroup.MarginLayoutParams) cVar).width), ViewGroup.getChildMeasureSpec(i6, ((ViewGroup.MarginLayoutParams) cVar).topMargin + ((ViewGroup.MarginLayoutParams) cVar).bottomMargin, ((ViewGroup.MarginLayoutParams) cVar).height));
                }
            }
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        View viewD;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f1527a);
        int i3 = savedState.f1573c;
        if (i3 != 0 && (viewD = d(i3)) != null) {
            l(viewD);
        }
        int i6 = savedState.f1574d;
        if (i6 != 3) {
            m(i6, 3);
        }
        int i7 = savedState.f1575e;
        if (i7 != 3) {
            m(i7, 5);
        }
        int i8 = savedState.f;
        if (i8 != 3) {
            m(i8, 8388611);
        }
        int i9 = savedState.f1576g;
        if (i9 != 3) {
            m(i9, 8388613);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i3) {
        if (F) {
            return;
        }
        WeakHashMap weakHashMap = a1.f9068a;
        j0.d(this);
        j0.d(this);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f1573c = 0;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            v0.c cVar = (v0.c) getChildAt(i3).getLayoutParams();
            int i6 = cVar.f10628d;
            boolean z4 = i6 == 1;
            boolean z6 = i6 == 2;
            if (z4 || z6) {
                savedState.f1573c = cVar.f10625a;
                break;
            }
        }
        savedState.f1574d = this.f1560n;
        savedState.f1575e = this.f1561o;
        savedState.f = this.f1562p;
        savedState.f1576g = this.f1563q;
        return savedState;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z4;
        View childAt;
        d dVar = this.f1554g;
        dVar.k(motionEvent);
        this.f1555h.k(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x6 = motionEvent.getX();
            float y6 = motionEvent.getY();
            this.f1566t = x6;
            this.f1567u = y6;
            this.f1564r = false;
            return true;
        }
        if (action != 1) {
            if (action != 3) {
                return true;
            }
            c(true);
            this.f1564r = false;
            return true;
        }
        float x7 = motionEvent.getX();
        float y7 = motionEvent.getY();
        View viewH = dVar.h((int) x7, (int) y7);
        if (viewH != null && i(viewH)) {
            float f = x7 - this.f1566t;
            float f3 = y7 - this.f1567u;
            int i3 = dVar.f10107b;
            if ((f3 * f3) + (f * f) < i3 * i3) {
                int childCount = getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 >= childCount) {
                        childAt = null;
                        break;
                    }
                    childAt = getChildAt(i6);
                    if ((((v0.c) childAt.getLayoutParams()).f10628d & 1) == 1) {
                        break;
                    }
                    i6++;
                }
                z4 = childAt == null || f(childAt) == 2;
            }
        }
        c(z4);
        return true;
    }

    public final void p(View view, boolean z4) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if ((z4 || k(childAt)) && !(z4 && childAt == view)) {
                WeakHashMap weakHashMap = a1.f9068a;
                i0.s(childAt, 4);
            } else {
                WeakHashMap weakHashMap2 = a1.f9068a;
                i0.s(childAt, 1);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z4) {
        super.requestDisallowInterceptTouchEvent(z4);
        if (z4) {
            c(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f1559l) {
            return;
        }
        super.requestLayout();
    }

    public void setDrawerElevation(float f) {
        this.f1550b = f;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (k(childAt)) {
                float f3 = this.f1550b;
                WeakHashMap weakHashMap = a1.f9068a;
                o0.s(childAt, f3);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(b bVar) {
        if (bVar != null) {
            if (this.f1565s == null) {
                this.f1565s = new ArrayList();
            }
            this.f1565s.add(bVar);
        }
    }

    public void setDrawerLockMode(int i3) {
        m(i3, 3);
        m(i3, 5);
    }

    public void setScrimColor(int i3) {
        this.f1552d = i3;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f1568v = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i3) {
        this.f1568v = new ColorDrawable(i3);
        invalidate();
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.yscoco.kanha.R.attr.drawerLayoutStyle);
    }

    public DrawerLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f1549a = new j(4);
        this.f1552d = -1728053248;
        this.f = new Paint();
        this.m = true;
        this.f1560n = 3;
        this.f1561o = 3;
        this.f1562p = 3;
        this.f1563q = 3;
        this.B = new c(27, this);
        setDescendantFocusability(262144);
        float f = getResources().getDisplayMetrics().density;
        this.f1551c = (int) ((64.0f * f) + 0.5f);
        float f3 = f * 400.0f;
        v0.d dVar = new v0.d(this, 3);
        this.f1556i = dVar;
        v0.d dVar2 = new v0.d(this, 5);
        this.f1557j = dVar2;
        d dVar3 = new d(getContext(), this, dVar);
        dVar3.f10107b = (int) (dVar3.f10107b * 1.0f);
        this.f1554g = dVar3;
        dVar3.f10120q = 1;
        dVar3.f10117n = f3;
        dVar.f10630i = dVar3;
        d dVar4 = new d(getContext(), this, dVar2);
        dVar4.f10107b = (int) (1.0f * dVar4.f10107b);
        this.f1555h = dVar4;
        dVar4.f10120q = 2;
        dVar4.f10117n = f3;
        dVar2.f10630i = dVar4;
        setFocusableInTouchMode(true);
        WeakHashMap weakHashMap = a1.f9068a;
        i0.s(this, 1);
        a1.p(this, new t1(this));
        setMotionEventSplittingEnabled(false);
        if (i0.b(this)) {
            setOnApplyWindowInsetsListener(new v0.a());
            setSystemUiVisibility(1280);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C);
            try {
                this.f1568v = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, u0.a.f10468a, i3, 0);
        try {
            if (typedArrayObtainStyledAttributes2.hasValue(0)) {
                this.f1550b = typedArrayObtainStyledAttributes2.getDimension(0, 0.0f);
            } else {
                this.f1550b = getResources().getDimension(com.yscoco.kanha.R.dimen.def_drawer_elevation);
            }
            typedArrayObtainStyledAttributes2.recycle();
            this.f1571y = new ArrayList();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th2;
        }
    }

    public void setStatusBarBackground(int i3) {
        this.f1568v = i3 != 0 ? c0.c.b(getContext(), i3) : null;
        invalidate();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        v0.c cVar = new v0.c(context, attributeSet);
        cVar.f10625a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, D);
        cVar.f10625a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return cVar;
    }
}
