package androidx.coordinatorlayout.widget;

import a2.c;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.customview.view.AbsSavedState;
import androidx.emoji2.text.u;
import androidx.recyclerview.widget.y0;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.yscoco.kanha.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import m0.e;
import n0.a1;
import n0.g2;
import n0.i0;
import n0.j0;
import n0.l0;
import n0.m;
import n0.m0;
import n0.o0;
import n0.w;
import n0.x;
import p4.k;
import y.b;
import y.d;
import y.f;

/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements w, x {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f1418t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Class[] f1419u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final ThreadLocal f1420v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final androidx.viewpager2.widget.a f1421w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final e f1422x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f1424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f1426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f1427e;
    public final int[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1428g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1429h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f1430i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f1431j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f1432k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public k f1433l;
    public boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public g2 f1434n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1435o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f1436p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ViewGroup.OnHierarchyChangeListener f1437q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public c f1438r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final y0 f1439s;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public SparseArray f1440c;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i3 = parcel.readInt();
            int[] iArr = new int[i3];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f1440c = new SparseArray(i3);
            for (int i6 = 0; i6 < i3; i6++) {
                this.f1440c.append(iArr[i6], parcelableArray[i6]);
            }
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            SparseArray sparseArray = this.f1440c;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i6 = 0; i6 < size; i6++) {
                iArr[i6] = this.f1440c.keyAt(i6);
                parcelableArr[i6] = (Parcelable) this.f1440c.valueAt(i6);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i3);
        }
    }

    static {
        Package r3 = CoordinatorLayout.class.getPackage();
        f1418t = r3 != null ? r3.getName() : null;
        f1421w = new androidx.viewpager2.widget.a(6);
        f1419u = new Class[]{Context.class, AttributeSet.class};
        f1420v = new ThreadLocal();
        f1422x = new e(12);
    }

    public CoordinatorLayout(Context context) {
        this(context, null);
    }

    public static void A(View view, int i3) {
        y.e eVar = (y.e) view.getLayoutParams();
        int i6 = eVar.f10793i;
        if (i6 != i3) {
            WeakHashMap weakHashMap = a1.f9068a;
            view.offsetLeftAndRight(i3 - i6);
            eVar.f10793i = i3;
        }
    }

    public static void B(View view, int i3) {
        y.e eVar = (y.e) view.getLayoutParams();
        int i6 = eVar.f10794j;
        if (i6 != i3) {
            WeakHashMap weakHashMap = a1.f9068a;
            view.offsetTopAndBottom(i3 - i6);
            eVar.f10794j = i3;
        }
    }

    public static Rect k() {
        Rect rect = (Rect) f1422x.a();
        return rect == null ? new Rect() : rect;
    }

    public static void q(int i3, Rect rect, Rect rect2, y.e eVar, int i6, int i7) {
        int iWidth;
        int iHeight;
        int i8 = eVar.f10788c;
        if (i8 == 0) {
            i8 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i8, i3);
        int i9 = eVar.f10789d;
        if ((i9 & 7) == 0) {
            i9 |= 8388611;
        }
        if ((i9 & UMErrorCode.E_UM_BE_DEFLATE_FAILED) == 0) {
            i9 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i9, i3);
        int i10 = absoluteGravity & 7;
        int i11 = absoluteGravity & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
        int i12 = absoluteGravity2 & 7;
        int i13 = absoluteGravity2 & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
        if (i12 != 1) {
            iWidth = i12 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i13 != 16) {
            iHeight = i13 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i10 == 1) {
            iWidth -= i6 / 2;
        } else if (i10 != 5) {
            iWidth -= i6;
        }
        if (i11 == 16) {
            iHeight -= i7 / 2;
        } else if (i11 != 80) {
            iHeight -= i7;
        }
        rect2.set(iWidth, iHeight, i6 + iWidth, i7 + iHeight);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static y.e s(View view) {
        y.e eVar = (y.e) view.getLayoutParams();
        if (!eVar.f10787b) {
            if (view instanceof y.a) {
                b behavior = ((y.a) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                b bVar = eVar.f10786a;
                if (bVar != behavior) {
                    if (bVar != null) {
                        bVar.f();
                    }
                    eVar.f10786a = behavior;
                    eVar.f10787b = true;
                    if (behavior != null) {
                        behavior.c(eVar);
                    }
                }
                eVar.f10787b = true;
                return eVar;
            }
            y.c cVar = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                cVar = (y.c) superclass.getAnnotation(y.c.class);
                if (cVar != null) {
                    break;
                }
            }
            if (cVar != null) {
                try {
                    b bVar2 = (b) cVar.value().getDeclaredConstructor(null).newInstance(null);
                    b bVar3 = eVar.f10786a;
                    if (bVar3 != bVar2) {
                        if (bVar3 != null) {
                            bVar3.f();
                        }
                        eVar.f10786a = bVar2;
                        eVar.f10787b = true;
                        if (bVar2 != null) {
                            bVar2.c(eVar);
                        }
                    }
                } catch (Exception e7) {
                    Log.e("CoordinatorLayout", "Default behavior class " + cVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e7);
                }
            }
            eVar.f10787b = true;
        }
        return eVar;
    }

    public final void C() {
        WeakHashMap weakHashMap = a1.f9068a;
        if (!i0.b(this)) {
            o0.u(this, null);
            return;
        }
        if (this.f1438r == null) {
            this.f1438r = new c(29, this);
        }
        o0.u(this, this.f1438r);
        setSystemUiVisibility(1280);
    }

    @Override // n0.w
    public final void a(View view, View view2, int i3, int i6) {
        y0 y0Var = this.f1439s;
        if (i6 == 1) {
            y0Var.f2318b = i3;
        } else {
            y0Var.f2317a = i3;
        }
        this.f1432k = view2;
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            ((y.e) getChildAt(i7).getLayoutParams()).getClass();
        }
    }

    @Override // n0.w
    public final void b(View view, int i3) {
        y0 y0Var = this.f1439s;
        if (i3 == 1) {
            y0Var.f2318b = 0;
        } else {
            y0Var.f2317a = 0;
        }
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            y.e eVar = (y.e) childAt.getLayoutParams();
            if (eVar.a(i3)) {
                b bVar = eVar.f10786a;
                if (bVar != null) {
                    bVar.q(this, childAt, view, i3);
                }
                if (i3 == 0) {
                    eVar.m = false;
                } else if (i3 == 1) {
                    eVar.f10797n = false;
                }
                eVar.f10798o = false;
            }
        }
        this.f1432k = null;
    }

    @Override // n0.w
    public final void c(View view, int i3, int i6, int[] iArr, int i7) {
        b bVar;
        int childCount = getChildCount();
        boolean z4 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                y.e eVar = (y.e) childAt.getLayoutParams();
                if (eVar.a(i7) && (bVar = eVar.f10786a) != null) {
                    int[] iArr2 = this.f1427e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    bVar.k(this, childAt, view, i3, i6, iArr2, i7);
                    iMax = i3 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i6 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z4 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z4) {
            u(1);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof y.e) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j2) {
        b bVar = ((y.e) view.getLayoutParams()).f10786a;
        if (bVar != null) {
            bVar.getClass();
        }
        return super.drawChild(canvas, view, j2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1436p;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    @Override // n0.x
    public final void g(View view, int i3, int i6, int i7, int i8, int i9, int[] iArr) {
        b bVar;
        int childCount = getChildCount();
        int iMax = 0;
        int iMax2 = 0;
        boolean z4 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                y.e eVar = (y.e) childAt.getLayoutParams();
                if (eVar.a(i9) && (bVar = eVar.f10786a) != null) {
                    int[] iArr2 = this.f1427e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    bVar.l(this, childAt, i6, i7, i8, iArr2);
                    iMax = i7 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i8 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z4 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z4) {
            u(1);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new y.e();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new y.e(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        y();
        return Collections.unmodifiableList(this.f1423a);
    }

    public final g2 getLastWindowInsets() {
        return this.f1434n;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        y0 y0Var = this.f1439s;
        return y0Var.f2318b | y0Var.f2317a;
    }

    public Drawable getStatusBarBackground() {
        return this.f1436p;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    @Override // n0.w
    public final void i(View view, int i3, int i6, int i7, int i8, int i9) {
        g(view, i3, i6, i7, i8, 0, this.f);
    }

    @Override // n0.w
    public final boolean j(View view, View view2, int i3, int i6) {
        int childCount = getChildCount();
        boolean z4 = false;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                y.e eVar = (y.e) childAt.getLayoutParams();
                b bVar = eVar.f10786a;
                if (bVar != null) {
                    boolean zP = bVar.p(this, childAt, view, view2, i3, i6);
                    z4 |= zP;
                    if (i6 == 0) {
                        eVar.m = zP;
                    } else if (i6 == 1) {
                        eVar.f10797n = zP;
                    }
                } else if (i6 == 0) {
                    eVar.m = false;
                } else if (i6 == 1) {
                    eVar.f10797n = false;
                }
            }
        }
        return z4;
    }

    public final void l(y.e eVar, Rect rect, int i3, int i6) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i3) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i6) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin));
        rect.set(iMax, iMax2, i3 + iMax, i6 + iMax2);
    }

    public final void m(View view) {
        List list = (List) ((p.k) this.f1424b.f1626b).getOrDefault(view, null);
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            View view2 = (View) list.get(i3);
            b bVar = ((y.e) view2.getLayoutParams()).f10786a;
            if (bVar != null) {
                bVar.d(this, view2, view);
            }
        }
    }

    public final void n(View view, Rect rect, boolean z4) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z4) {
            p(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public final ArrayList o(View view) {
        p.k kVar = (p.k) this.f1424b.f1626b;
        int i3 = kVar.f9790c;
        ArrayList arrayList = null;
        for (int i6 = 0; i6 < i3; i6++) {
            ArrayList arrayList2 = (ArrayList) kVar.j(i6);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(kVar.h(i6));
            }
        }
        ArrayList arrayList3 = this.f1426d;
        arrayList3.clear();
        if (arrayList != null) {
            arrayList3.addAll(arrayList);
        }
        return arrayList3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(false);
        int i3 = 1;
        if (this.m) {
            if (this.f1433l == null) {
                this.f1433l = new k(i3, this);
            }
            getViewTreeObserver().addOnPreDrawListener(this.f1433l);
        }
        if (this.f1434n == null) {
            WeakHashMap weakHashMap = a1.f9068a;
            if (i0.b(this)) {
                m0.c(this);
            }
        }
        this.f1429h = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        if (this.m && this.f1433l != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f1433l);
        }
        View view = this.f1432k;
        if (view != null) {
            b(view, 0);
        }
        this.f1429h = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f1435o || this.f1436p == null) {
            return;
        }
        g2 g2Var = this.f1434n;
        int iD = g2Var != null ? g2Var.d() : 0;
        if (iD > 0) {
            this.f1436p.setBounds(0, 0, getWidth(), iD);
            this.f1436p.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z(true);
        }
        boolean zX = x(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zX;
        }
        z(true);
        return zX;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        b bVar;
        WeakHashMap weakHashMap = a1.f9068a;
        int iD = j0.d(this);
        ArrayList arrayList = this.f1423a;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            View view = (View) arrayList.get(i9);
            if (view.getVisibility() != 8 && ((bVar = ((y.e) view.getLayoutParams()).f10786a) == null || !bVar.h(this, view, iD))) {
                v(view, iD);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x012e  */
    /* JADX WARN: Code duplicated, block: B:73:0x015f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0169  */
    /* JADX WARN: Code duplicated, block: B:79:0x0188  */
    /* JADX WARN: Code duplicated, block: B:80:0x018b  */
    @Override // android.view.View
    public final void onMeasure(int i3, int i6) {
        int i7;
        boolean z4;
        int i8;
        int i9;
        int i10;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        b bVar;
        int i11;
        int i12;
        boolean z6;
        int i13;
        int i14;
        ArrayList arrayList;
        int i15;
        View view;
        int i16;
        boolean zI;
        int iMax;
        CoordinatorLayout coordinatorLayout = this;
        coordinatorLayout.y();
        int childCount = coordinatorLayout.getChildCount();
        int i17 = 0;
        loop0: while (true) {
            i7 = 1;
            if (i17 >= childCount) {
                z4 = false;
                break;
            }
            View childAt = coordinatorLayout.getChildAt(i17);
            p.k kVar = (p.k) coordinatorLayout.f1424b.f1626b;
            int i18 = kVar.f9790c;
            for (int i19 = 0; i19 < i18; i19++) {
                ArrayList arrayList2 = (ArrayList) kVar.j(i19);
                if (arrayList2 != null && arrayList2.contains(childAt)) {
                    z4 = true;
                    break loop0;
                }
            }
            i17++;
        }
        if (z4 != coordinatorLayout.m) {
            if (z4) {
                if (coordinatorLayout.f1429h) {
                    if (coordinatorLayout.f1433l == null) {
                        coordinatorLayout.f1433l = new k(i7, coordinatorLayout);
                    }
                    coordinatorLayout.getViewTreeObserver().addOnPreDrawListener(coordinatorLayout.f1433l);
                }
                coordinatorLayout.m = true;
            } else {
                if (coordinatorLayout.f1429h && coordinatorLayout.f1433l != null) {
                    coordinatorLayout.getViewTreeObserver().removeOnPreDrawListener(coordinatorLayout.f1433l);
                }
                coordinatorLayout.m = false;
            }
        }
        int paddingLeft = coordinatorLayout.getPaddingLeft();
        int paddingTop = coordinatorLayout.getPaddingTop();
        int paddingRight = coordinatorLayout.getPaddingRight();
        int paddingBottom = coordinatorLayout.getPaddingBottom();
        WeakHashMap weakHashMap = a1.f9068a;
        int iD = j0.d(coordinatorLayout);
        boolean z7 = iD == 1;
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i6);
        int size2 = View.MeasureSpec.getSize(i6);
        int i20 = paddingLeft + paddingRight;
        int i21 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = coordinatorLayout.getSuggestedMinimumWidth();
        int suggestedMinimumHeight = coordinatorLayout.getSuggestedMinimumHeight();
        boolean z8 = coordinatorLayout.f1434n != null && i0.b(coordinatorLayout);
        ArrayList arrayList3 = coordinatorLayout.f1423a;
        int size3 = arrayList3.size();
        int i22 = 0;
        int iCombineMeasuredStates = 0;
        while (i22 < size3) {
            View view2 = (View) arrayList3.get(i22);
            int i23 = suggestedMinimumWidth;
            if (view2.getVisibility() == 8) {
                arrayList = arrayList3;
                i9 = size3;
                i16 = i22;
                i11 = paddingLeft;
                suggestedMinimumWidth = i23;
                z6 = false;
                i13 = paddingRight;
            } else {
                y.e eVar = (y.e) view2.getLayoutParams();
                int i24 = eVar.f10790e;
                if (i24 < 0 || mode == 0) {
                    i8 = suggestedMinimumHeight;
                } else {
                    int iR = coordinatorLayout.r(i24);
                    int i25 = eVar.f10788c;
                    if (i25 == 0) {
                        i25 = 8388661;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i25, iD) & 7;
                    i8 = suggestedMinimumHeight;
                    if ((absoluteGravity != 3 || z7) && !(absoluteGravity == 5 && z7)) {
                        if ((absoluteGravity == 5 && !z7) || (absoluteGravity == 3 && z7)) {
                            iMax = Math.max(0, iR - paddingLeft);
                        }
                        if (z8 || i0.b(view2)) {
                            iMakeMeasureSpec = i3;
                            iMakeMeasureSpec2 = i6;
                        } else {
                            int iC = coordinatorLayout.f1434n.c() + coordinatorLayout.f1434n.b();
                            int iA = coordinatorLayout.f1434n.a() + coordinatorLayout.f1434n.d();
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iC, mode);
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iA, mode2);
                        }
                        bVar = eVar.f10786a;
                        if (bVar != null) {
                            z6 = false;
                            i11 = paddingLeft;
                            i12 = i23;
                            i13 = paddingRight;
                            i14 = i8;
                            arrayList = arrayList3;
                            int i26 = iMakeMeasureSpec;
                            i16 = i22;
                            int i27 = iMakeMeasureSpec2;
                            zI = bVar.i(this, view2, i26, i10, i27);
                            view = view2;
                            iMakeMeasureSpec = i26;
                            i15 = i27;
                            if (zI) {
                                coordinatorLayout = this;
                            }
                            int iMax2 = Math.max(i12, view.getMeasuredWidth() + i20 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                            int iMax3 = Math.max(i14, view.getMeasuredHeight() + i21 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                            suggestedMinimumWidth = iMax2;
                            suggestedMinimumHeight = iMax3;
                        } else {
                            i11 = paddingLeft;
                            i12 = i23;
                            z6 = false;
                            i13 = paddingRight;
                            i14 = i8;
                            arrayList = arrayList3;
                            i15 = iMakeMeasureSpec2;
                            view = view2;
                            i16 = i22;
                        }
                        coordinatorLayout = this;
                        coordinatorLayout.measureChildWithMargins(view, iMakeMeasureSpec, i10, i15, 0);
                        int iMax4 = Math.max(i12, view.getMeasuredWidth() + i20 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                        int iMax5 = Math.max(i14, view.getMeasuredHeight() + i21 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                        suggestedMinimumWidth = iMax4;
                        suggestedMinimumHeight = iMax5;
                    } else {
                        iMax = Math.max(0, (size - paddingRight) - iR);
                    }
                    int i28 = size3;
                    i10 = iMax;
                    i9 = i28;
                    if (z8) {
                        iMakeMeasureSpec = i3;
                        iMakeMeasureSpec2 = i6;
                    } else {
                        iMakeMeasureSpec = i3;
                        iMakeMeasureSpec2 = i6;
                    }
                    bVar = eVar.f10786a;
                    if (bVar != null) {
                        z6 = false;
                        i11 = paddingLeft;
                        i12 = i23;
                        i13 = paddingRight;
                        i14 = i8;
                        arrayList = arrayList3;
                        int i29 = iMakeMeasureSpec;
                        i16 = i22;
                        int i210 = iMakeMeasureSpec2;
                        zI = bVar.i(this, view2, i29, i10, i210);
                        view = view2;
                        iMakeMeasureSpec = i29;
                        i15 = i210;
                        if (zI) {
                            coordinatorLayout = this;
                        }
                        int iMax6 = Math.max(i12, view.getMeasuredWidth() + i20 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                        int iMax7 = Math.max(i14, view.getMeasuredHeight() + i21 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                        suggestedMinimumWidth = iMax6;
                        suggestedMinimumHeight = iMax7;
                    } else {
                        i11 = paddingLeft;
                        i12 = i23;
                        z6 = false;
                        i13 = paddingRight;
                        i14 = i8;
                        arrayList = arrayList3;
                        i15 = iMakeMeasureSpec2;
                        view = view2;
                        i16 = i22;
                    }
                    coordinatorLayout = this;
                    coordinatorLayout.measureChildWithMargins(view, iMakeMeasureSpec, i10, i15, 0);
                    int iMax8 = Math.max(i12, view.getMeasuredWidth() + i20 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                    int iMax9 = Math.max(i14, view.getMeasuredHeight() + i21 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    suggestedMinimumWidth = iMax8;
                    suggestedMinimumHeight = iMax9;
                }
                i9 = size3;
                i10 = 0;
                if (z8) {
                    iMakeMeasureSpec = i3;
                    iMakeMeasureSpec2 = i6;
                } else {
                    iMakeMeasureSpec = i3;
                    iMakeMeasureSpec2 = i6;
                }
                bVar = eVar.f10786a;
                if (bVar != null) {
                    z6 = false;
                    i11 = paddingLeft;
                    i12 = i23;
                    i13 = paddingRight;
                    i14 = i8;
                    arrayList = arrayList3;
                    int i211 = iMakeMeasureSpec;
                    i16 = i22;
                    int i212 = iMakeMeasureSpec2;
                    zI = bVar.i(this, view2, i211, i10, i212);
                    view = view2;
                    iMakeMeasureSpec = i211;
                    i15 = i212;
                    if (zI) {
                        coordinatorLayout = this;
                    }
                    int iMax10 = Math.max(i12, view.getMeasuredWidth() + i20 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                    int iMax11 = Math.max(i14, view.getMeasuredHeight() + i21 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    suggestedMinimumWidth = iMax10;
                    suggestedMinimumHeight = iMax11;
                } else {
                    i11 = paddingLeft;
                    i12 = i23;
                    z6 = false;
                    i13 = paddingRight;
                    i14 = i8;
                    arrayList = arrayList3;
                    i15 = iMakeMeasureSpec2;
                    view = view2;
                    i16 = i22;
                }
                coordinatorLayout = this;
                coordinatorLayout.measureChildWithMargins(view, iMakeMeasureSpec, i10, i15, 0);
                int iMax12 = Math.max(i12, view.getMeasuredWidth() + i20 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                int iMax13 = Math.max(i14, view.getMeasuredHeight() + i21 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                suggestedMinimumWidth = iMax12;
                suggestedMinimumHeight = iMax13;
            }
            i22 = i16 + 1;
            paddingLeft = i11;
            paddingRight = i13;
            size3 = i9;
            arrayList3 = arrayList;
        }
        int i30 = iCombineMeasuredStates;
        coordinatorLayout.setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i3, (-16777216) & i30), View.resolveSizeAndState(suggestedMinimumHeight, i6, i30 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f3, boolean z4) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                y.e eVar = (y.e) childAt.getLayoutParams();
                if (eVar.a(0)) {
                    b bVar = eVar.f10786a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f3) {
        b bVar;
        int childCount = getChildCount();
        boolean zJ = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                y.e eVar = (y.e) childAt.getLayoutParams();
                if (eVar.a(0) && (bVar = eVar.f10786a) != null) {
                    zJ |= bVar.j(view);
                }
            }
        }
        return zJ;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i3, int i6, int[] iArr) {
        c(view, i3, i6, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i3, int i6, int i7, int i8) {
        i(view, i3, i6, i7, i8, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i3) {
        a(view, view2, i3, 0);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f1527a);
        SparseArray sparseArray = savedState.f1440c;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            int id = childAt.getId();
            b bVar = s(childAt).f10786a;
            if (id != -1 && bVar != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                bVar.n(childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableO;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            int id = childAt.getId();
            b bVar = ((y.e) childAt.getLayoutParams()).f10786a;
            if (id != -1 && bVar != null && (parcelableO = bVar.o(childAt)) != null) {
                sparseArray.append(id, parcelableO);
            }
        }
        savedState.f1440c = sparseArray;
        return savedState;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i3) {
        return j(view, view2, i3, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        b(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0035 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015 A[PHI: r3
  0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0022, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zX;
        boolean zR;
        MotionEvent motionEventObtain;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f1431j == null) {
            zX = x(motionEvent, 1);
            if (!zX) {
                zR = false;
            }
            motionEventObtain = null;
            if (this.f1431j == null) {
                zR |= super.onTouchEvent(motionEvent);
            } else if (zX) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEventObtain);
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
            if (actionMasked == 1 && actionMasked != 3) {
                return zR;
            }
            z(false);
            return zR;
        }
        zX = false;
        b bVar = ((y.e) this.f1431j.getLayoutParams()).f10786a;
        if (bVar != null) {
            zR = bVar.r(this, this.f1431j, motionEvent);
        } else {
            zR = false;
        }
        motionEventObtain = null;
        if (this.f1431j == null) {
            zR |= super.onTouchEvent(motionEvent);
        } else if (zX) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            motionEventObtain = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
            super.onTouchEvent(motionEventObtain);
        }
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        if (actionMasked == 1) {
        }
        z(false);
        return zR;
    }

    public final void p(View view, Rect rect) {
        ThreadLocal threadLocal = f.f10800a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal threadLocal2 = f.f10800a;
        Matrix matrix = (Matrix) threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        f.a(this, view, matrix);
        ThreadLocal threadLocal3 = f.f10801b;
        RectF rectF = (RectF) threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    public final int r(int i3) {
        int[] iArr = this.f1430i;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i3);
            return 0;
        }
        if (i3 >= 0 && i3 < iArr.length) {
            return iArr[i3];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i3 + " out of range for " + this);
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z4) {
        b bVar = ((y.e) view.getLayoutParams()).f10786a;
        if (bVar == null || !bVar.m(this, view, rect, z4)) {
            return super.requestChildRectangleOnScreen(view, rect, z4);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z4) {
        super.requestDisallowInterceptTouchEvent(z4);
        if (!z4 || this.f1428g) {
            return;
        }
        z(false);
        this.f1428g = true;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z4) {
        super.setFitsSystemWindows(z4);
        C();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f1437q = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f1436p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f1436p = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f1436p.setState(getDrawableState());
                }
                Drawable drawable3 = this.f1436p;
                WeakHashMap weakHashMap = a1.f9068a;
                f0.c.b(drawable3, j0.d(this));
                this.f1436p.setVisible(getVisibility() == 0, false);
                this.f1436p.setCallback(this);
            }
            WeakHashMap weakHashMap2 = a1.f9068a;
            i0.k(this);
        }
    }

    public void setStatusBarBackgroundColor(int i3) {
        setStatusBarBackground(new ColorDrawable(i3));
    }

    public void setStatusBarBackgroundResource(int i3) {
        setStatusBarBackground(i3 != 0 ? c0.c.b(getContext(), i3) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        boolean z4 = i3 == 0;
        Drawable drawable = this.f1436p;
        if (drawable == null || drawable.isVisible() == z4) {
            return;
        }
        this.f1436p.setVisible(z4, false);
    }

    public final boolean t(View view, int i3, int i6) {
        e eVar = f1422x;
        Rect rectK = k();
        p(view, rectK);
        try {
            return rectK.contains(i3, i6);
        } finally {
            rectK.setEmpty();
            eVar.c(rectK);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00de  */
    public final void u(int i3) {
        int i6;
        Rect rect;
        int i7;
        ArrayList arrayList;
        boolean zD;
        boolean z4;
        boolean z6;
        int width;
        int i8;
        int i9;
        int i10;
        int height;
        int i11;
        int i12;
        int i13;
        y.e eVar;
        int i14;
        View view;
        b bVar;
        WeakHashMap weakHashMap = a1.f9068a;
        int iD = j0.d(this);
        ArrayList arrayList2 = this.f1423a;
        int size = arrayList2.size();
        Rect rectK = k();
        Rect rectK2 = k();
        Rect rectK3 = k();
        int i15 = 0;
        while (true) {
            e eVar2 = f1422x;
            if (i15 >= size) {
                Rect rect2 = rectK3;
                rectK.setEmpty();
                eVar2.c(rectK);
                rectK2.setEmpty();
                eVar2.c(rectK2);
                rect2.setEmpty();
                eVar2.c(rect2);
                return;
            }
            View view2 = (View) arrayList2.get(i15);
            y.e eVar3 = (y.e) view2.getLayoutParams();
            if (i3 != 0 || view2.getVisibility() != 8) {
                int i16 = 0;
                while (i16 < i15) {
                    if (eVar3.f10796l == ((View) arrayList2.get(i16))) {
                        y.e eVar4 = (y.e) view2.getLayoutParams();
                        if (eVar4.f10795k != null) {
                            Rect rectK4 = k();
                            Rect rectK5 = k();
                            y.e eVar5 = eVar3;
                            Rect rectK6 = k();
                            p(eVar4.f10795k, rectK4);
                            n(view2, rectK5, false);
                            int measuredWidth = view2.getMeasuredWidth();
                            View view3 = view2;
                            int measuredHeight = view3.getMeasuredHeight();
                            eVar = eVar5;
                            i14 = i16;
                            iD = iD;
                            view = view3;
                            q(iD, rectK4, rectK6, eVar4, measuredWidth, measuredHeight);
                            boolean z7 = (rectK6.left == rectK5.left && rectK6.top == rectK5.top) ? false : true;
                            l(eVar4, rectK6, measuredWidth, measuredHeight);
                            int i17 = rectK6.left - rectK5.left;
                            int i18 = rectK6.top - rectK5.top;
                            if (i17 != 0) {
                                WeakHashMap weakHashMap2 = a1.f9068a;
                                view.offsetLeftAndRight(i17);
                            }
                            if (i18 != 0) {
                                WeakHashMap weakHashMap3 = a1.f9068a;
                                view.offsetTopAndBottom(i18);
                            }
                            if (z7 && (bVar = eVar4.f10786a) != null) {
                                bVar.d(this, view, eVar4.f10795k);
                            }
                            rectK4.setEmpty();
                            eVar2.c(rectK4);
                            rectK5.setEmpty();
                            eVar2.c(rectK5);
                            rectK6.setEmpty();
                            eVar2.c(rectK6);
                        } else {
                            eVar = eVar3;
                            i14 = i16;
                            view = view2;
                        }
                    } else {
                        eVar = eVar3;
                        i14 = i16;
                        view = view2;
                    }
                    i16 = i14 + 1;
                    eVar3 = eVar;
                    view2 = view;
                    arrayList2 = arrayList2;
                    size = size;
                    i15 = i15;
                    rectK3 = rectK3;
                }
                ArrayList arrayList3 = arrayList2;
                y.e eVar6 = eVar3;
                int i19 = size;
                Rect rect3 = rectK3;
                i6 = i15;
                View view4 = view2;
                n(view4, rectK2, true);
                if (eVar6.f10791g != 0 && !rectK2.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(eVar6.f10791g, iD);
                    int i20 = absoluteGravity & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
                    if (i20 == 48) {
                        rectK.top = Math.max(rectK.top, rectK2.bottom);
                    } else if (i20 == 80) {
                        rectK.bottom = Math.max(rectK.bottom, getHeight() - rectK2.top);
                    }
                    int i21 = absoluteGravity & 7;
                    if (i21 == 3) {
                        rectK.left = Math.max(rectK.left, rectK2.right);
                    } else if (i21 == 5) {
                        rectK.right = Math.max(rectK.right, getWidth() - rectK2.left);
                    }
                }
                if (eVar6.f10792h != 0 && view4.getVisibility() == 0) {
                    WeakHashMap weakHashMap4 = a1.f9068a;
                    if (l0.c(view4) && view4.getWidth() > 0 && view4.getHeight() > 0) {
                        y.e eVar7 = (y.e) view4.getLayoutParams();
                        b bVar2 = eVar7.f10786a;
                        Rect rectK7 = k();
                        Rect rectK8 = k();
                        rectK8.set(view4.getLeft(), view4.getTop(), view4.getRight(), view4.getBottom());
                        if (bVar2 == null || !bVar2.a(view4, rectK7)) {
                            rectK7.set(rectK8);
                        } else if (!rectK8.contains(rectK7)) {
                            throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectK7.toShortString() + " | Bounds:" + rectK8.toShortString());
                        }
                        rectK8.setEmpty();
                        eVar2.c(rectK8);
                        if (rectK7.isEmpty()) {
                            rectK7.setEmpty();
                            eVar2.c(rectK7);
                        } else {
                            int absoluteGravity2 = Gravity.getAbsoluteGravity(eVar7.f10792h, iD);
                            if ((absoluteGravity2 & 48) != 48 || (i12 = (rectK7.top - ((ViewGroup.MarginLayoutParams) eVar7).topMargin) - eVar7.f10794j) >= (i13 = rectK.top)) {
                                z4 = false;
                            } else {
                                B(view4, i13 - i12);
                                z4 = true;
                            }
                            if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - rectK7.bottom) - ((ViewGroup.MarginLayoutParams) eVar7).bottomMargin) + eVar7.f10794j) < (i11 = rectK.bottom)) {
                                B(view4, height - i11);
                                z4 = true;
                            }
                            if (!z4) {
                                B(view4, 0);
                            }
                            if ((absoluteGravity2 & 3) != 3 || (i9 = (rectK7.left - ((ViewGroup.MarginLayoutParams) eVar7).leftMargin) - eVar7.f10793i) >= (i10 = rectK.left)) {
                                z6 = false;
                            } else {
                                A(view4, i10 - i9);
                                z6 = true;
                            }
                            if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - rectK7.right) - ((ViewGroup.MarginLayoutParams) eVar7).rightMargin) + eVar7.f10793i) < (i8 = rectK.right)) {
                                A(view4, width - i8);
                                z6 = true;
                            }
                            if (!z6) {
                                A(view4, 0);
                            }
                            rectK7.setEmpty();
                            eVar2.c(rectK7);
                        }
                    }
                }
                if (i3 != 2) {
                    rect = rect3;
                    rect.set(((y.e) view4.getLayoutParams()).f10799p);
                    if (rect.equals(rectK2)) {
                        arrayList = arrayList3;
                        i7 = i19;
                    } else {
                        ((y.e) view4.getLayoutParams()).f10799p.set(rectK2);
                    }
                } else {
                    rect = rect3;
                }
                int i22 = i6 + 1;
                i7 = i19;
                while (true) {
                    arrayList = arrayList3;
                    if (i22 >= i7) {
                        break;
                    }
                    View view5 = (View) arrayList.get(i22);
                    y.e eVar8 = (y.e) view5.getLayoutParams();
                    b bVar3 = eVar8.f10786a;
                    if (bVar3 != null && bVar3.b(view5, view4)) {
                        if (i3 == 0 && eVar8.f10798o) {
                            eVar8.f10798o = false;
                        } else {
                            if (i3 != 2) {
                                zD = bVar3.d(this, view5, view4);
                            } else {
                                bVar3.e(this, view4);
                                zD = true;
                            }
                            if (i3 == 1) {
                                eVar8.f10798o = zD;
                            }
                        }
                    }
                    i22++;
                    arrayList3 = arrayList;
                }
            } else {
                arrayList = arrayList2;
                i7 = size;
                rect = rectK3;
                i6 = i15;
            }
            i15 = i6 + 1;
            rectK3 = rect;
            size = i7;
            arrayList2 = arrayList;
        }
    }

    public final void v(View view, int i3) {
        int i6;
        y.e eVar = (y.e) view.getLayoutParams();
        View view2 = eVar.f10795k;
        if (view2 == null && eVar.f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        e eVar2 = f1422x;
        if (view2 != null) {
            Rect rectK = k();
            Rect rectK2 = k();
            try {
                p(view2, rectK);
                y.e eVar3 = (y.e) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                q(i3, rectK, rectK2, eVar3, measuredWidth, measuredHeight);
                l(eVar3, rectK2, measuredWidth, measuredHeight);
                view.layout(rectK2.left, rectK2.top, rectK2.right, rectK2.bottom);
                return;
            } finally {
                rectK.setEmpty();
                eVar2.c(rectK);
                rectK2.setEmpty();
                eVar2.c(rectK2);
            }
        }
        int i7 = eVar.f10790e;
        if (i7 < 0) {
            y.e eVar4 = (y.e) view.getLayoutParams();
            Rect rectK3 = k();
            rectK3.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar4).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar4).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) eVar4).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) eVar4).bottomMargin);
            if (this.f1434n != null) {
                WeakHashMap weakHashMap = a1.f9068a;
                if (i0.b(this) && !i0.b(view)) {
                    rectK3.left = this.f1434n.b() + rectK3.left;
                    rectK3.top = this.f1434n.d() + rectK3.top;
                    rectK3.right -= this.f1434n.c();
                    rectK3.bottom -= this.f1434n.a();
                }
            }
            Rect rectK4 = k();
            int i8 = eVar4.f10788c;
            if ((i8 & 7) == 0) {
                i8 |= 8388611;
            }
            if ((i8 & UMErrorCode.E_UM_BE_DEFLATE_FAILED) == 0) {
                i8 |= 48;
            }
            m.b(i8, view.getMeasuredWidth(), view.getMeasuredHeight(), rectK3, rectK4, i3);
            view.layout(rectK4.left, rectK4.top, rectK4.right, rectK4.bottom);
            rectK3.setEmpty();
            eVar2.c(rectK3);
            rectK4.setEmpty();
            eVar2.c(rectK4);
            return;
        }
        y.e eVar5 = (y.e) view.getLayoutParams();
        int i9 = eVar5.f10788c;
        if (i9 == 0) {
            i9 = 8388661;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i9, i3);
        int i10 = absoluteGravity & 7;
        int i11 = absoluteGravity & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth2 = view.getMeasuredWidth();
        int measuredHeight2 = view.getMeasuredHeight();
        if (i3 == 1) {
            i7 = width - i7;
        }
        int iR = r(i7) - measuredWidth2;
        if (i10 == 1) {
            iR += measuredWidth2 / 2;
        } else if (i10 == 5) {
            iR += measuredWidth2;
        }
        if (i11 != 16) {
            i6 = i11 != 80 ? 0 : measuredHeight2;
        } else {
            i6 = measuredHeight2 / 2;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar5).leftMargin, Math.min(iR, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) eVar5).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar5).topMargin, Math.min(i6, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) eVar5).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth2 + iMax, measuredHeight2 + iMax2);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1436p;
    }

    public final void w(int i3, int i6, int i7, View view) {
        measureChildWithMargins(view, i3, i6, i7, 0);
    }

    public final boolean x(MotionEvent motionEvent, int i3) {
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.f1425c;
        arrayList.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i6 = childCount - 1; i6 >= 0; i6--) {
            arrayList.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i6) : i6));
        }
        androidx.viewpager2.widget.a aVar = f1421w;
        if (aVar != null) {
            Collections.sort(arrayList, aVar);
        }
        int size = arrayList.size();
        MotionEvent motionEventObtain = null;
        boolean zG = false;
        for (int i7 = 0; i7 < size; i7++) {
            View view = (View) arrayList.get(i7);
            b bVar = ((y.e) view.getLayoutParams()).f10786a;
            if (zG && actionMasked != 0) {
                if (bVar != null) {
                    if (motionEventObtain == null) {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    }
                    if (i3 == 0) {
                        bVar.g(this, view, motionEventObtain);
                    } else if (i3 == 1) {
                        bVar.r(this, view, motionEventObtain);
                    }
                }
            } else if (!zG && bVar != null) {
                if (i3 == 0) {
                    zG = bVar.g(this, view, motionEvent);
                } else if (i3 == 1) {
                    zG = bVar.r(this, view, motionEvent);
                }
                if (zG) {
                    this.f1431j = view;
                }
            }
        }
        arrayList.clear();
        return zG;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x007e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0084  */
    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:38:0x0095
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void y() {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.y():void");
    }

    public final void z(boolean z4) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            b bVar = ((y.e) childAt.getLayoutParams()).f10786a;
            if (bVar != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z4) {
                    bVar.g(this, childAt, motionEventObtain);
                } else {
                    bVar.r(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i6 = 0; i6 < childCount; i6++) {
            ((y.e) getChildAt(i6).getLayoutParams()).getClass();
        }
        this.f1431j = null;
        this.f1428g = false;
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.coordinatorLayoutStyle);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof y.e) {
            return new y.e((y.e) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new y.e((ViewGroup.MarginLayoutParams) layoutParams) : new y.e(layoutParams);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i3) {
        TypedArray typedArrayObtainStyledAttributes;
        CoordinatorLayout coordinatorLayout;
        Context context2;
        super(context, attributeSet, i3);
        this.f1423a = new ArrayList();
        this.f1424b = new u(8);
        this.f1425c = new ArrayList();
        this.f1426d = new ArrayList();
        this.f1427e = new int[2];
        this.f = new int[2];
        this.f1439s = new y0();
        int[] iArr = x.a.f10753a;
        if (i3 == 0) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, R.style.Widget_Support_CoordinatorLayout);
        } else {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i3, 0);
        }
        TypedArray typedArray = typedArrayObtainStyledAttributes;
        if (Build.VERSION.SDK_INT < 29) {
            coordinatorLayout = this;
            context2 = context;
        } else if (i3 == 0) {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, iArr, attributeSet, typedArray, 0, R.style.Widget_Support_CoordinatorLayout);
        } else {
            context2 = context;
            coordinatorLayout = this;
            coordinatorLayout.saveAttributeDataForStyleable(context2, iArr, attributeSet, typedArray, i3, 0);
        }
        int resourceId = typedArray.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            coordinatorLayout.f1430i = intArray;
            float f = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i6 = 0; i6 < length; i6++) {
                int[] iArr2 = coordinatorLayout.f1430i;
                iArr2[i6] = (int) (iArr2[i6] * f);
            }
        }
        coordinatorLayout.f1436p = typedArray.getDrawable(1);
        typedArray.recycle();
        C();
        super.setOnHierarchyChangeListener(new d(this));
        WeakHashMap weakHashMap = a1.f9068a;
        if (i0.c(this) == 0) {
            i0.s(this, 1);
        }
    }
}
