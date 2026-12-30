package androidx.core.widget;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.u1;

/* JADX INFO: loaded from: classes.dex */
public final class h implements View.OnTouchListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f1504r = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f1505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AccelerateInterpolator f1506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u1 f1507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a3.l f1508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f1509e;
    public final float[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1510g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1511h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f1512i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f1513j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float[] f1514k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1515l;
    public boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1516n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1517o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1518p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final u1 f1519q;

    public h(u1 u1Var) {
        a aVar = new a();
        aVar.f1498e = Long.MIN_VALUE;
        aVar.f1499g = -1L;
        aVar.f = 0L;
        this.f1505a = aVar;
        this.f1506b = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f1509e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f1512i = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f1513j = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f1514k = fArr5;
        this.f1507c = u1Var;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f3 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr5[0] = f3;
        fArr5[1] = f3;
        float f7 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f7;
        fArr4[1] = f7;
        this.f1510g = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f1511h = f1504r;
        aVar.f1494a = 500;
        aVar.f1495b = 500;
        this.f1519q = u1Var;
    }

    public static float b(float f, float f3, float f7) {
        if (f > f7) {
            return f7;
        }
        return f < f3 ? f3 : f;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    public final float a(int i3, float f, float f3, float f7) {
        float fB;
        float interpolation;
        float fB2 = b(this.f1509e[i3] * f3, 0.0f, this.f[i3]);
        float fC = c(f3 - f, fB2) - c(f, fB2);
        AccelerateInterpolator accelerateInterpolator = this.f1506b;
        if (fC >= 0.0f) {
            if (fC > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fC);
            } else {
                fB = 0.0f;
            }
            if (fB == 0.0f) {
                return 0.0f;
            }
            float f8 = this.f1512i[i3];
            float f9 = this.f1513j[i3];
            float f10 = this.f1514k[i3];
            float f11 = f8 * f7;
            return fB > 0.0f ? b(fB * f11, f9, f10) : -b((-fB) * f11, f9, f10);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fC);
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB == 0.0f) {
            return 0.0f;
        }
        float f12 = this.f1512i[i3];
        float f13 = this.f1513j[i3];
        float f14 = this.f1514k[i3];
        float f15 = f12 * f7;
        if (fB > 0.0f) {
        }
    }

    public final float c(float f, float f3) {
        if (f3 != 0.0f) {
            int i3 = this.f1510g;
            if (i3 == 0 || i3 == 1) {
                if (f < f3) {
                    if (f >= 0.0f) {
                        return 1.0f - (f / f3);
                    }
                    if (this.f1517o && i3 == 1) {
                        return 1.0f;
                    }
                }
            } else if (i3 == 2 && f < 0.0f) {
                return f / (-f3);
            }
        }
        return 0.0f;
    }

    public final void d() {
        int i3 = 0;
        if (this.m) {
            this.f1517o = false;
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        a aVar = this.f1505a;
        int i6 = (int) (jCurrentAnimationTimeMillis - aVar.f1498e);
        int i7 = aVar.f1495b;
        if (i6 > i7) {
            i3 = i7;
        } else if (i6 >= 0) {
            i3 = i6;
        }
        aVar.f1501i = i3;
        aVar.f1500h = aVar.a(jCurrentAnimationTimeMillis);
        aVar.f1499g = jCurrentAnimationTimeMillis;
    }

    public final boolean e() {
        u1 u1Var;
        int count;
        a aVar = this.f1505a;
        float f = aVar.f1497d;
        int iAbs = (int) (f / Math.abs(f));
        Math.abs(aVar.f1496c);
        if (iAbs != 0 && (count = (u1Var = this.f1519q).getCount()) != 0) {
            int childCount = u1Var.getChildCount();
            int firstVisiblePosition = u1Var.getFirstVisiblePosition();
            int i3 = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && u1Var.getChildAt(0).getTop() >= 0)) : !(i3 >= count && u1Var.getChildAt(childCount - 1).getBottom() <= u1Var.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0014, code lost:
    
        if (r0 != 3) goto L30;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            r7 = this;
            boolean r0 = r7.f1518p
            r1 = 0
            if (r0 != 0) goto L7
            goto L7d
        L7:
            int r0 = r9.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            r3 = 2
            if (r0 == r3) goto L1f
            r8 = 3
            if (r0 == r8) goto L17
            goto L7d
        L17:
            r7.d()
            return r1
        L1b:
            r7.f1516n = r2
            r7.f1515l = r1
        L1f:
            float r0 = r9.getX()
            int r3 = r8.getWidth()
            float r3 = (float) r3
            androidx.appcompat.widget.u1 r4 = r7.f1507c
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r0 = r7.a(r1, r0, r3, r5)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r8 = r7.a(r2, r9, r8, r3)
            androidx.core.widget.a r9 = r7.f1505a
            r9.f1496c = r0
            r9.f1497d = r8
            boolean r8 = r7.f1517o
            if (r8 != 0) goto L7d
            boolean r8 = r7.e()
            if (r8 == 0) goto L7d
            a3.l r8 = r7.f1508d
            if (r8 != 0) goto L61
            a3.l r8 = new a3.l
            r9 = 7
            r8.<init>(r9, r7)
            r7.f1508d = r8
        L61:
            r7.f1517o = r2
            r7.m = r2
            boolean r8 = r7.f1515l
            if (r8 != 0) goto L76
            int r8 = r7.f1511h
            if (r8 <= 0) goto L76
            a3.l r9 = r7.f1508d
            long r5 = (long) r8
            java.util.WeakHashMap r8 = n0.a1.f9068a
            n0.i0.n(r4, r9, r5)
            goto L7b
        L76:
            a3.l r8 = r7.f1508d
            r8.run()
        L7b:
            r7.f1515l = r2
        L7d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.h.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
