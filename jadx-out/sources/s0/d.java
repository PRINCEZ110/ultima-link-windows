package s0;

import a3.l;
import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.OverScroller;
import com.yscoco.lib.util.LicenseUtil;
import java.util.Arrays;
import java.util.WeakHashMap;
import n0.a1;
import q1.e;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final e f10105x = new e(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10107b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f10109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f10110e;
    public float[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f10111g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f10112h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f10113i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f10114j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10115k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public VelocityTracker f10116l;
    public final float m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f10117n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f10118o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f10119p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f10120q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final OverScroller f10121r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final m2.a f10122s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public View f10123t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f10124u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ViewGroup f10125v;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10108c = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final l f10126w = new l(16, this);

    public d(Context context, ViewGroup viewGroup, m2.a aVar) {
        if (aVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f10125v = viewGroup;
        this.f10122s = aVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i3 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f10119p = i3;
        this.f10118o = i3;
        this.f10107b = viewConfiguration.getScaledTouchSlop();
        this.m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f10117n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f10121r = new OverScroller(context, f10105x);
    }

    public final void a() {
        this.f10108c = -1;
        float[] fArr = this.f10109d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f10110e, 0.0f);
            Arrays.fill(this.f, 0.0f);
            Arrays.fill(this.f10111g, 0.0f);
            Arrays.fill(this.f10112h, 0);
            Arrays.fill(this.f10113i, 0);
            Arrays.fill(this.f10114j, 0);
            this.f10115k = 0;
        }
        VelocityTracker velocityTracker = this.f10116l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f10116l = null;
        }
    }

    public final void b(View view, int i3) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.f10125v;
        if (parent != viewGroup) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ")");
        }
        this.f10123t = view;
        this.f10108c = i3;
        this.f10122s.J(view, i3);
        p(1);
    }

    public final boolean c(float f, float f3, int i3, int i6) {
        float fAbs = Math.abs(f);
        float fAbs2 = Math.abs(f3);
        if ((this.f10112h[i3] & i6) != i6 || (this.f10120q & i6) == 0 || (this.f10114j[i3] & i6) == i6 || (this.f10113i[i3] & i6) == i6) {
            return false;
        }
        float f7 = this.f10107b;
        if (fAbs <= f7 && fAbs2 <= f7) {
            return false;
        }
        if (fAbs < fAbs2 * 0.5f) {
            this.f10122s.getClass();
        }
        return (this.f10113i[i3] & i6) == 0 && fAbs > ((float) this.f10107b);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0044 A[RETURN] */
    public final boolean d(View view, float f, float f3) {
        if (view != null) {
            m2.a aVar = this.f10122s;
            boolean z4 = aVar.y(view) > 0;
            boolean z6 = aVar.z() > 0;
            if (z4 && z6) {
                float f7 = (f3 * f3) + (f * f);
                int i3 = this.f10107b;
                if (f7 > i3 * i3) {
                    return true;
                }
            } else if (!z4 ? !(!z6 || Math.abs(f3) <= this.f10107b) : Math.abs(f) > this.f10107b) {
                return true;
            }
        }
        return false;
    }

    public final void e(int i3) {
        float[] fArr = this.f10109d;
        if (fArr != null) {
            int i6 = this.f10115k;
            int i7 = 1 << i3;
            if ((i6 & i7) != 0) {
                fArr[i3] = 0.0f;
                this.f10110e[i3] = 0.0f;
                this.f[i3] = 0.0f;
                this.f10111g[i3] = 0.0f;
                this.f10112h[i3] = 0;
                this.f10113i[i3] = 0;
                this.f10114j[i3] = 0;
                this.f10115k = (~i7) & i6;
            }
        }
    }

    public final int f(int i3, int i6, int i7) {
        if (i3 == 0) {
            return 0;
        }
        int width = this.f10125v.getWidth();
        float f = width / 2;
        float fSin = (((float) Math.sin((Math.min(1.0f, Math.abs(i3) / width) - 0.5f) * 0.47123894f)) * f) + f;
        int iAbs = Math.abs(i6);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i3) / i7) + 1.0f) * 256.0f), 600);
    }

    public final boolean g() {
        if (this.f10106a == 2) {
            OverScroller overScroller = this.f10121r;
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f10123t.getLeft();
            int top = currY - this.f10123t.getTop();
            if (left != 0) {
                View view = this.f10123t;
                WeakHashMap weakHashMap = a1.f9068a;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = this.f10123t;
                WeakHashMap weakHashMap2 = a1.f9068a;
                view2.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.f10122s.L(this.f10123t, currX, currY);
            }
            if (zComputeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                this.f10125v.post(this.f10126w);
            }
        }
        return this.f10106a == 2;
    }

    public final View h(int i3, int i6) {
        ViewGroup viewGroup = this.f10125v;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f10122s.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i3 >= childAt.getLeft() && i3 < childAt.getRight() && i6 >= childAt.getTop() && i6 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean i(int i3, int i6, int i7, int i8) {
        float f;
        float f3;
        float f7;
        float f8;
        int left = this.f10123t.getLeft();
        int top = this.f10123t.getTop();
        int i9 = i3 - left;
        int i10 = i6 - top;
        OverScroller overScroller = this.f10121r;
        if (i9 == 0 && i10 == 0) {
            overScroller.abortAnimation();
            p(0);
            return false;
        }
        View view = this.f10123t;
        int i11 = (int) this.f10117n;
        int i12 = (int) this.m;
        int iAbs = Math.abs(i7);
        if (iAbs < i11) {
            i7 = 0;
        } else if (iAbs > i12) {
            i7 = i7 > 0 ? i12 : -i12;
        }
        int i13 = (int) this.f10117n;
        int iAbs2 = Math.abs(i8);
        if (iAbs2 < i13) {
            i8 = 0;
        } else if (iAbs2 > i12) {
            i8 = i8 > 0 ? i12 : -i12;
        }
        int iAbs3 = Math.abs(i9);
        int iAbs4 = Math.abs(i10);
        int iAbs5 = Math.abs(i7);
        int iAbs6 = Math.abs(i8);
        int i14 = iAbs5 + iAbs6;
        int i15 = iAbs3 + iAbs4;
        if (i7 != 0) {
            f = iAbs5;
            f3 = i14;
        } else {
            f = iAbs3;
            f3 = i15;
        }
        float f9 = f / f3;
        if (i8 != 0) {
            f7 = iAbs6;
            f8 = i14;
        } else {
            f7 = iAbs4;
            f8 = i15;
        }
        float f10 = f7 / f8;
        m2.a aVar = this.f10122s;
        overScroller.startScroll(left, top, i9, i10, (int) ((f(i10, i8, aVar.z()) * f10) + (f(i9, i7, aVar.y(view)) * f9)));
        p(2);
        return true;
    }

    public final boolean j(int i3) {
        if ((this.f10115k & (1 << i3)) != 0) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i3 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    public final void k(MotionEvent motionEvent) {
        int i3;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f10116l == null) {
            this.f10116l = VelocityTracker.obtain();
        }
        this.f10116l.addMovement(motionEvent);
        m2.a aVar = this.f10122s;
        int i6 = 0;
        if (actionMasked == 0) {
            float x6 = motionEvent.getX();
            float y6 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewH = h((int) x6, (int) y6);
            n(x6, y6, pointerId);
            t(viewH, pointerId);
            if ((this.f10112h[pointerId] & this.f10120q) != 0) {
                aVar.G();
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f10106a == 1) {
                l();
            }
            a();
            return;
        }
        if (actionMasked == 2) {
            if (this.f10106a != 1) {
                int pointerCount = motionEvent.getPointerCount();
                while (i6 < pointerCount) {
                    int pointerId2 = motionEvent.getPointerId(i6);
                    if (j(pointerId2)) {
                        float x7 = motionEvent.getX(i6);
                        float y7 = motionEvent.getY(i6);
                        float f = x7 - this.f10109d[pointerId2];
                        float f3 = y7 - this.f10110e[pointerId2];
                        m(f, f3, pointerId2);
                        if (this.f10106a != 1) {
                            View viewH2 = h((int) x7, (int) y7);
                            if (d(viewH2, f, f3) && t(viewH2, pointerId2)) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    i6++;
                }
                o(motionEvent);
                return;
            }
            if (j(this.f10108c)) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f10108c);
                float x8 = motionEvent.getX(iFindPointerIndex);
                float y8 = motionEvent.getY(iFindPointerIndex);
                float[] fArr = this.f;
                int i7 = this.f10108c;
                int i8 = (int) (x8 - fArr[i7]);
                int i9 = (int) (y8 - this.f10111g[i7]);
                int left = this.f10123t.getLeft() + i8;
                int top = this.f10123t.getTop() + i9;
                int left2 = this.f10123t.getLeft();
                int top2 = this.f10123t.getTop();
                if (i8 != 0) {
                    left = aVar.e(this.f10123t, left);
                    WeakHashMap weakHashMap = a1.f9068a;
                    this.f10123t.offsetLeftAndRight(left - left2);
                }
                if (i9 != 0) {
                    top = aVar.f(this.f10123t, top);
                    WeakHashMap weakHashMap2 = a1.f9068a;
                    this.f10123t.offsetTopAndBottom(top - top2);
                }
                if (i8 != 0 || i9 != 0) {
                    aVar.L(this.f10123t, left, top);
                }
                o(motionEvent);
                return;
            }
            return;
        }
        if (actionMasked == 3) {
            if (this.f10106a == 1) {
                this.f10124u = true;
                aVar.M(this.f10123t, 0.0f, 0.0f);
                this.f10124u = false;
                if (this.f10106a == 1) {
                    p(0);
                }
            }
            a();
            return;
        }
        if (actionMasked != 5) {
            if (actionMasked != 6) {
                return;
            }
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            if (this.f10106a == 1 && pointerId3 == this.f10108c) {
                int pointerCount2 = motionEvent.getPointerCount();
                while (true) {
                    if (i6 >= pointerCount2) {
                        i3 = -1;
                        break;
                    }
                    int pointerId4 = motionEvent.getPointerId(i6);
                    if (pointerId4 != this.f10108c) {
                        View viewH3 = h((int) motionEvent.getX(i6), (int) motionEvent.getY(i6));
                        View view = this.f10123t;
                        if (viewH3 == view && t(view, pointerId4)) {
                            i3 = this.f10108c;
                            break;
                        }
                    }
                    i6++;
                }
                if (i3 == -1) {
                    l();
                }
            }
            e(pointerId3);
            return;
        }
        int pointerId5 = motionEvent.getPointerId(actionIndex);
        float x9 = motionEvent.getX(actionIndex);
        float y9 = motionEvent.getY(actionIndex);
        n(x9, y9, pointerId5);
        if (this.f10106a == 0) {
            t(h((int) x9, (int) y9), pointerId5);
            if ((this.f10112h[pointerId5] & this.f10120q) != 0) {
                aVar.G();
                return;
            }
            return;
        }
        int i10 = (int) x9;
        int i11 = (int) y9;
        View view2 = this.f10123t;
        if (view2 != null && i10 >= view2.getLeft() && i10 < view2.getRight() && i11 >= view2.getTop() && i11 < view2.getBottom()) {
            i6 = 1;
        }
        if (i6 != 0) {
            t(this.f10123t, pointerId5);
        }
    }

    public final void l() {
        VelocityTracker velocityTracker = this.f10116l;
        float f = this.m;
        velocityTracker.computeCurrentVelocity(LicenseUtil.VALIDATE_LINE, f);
        float xVelocity = this.f10116l.getXVelocity(this.f10108c);
        float f3 = this.f10117n;
        float fAbs = Math.abs(xVelocity);
        if (fAbs < f3) {
            xVelocity = 0.0f;
        } else if (fAbs > f) {
            xVelocity = xVelocity > 0.0f ? f : -f;
        }
        float yVelocity = this.f10116l.getYVelocity(this.f10108c);
        float f7 = this.f10117n;
        float fAbs2 = Math.abs(yVelocity);
        if (fAbs2 < f7) {
            f = 0.0f;
        } else if (fAbs2 <= f) {
            f = yVelocity;
        } else if (yVelocity <= 0.0f) {
            f = -f;
        }
        this.f10124u = true;
        this.f10122s.M(this.f10123t, xVelocity, f);
        this.f10124u = false;
        if (this.f10106a == 1) {
            p(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [m2.a] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void m(float f, float f3, int i3) {
        boolean zC = c(f, f3, i3, 1);
        ?? r3 = zC;
        if (c(f3, f, i3, 4)) {
            r3 = (zC ? 1 : 0) | 4;
        }
        ?? r4 = r3;
        if (c(f, f3, i3, 2)) {
            r4 = (r3 == true ? 1 : 0) | 2;
        }
        ?? r6 = r4;
        if (c(f3, f, i3, 8)) {
            r6 = (r4 == true ? 1 : 0) | 8;
        }
        if (r6 != 0) {
            int[] iArr = this.f10113i;
            iArr[i3] = (iArr[i3] | r6) == true ? 1 : 0;
            this.f10122s.F(r6, i3);
        }
    }

    public final void n(float f, float f3, int i3) {
        float[] fArr = this.f10109d;
        if (fArr == null || fArr.length <= i3) {
            int i6 = i3 + 1;
            float[] fArr2 = new float[i6];
            float[] fArr3 = new float[i6];
            float[] fArr4 = new float[i6];
            float[] fArr5 = new float[i6];
            int[] iArr = new int[i6];
            int[] iArr2 = new int[i6];
            int[] iArr3 = new int[i6];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f10110e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f10111g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f10112h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f10113i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f10114j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f10109d = fArr2;
            this.f10110e = fArr3;
            this.f = fArr4;
            this.f10111g = fArr5;
            this.f10112h = iArr;
            this.f10113i = iArr2;
            this.f10114j = iArr3;
        }
        float[] fArr9 = this.f10109d;
        this.f[i3] = f;
        fArr9[i3] = f;
        float[] fArr10 = this.f10110e;
        this.f10111g[i3] = f3;
        fArr10[i3] = f3;
        int[] iArr7 = this.f10112h;
        int i7 = (int) f;
        int i8 = (int) f3;
        ViewGroup viewGroup = this.f10125v;
        int i9 = i7 < viewGroup.getLeft() + this.f10118o ? 1 : 0;
        if (i8 < viewGroup.getTop() + this.f10118o) {
            i9 |= 4;
        }
        if (i7 > viewGroup.getRight() - this.f10118o) {
            i9 |= 2;
        }
        if (i8 > viewGroup.getBottom() - this.f10118o) {
            i9 |= 8;
        }
        iArr7[i3] = i9;
        this.f10115k |= 1 << i3;
    }

    public final void o(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i3 = 0; i3 < pointerCount; i3++) {
            int pointerId = motionEvent.getPointerId(i3);
            if (j(pointerId)) {
                float x6 = motionEvent.getX(i3);
                float y6 = motionEvent.getY(i3);
                this.f[pointerId] = x6;
                this.f10111g[pointerId] = y6;
            }
        }
    }

    public final void p(int i3) {
        this.f10125v.removeCallbacks(this.f10126w);
        if (this.f10106a != i3) {
            this.f10106a = i3;
            this.f10122s.K(i3);
            if (this.f10106a == 0) {
                this.f10123t = null;
            }
        }
    }

    public final boolean q(int i3, int i6) {
        if (this.f10124u) {
            return i(i3, i6, (int) this.f10116l.getXVelocity(this.f10108c), (int) this.f10116l.getYVelocity(this.f10108c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f5  */
    public final boolean r(MotionEvent motionEvent) {
        View viewH;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f10116l == null) {
            this.f10116l = VelocityTracker.obtain();
        }
        this.f10116l.addMovement(motionEvent);
        m2.a aVar = this.f10122s;
        if (actionMasked == 0) {
            float x6 = motionEvent.getX();
            float y6 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            n(x6, y6, pointerId);
            View viewH2 = h((int) x6, (int) y6);
            if (viewH2 == this.f10123t && this.f10106a == 2) {
                t(viewH2, pointerId);
            }
            if ((this.f10112h[pointerId] & this.f10120q) != 0) {
                aVar.G();
            }
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                a();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x7 = motionEvent.getX(actionIndex);
                float y7 = motionEvent.getY(actionIndex);
                n(x7, y7, pointerId2);
                int i3 = this.f10106a;
                if (i3 == 0) {
                    if ((this.f10112h[pointerId2] & this.f10120q) != 0) {
                        aVar.G();
                    }
                } else if (i3 == 2 && (viewH = h((int) x7, (int) y7)) == this.f10123t) {
                    t(viewH, pointerId2);
                }
            } else if (actionMasked == 6) {
                e(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.f10109d != null && this.f10110e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i6 = 0; i6 < pointerCount; i6++) {
                int pointerId3 = motionEvent.getPointerId(i6);
                if (j(pointerId3)) {
                    float x8 = motionEvent.getX(i6);
                    float y8 = motionEvent.getY(i6);
                    float f = x8 - this.f10109d[pointerId3];
                    float f3 = y8 - this.f10110e[pointerId3];
                    View viewH3 = h((int) x8, (int) y8);
                    boolean z4 = viewH3 != null && d(viewH3, f, f3);
                    if (!z4) {
                        m(f, f3, pointerId3);
                        if (this.f10106a != 1) {
                            break;
                        }
                    } else {
                        int left = viewH3.getLeft();
                        int iE = aVar.e(viewH3, ((int) f) + left);
                        int top = viewH3.getTop();
                        int iF = aVar.f(viewH3, ((int) f3) + top);
                        int iY = aVar.y(viewH3);
                        int iZ = aVar.z();
                        if ((iY == 0 || (iY > 0 && iE == left)) && (iZ == 0 || (iZ > 0 && iF == top))) {
                            break;
                        }
                        m(f, f3, pointerId3);
                        if (this.f10106a != 1 || (z4 && t(viewH3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            o(motionEvent);
        }
        return this.f10106a == 1;
    }

    public final boolean s(View view, int i3, int i6) {
        this.f10123t = view;
        this.f10108c = -1;
        boolean zI = i(i3, i6, 0, 0);
        if (!zI && this.f10106a == 0 && this.f10123t != null) {
            this.f10123t = null;
        }
        return zI;
    }

    public final boolean t(View view, int i3) {
        if (view == this.f10123t && this.f10108c == i3) {
            return true;
        }
        if (view == null || !this.f10122s.Q(view, i3)) {
            return false;
        }
        this.f10108c = i3;
        b(view, i3);
        return true;
    }
}
