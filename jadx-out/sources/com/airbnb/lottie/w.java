package com.airbnb.lottie;

import android.animation.Animator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.airbnb.lottie.model.layer.Layer$LayerType;
import com.airbnb.lottie.model.layer.Layer$MatteType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class w extends Drawable implements Drawable.Callback, Animatable {
    public RectF A;
    public s1.a B;
    public Rect C;
    public Rect D;
    public RectF E;
    public RectF F;
    public Matrix G;
    public Matrix H;
    public boolean I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f3086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d2.d f3087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3090e;
    public LottieDrawable$OnVisibleAction f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f3091g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public v1.a f3092h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f3093i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b2.i f3094j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map f3095k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f3096l;
    public boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3097n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f3098o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public z1.c f3099p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3100q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3101r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3102s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3103t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public RenderMode f3104u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f3105v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Matrix f3106w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Bitmap f3107x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Canvas f3108y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Rect f3109z;

    public w() {
        d2.d dVar = new d2.d();
        dVar.f8326d = 1.0f;
        dVar.f8327e = false;
        dVar.f = 0L;
        dVar.f8328g = 0.0f;
        dVar.f8329h = 0.0f;
        dVar.f8330i = 0;
        dVar.f8331j = -2.1474836E9f;
        dVar.f8332k = 2.1474836E9f;
        dVar.m = false;
        dVar.f8334n = false;
        this.f3087b = dVar;
        this.f3088c = true;
        this.f3089d = false;
        this.f3090e = false;
        this.f = LottieDrawable$OnVisibleAction.f2958a;
        this.f3091g = new ArrayList();
        b4.e eVar = new b4.e(2, this);
        this.f3097n = false;
        this.f3098o = true;
        this.f3100q = 255;
        this.f3104u = RenderMode.f2962a;
        this.f3105v = false;
        this.f3106w = new Matrix();
        this.I = false;
        dVar.addUpdateListener(eVar);
    }

    public static void f(Rect rect, RectF rectF) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    public final void a(final w1.e eVar, final Object obj, final a0.u uVar) {
        z1.c cVar = this.f3099p;
        if (cVar == null) {
            this.f3091g.add(new v() { // from class: com.airbnb.lottie.q
                @Override // com.airbnb.lottie.v
                public final void run() {
                    this.f3071a.a(eVar, obj, uVar);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (eVar == w1.e.f10725c) {
            cVar.g(uVar, obj);
        } else {
            w1.f fVar = eVar.f10727b;
            if (fVar != null) {
                fVar.g(uVar, obj);
            } else {
                ArrayList arrayList = new ArrayList();
                this.f3099p.h(eVar, 0, arrayList, new w1.e(new String[0]));
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((w1.e) arrayList.get(i3)).f10727b.g(uVar, obj);
                }
                zIsEmpty = true ^ arrayList.isEmpty();
            }
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (obj == z.f3137z) {
                s(this.f3087b.d());
            }
        }
    }

    public final boolean b() {
        return this.f3088c || this.f3089d;
    }

    public final void c() {
        j jVar = this.f3086a;
        if (jVar == null) {
            return;
        }
        a0.u uVar = b2.s.f2632a;
        Rect rect = jVar.f2993j;
        List list = Collections.EMPTY_LIST;
        z1.c cVar = new z1.c(this, new z1.e(list, jVar, "__container", -1L, Layer$LayerType.f3029a, -1L, null, list, new x1.d(null, null, null, null, null, null, null, null, null), 0, 0, 0, 0.0f, 0.0f, rect.width(), rect.height(), null, null, list, Layer$MatteType.f3033a, null, false, null, null), jVar.f2992i, jVar);
        this.f3099p = cVar;
        if (this.f3102s) {
            cVar.r(true);
        }
        this.f3099p.H = this.f3098o;
    }

    public final void d() {
        d2.d dVar = this.f3087b;
        if (dVar.m) {
            dVar.cancel();
            if (!isVisible()) {
                this.f = LottieDrawable$OnVisibleAction.f2958a;
            }
        }
        this.f3086a = null;
        this.f3099p = null;
        this.f3092h = null;
        dVar.f8333l = null;
        dVar.f8331j = -2.1474836E9f;
        dVar.f8332k = 2.1474836E9f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.f3090e) {
            try {
                if (this.f3105v) {
                    k(canvas, this.f3099p);
                } else {
                    g(canvas);
                }
            } catch (Throwable unused) {
                d2.c.f8325a.getClass();
            }
        } else if (this.f3105v) {
            k(canvas, this.f3099p);
        } else {
            g(canvas);
        }
        this.I = false;
        u3.f.m();
    }

    public final void e() {
        j jVar = this.f3086a;
        if (jVar == null) {
            return;
        }
        RenderMode renderMode = this.f3104u;
        int i3 = Build.VERSION.SDK_INT;
        boolean z4 = jVar.f2996n;
        int i6 = jVar.f2997o;
        int iOrdinal = renderMode.ordinal();
        boolean z6 = false;
        if (iOrdinal != 1 && (iOrdinal == 2 || ((z4 && i3 < 28) || i6 > 4 || i3 <= 25))) {
            z6 = true;
        }
        this.f3105v = z6;
    }

    public final void g(Canvas canvas) {
        z1.c cVar = this.f3099p;
        j jVar = this.f3086a;
        if (cVar == null || jVar == null) {
            return;
        }
        Matrix matrix = this.f3106w;
        matrix.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            matrix.preScale(bounds.width() / jVar.f2993j.width(), bounds.height() / jVar.f2993j.height());
            matrix.preTranslate(bounds.left, bounds.top);
        }
        cVar.e(canvas, matrix, this.f3100q);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f3100q;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        j jVar = this.f3086a;
        if (jVar == null) {
            return -1;
        }
        return jVar.f2993j.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        j jVar = this.f3086a;
        if (jVar == null) {
            return -1;
        }
        return jVar.f2993j.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final b2.i h() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f3094j == null) {
            b2.i iVar = new b2.i(getCallback());
            this.f3094j = iVar;
            String str = this.f3096l;
            if (str != null) {
                iVar.f = str;
            }
        }
        return this.f3094j;
    }

    public final void i() {
        this.f3091g.clear();
        d2.d dVar = this.f3087b;
        dVar.h(true);
        Iterator it = dVar.f8323c.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorPauseListener) it.next()).onAnimationPause(dVar);
        }
        if (isVisible()) {
            return;
        }
        this.f = LottieDrawable$OnVisibleAction.f2958a;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        if (this.I) {
            return;
        }
        this.I = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        d2.d dVar = this.f3087b;
        if (dVar == null) {
            return false;
        }
        return dVar.m;
    }

    public final void j() {
        if (this.f3099p == null) {
            this.f3091g.add(new t(this, 1));
            return;
        }
        e();
        boolean zB = b();
        LottieDrawable$OnVisibleAction lottieDrawable$OnVisibleAction = LottieDrawable$OnVisibleAction.f2958a;
        d2.d dVar = this.f3087b;
        if (zB || dVar.getRepeatCount() == 0) {
            if (isVisible()) {
                dVar.m = true;
                dVar.b(dVar.g());
                dVar.i((int) (dVar.g() ? dVar.e() : dVar.f()));
                dVar.f = 0L;
                dVar.f8330i = 0;
                if (dVar.m) {
                    dVar.h(false);
                    Choreographer.getInstance().postFrameCallback(dVar);
                }
                this.f = lottieDrawable$OnVisibleAction;
            } else {
                this.f = LottieDrawable$OnVisibleAction.f2959b;
            }
        }
        if (b()) {
            return;
        }
        m((int) (dVar.f8326d < 0.0f ? dVar.f() : dVar.e()));
        dVar.h(true);
        dVar.a(dVar.g());
        if (isVisible()) {
            return;
        }
        this.f = lottieDrawable$OnVisibleAction;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00d5  */
    public final void k(Canvas canvas, z1.c cVar) {
        boolean z4;
        if (this.f3086a == null || cVar == null) {
            return;
        }
        if (this.f3108y == null) {
            this.f3108y = new Canvas();
            this.F = new RectF();
            this.G = new Matrix();
            this.H = new Matrix();
            this.f3109z = new Rect();
            this.A = new RectF();
            this.B = new s1.a();
            this.C = new Rect();
            this.D = new Rect();
            this.E = new RectF();
        }
        canvas.getMatrix(this.G);
        canvas.getClipBounds(this.f3109z);
        Rect rect = this.f3109z;
        this.A.set(rect.left, rect.top, rect.right, rect.bottom);
        this.G.mapRect(this.A);
        f(this.f3109z, this.A);
        if (this.f3098o) {
            this.F.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            cVar.a(this.F, null, false);
        }
        this.G.mapRect(this.F);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        RectF rectF = this.F;
        rectF.set(rectF.left * fWidth, rectF.top * fHeight, rectF.right * fWidth, rectF.bottom * fHeight);
        Drawable.Callback callback = getCallback();
        if (callback instanceof View) {
            ViewParent parent = ((View) callback).getParent();
            if (parent instanceof ViewGroup) {
                z4 = !((ViewGroup) parent).getClipChildren();
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        if (!z4) {
            RectF rectF2 = this.F;
            Rect rect2 = this.f3109z;
            rectF2.intersect(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        int iCeil = (int) Math.ceil(this.F.width());
        int iCeil2 = (int) Math.ceil(this.F.height());
        if (iCeil == 0 || iCeil2 == 0) {
            return;
        }
        Bitmap bitmap = this.f3107x;
        if (bitmap == null || bitmap.getWidth() < iCeil || this.f3107x.getHeight() < iCeil2) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
            this.f3107x = bitmapCreateBitmap;
            this.f3108y.setBitmap(bitmapCreateBitmap);
            this.I = true;
        } else if (this.f3107x.getWidth() > iCeil || this.f3107x.getHeight() > iCeil2) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.f3107x, 0, 0, iCeil, iCeil2);
            this.f3107x = bitmapCreateBitmap2;
            this.f3108y.setBitmap(bitmapCreateBitmap2);
            this.I = true;
        }
        if (this.I) {
            Matrix matrix = this.G;
            Matrix matrix2 = this.f3106w;
            matrix2.set(matrix);
            matrix2.preScale(fWidth, fHeight);
            RectF rectF3 = this.F;
            matrix2.postTranslate(-rectF3.left, -rectF3.top);
            this.f3107x.eraseColor(0);
            cVar.e(this.f3108y, matrix2, this.f3100q);
            this.G.invert(this.H);
            this.H.mapRect(this.E, this.F);
            f(this.D, this.E);
        }
        this.C.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.f3107x, this.C, this.D, this.B);
    }

    public final void l() {
        if (this.f3099p == null) {
            this.f3091g.add(new t(this, 0));
            return;
        }
        e();
        boolean zB = b();
        LottieDrawable$OnVisibleAction lottieDrawable$OnVisibleAction = LottieDrawable$OnVisibleAction.f2958a;
        d2.d dVar = this.f3087b;
        if (zB || dVar.getRepeatCount() == 0) {
            if (isVisible()) {
                dVar.m = true;
                dVar.h(false);
                Choreographer.getInstance().postFrameCallback(dVar);
                dVar.f = 0L;
                if (dVar.g() && dVar.f8329h == dVar.f()) {
                    dVar.i(dVar.e());
                } else if (!dVar.g() && dVar.f8329h == dVar.e()) {
                    dVar.i(dVar.f());
                }
                Iterator it = dVar.f8323c.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorPauseListener) it.next()).onAnimationResume(dVar);
                }
                this.f = lottieDrawable$OnVisibleAction;
            } else {
                this.f = LottieDrawable$OnVisibleAction.f2960c;
            }
        }
        if (b()) {
            return;
        }
        m((int) (dVar.f8326d < 0.0f ? dVar.f() : dVar.e()));
        dVar.h(true);
        dVar.a(dVar.g());
        if (isVisible()) {
            return;
        }
        this.f = lottieDrawable$OnVisibleAction;
    }

    public final void m(int i3) {
        if (this.f3086a != null) {
            this.f3087b.i(i3);
        } else {
            this.f3091g.add(new u(this, i3, 0));
        }
    }

    public final void n(int i3) {
        if (this.f3086a == null) {
            this.f3091g.add(new u(this, i3, 1));
        } else {
            d2.d dVar = this.f3087b;
            dVar.j(dVar.f8331j, i3 + 0.99f);
        }
    }

    public final void o(String str) {
        j jVar = this.f3086a;
        if (jVar == null) {
            this.f3091g.add(new p(this, str, 1));
        } else {
            w1.h hVarC = jVar.c(str);
            if (hVarC == null) {
                throw new IllegalArgumentException(a3.n.i("Cannot find marker with name ", str, "."));
            }
            n((int) (hVarC.f10731b + hVarC.f10732c));
        }
    }

    public final void p(String str) {
        j jVar = this.f3086a;
        ArrayList arrayList = this.f3091g;
        if (jVar == null) {
            arrayList.add(new p(this, str, 0));
            return;
        }
        w1.h hVarC = jVar.c(str);
        if (hVarC == null) {
            throw new IllegalArgumentException(a3.n.i("Cannot find marker with name ", str, "."));
        }
        int i3 = (int) hVarC.f10731b;
        int i6 = ((int) hVarC.f10732c) + i3;
        if (this.f3086a == null) {
            arrayList.add(new s(this, i3, i6));
        } else {
            this.f3087b.j(i3, i6 + 0.99f);
        }
    }

    public final void q(int i3) {
        if (this.f3086a == null) {
            this.f3091g.add(new u(this, i3, 2));
        } else {
            d2.d dVar = this.f3087b;
            dVar.j(i3, (int) dVar.f8332k);
        }
    }

    public final void r(String str) {
        j jVar = this.f3086a;
        if (jVar == null) {
            this.f3091g.add(new p(this, str, 2));
        } else {
            w1.h hVarC = jVar.c(str);
            if (hVarC == null) {
                throw new IllegalArgumentException(a3.n.i("Cannot find marker with name ", str, "."));
            }
            q((int) hVarC.f10731b);
        }
    }

    public final void s(float f) {
        j jVar = this.f3086a;
        if (jVar == null) {
            this.f3091g.add(new r(this, f, 2));
        } else {
            this.f3087b.i(d2.f.d(jVar.f2994k, jVar.f2995l, f));
            u3.f.m();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        this.f3100q = i3;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        d2.c.b("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z4, boolean z6) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z4, z6);
        LottieDrawable$OnVisibleAction lottieDrawable$OnVisibleAction = LottieDrawable$OnVisibleAction.f2960c;
        if (z4) {
            LottieDrawable$OnVisibleAction lottieDrawable$OnVisibleAction2 = this.f;
            if (lottieDrawable$OnVisibleAction2 == LottieDrawable$OnVisibleAction.f2959b) {
                j();
                return visible;
            }
            if (lottieDrawable$OnVisibleAction2 == lottieDrawable$OnVisibleAction) {
                l();
                return visible;
            }
        } else {
            if (this.f3087b.m) {
                i();
                this.f = lottieDrawable$OnVisibleAction;
                return visible;
            }
            if (zIsVisible) {
                this.f = LottieDrawable$OnVisibleAction.f2958a;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        j();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f3091g.clear();
        d2.d dVar = this.f3087b;
        dVar.h(true);
        dVar.a(dVar.g());
        if (isVisible()) {
            return;
        }
        this.f = LottieDrawable$OnVisibleAction.f2958a;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }
}
