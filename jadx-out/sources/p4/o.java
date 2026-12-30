package p4;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.appcompat.app.u0;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.v;
import com.yscoco.kanha.R;
import java.util.ArrayList;
import y4.a0;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {
    public static final a1.a C = a4.a.f174c;
    public static final int D = R.attr.motionDurationLong2;
    public static final int E = R.attr.motionEasingEmphasizedInterpolator;
    public static final int F = R.attr.motionDurationMedium1;
    public static final int G = R.attr.motionEasingEmphasizedAccelerateInterpolator;
    public static final int[] H = {android.R.attr.state_pressed, android.R.attr.state_enabled};
    public static final int[] I = {android.R.attr.state_hovered, android.R.attr.state_focused, android.R.attr.state_enabled};
    public static final int[] J = {android.R.attr.state_focused, android.R.attr.state_enabled};
    public static final int[] K = {android.R.attr.state_hovered, android.R.attr.state_enabled};
    public static final int[] L = {android.R.attr.state_enabled};
    public static final int[] M = new int[0];
    public k B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public y4.p f9854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y4.j f9855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f9856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f9857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LayerDrawable f9858e;
    public boolean f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9860h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9861i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f9862j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9863k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Animator f9864l;
    public a4.f m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a4.f f9865n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f9866o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f9868q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ArrayList f9870s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ArrayList f9871t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList f9872u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final FloatingActionButton f9873v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final a2.c f9874w;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9859g = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f9867p = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f9869r = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Rect f9875x = new Rect();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RectF f9876y = new RectF();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final RectF f9877z = new RectF();
    public final Matrix A = new Matrix();

    public o(FloatingActionButton floatingActionButton, a2.c cVar) {
        this.f9873v = floatingActionButton;
        this.f9874w = cVar;
        u0 u0Var = new u0(9);
        q qVar = (q) this;
        u0Var.k(H, d(new m(qVar, 1)));
        u0Var.k(I, d(new m(qVar, 0)));
        u0Var.k(J, d(new m(qVar, 0)));
        u0Var.k(K, d(new m(qVar, 0)));
        u0Var.k(L, d(new m(qVar, 2)));
        u0Var.k(M, d(new l(qVar)));
        this.f9866o = floatingActionButton.getRotation();
    }

    public static ValueAnimator d(n nVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(C);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(nVar);
        valueAnimator.addUpdateListener(nVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public final void a(float f, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f9873v.getDrawable();
        if (drawable == null || this.f9868q == 0) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        RectF rectF = this.f9876y;
        rectF.set(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
        float f3 = this.f9868q;
        RectF rectF2 = this.f9877z;
        rectF2.set(0.0f, 0.0f, f3, f3);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        float f7 = this.f9868q / 2.0f;
        matrix.postScale(f, f, f7, f7);
    }

    public final AnimatorSet b(a4.f fVar, float f, float f3, float f7) {
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float[] fArr = {f};
        FloatingActionButton floatingActionButton = this.f9873v;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) property, fArr);
        fVar.f("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_X, f3);
        fVar.f("scale").a(objectAnimatorOfFloat2);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 == 26) {
            v vVar = new v();
            vVar.f4550b = new FloatEvaluator();
            objectAnimatorOfFloat2.setEvaluator(vVar);
        }
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_Y, f3);
        fVar.f("scale").a(objectAnimatorOfFloat3);
        if (i3 == 26) {
            v vVar2 = new v();
            vVar2.f4550b = new FloatEvaluator();
            objectAnimatorOfFloat3.setEvaluator(vVar2);
        }
        arrayList.add(objectAnimatorOfFloat3);
        Matrix matrix = this.A;
        a(f7, matrix);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(floatingActionButton, new a4.e(), new i(this), new Matrix(matrix));
        fVar.f("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        no.nordicsemi.android.support.v18.scanner.b.Q(animatorSet, arrayList);
        return animatorSet;
    }

    public final AnimatorSet c(float f, float f3, float f7, int i3, int i6) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        FloatingActionButton floatingActionButton = this.f9873v;
        valueAnimatorOfFloat.addUpdateListener(new j(this, floatingActionButton.getAlpha(), f, floatingActionButton.getScaleX(), f3, floatingActionButton.getScaleY(), this.f9867p, f7, new Matrix(this.A)));
        arrayList.add(valueAnimatorOfFloat);
        no.nordicsemi.android.support.v18.scanner.b.Q(animatorSet, arrayList);
        animatorSet.setDuration(no.nordicsemi.android.support.v18.scanner.b.f0(floatingActionButton.getContext(), i3, floatingActionButton.getContext().getResources().getInteger(R.integer.material_motion_duration_long_1)));
        animatorSet.setInterpolator(no.nordicsemi.android.support.v18.scanner.b.g0(floatingActionButton.getContext(), i6, a4.a.f173b));
        return animatorSet;
    }

    public abstract float e();

    public void f(Rect rect) {
        int sizeDimension = this.f ? (this.f9863k - this.f9873v.getSizeDimension()) / 2 : 0;
        float fE = this.f9859g ? e() + this.f9862j : 0.0f;
        int iMax = Math.max(sizeDimension, (int) Math.ceil(fE));
        int iMax2 = Math.max(sizeDimension, (int) Math.ceil(fE * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    public abstract void g(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i3);

    public abstract void h();

    public abstract void i();

    public abstract void j(int[] iArr);

    public abstract void k(float f, float f3, float f7);

    public final void l() {
        ArrayList arrayList = this.f9872u;
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                g gVar = (g) obj;
                a2.c cVar = gVar.f9829a;
                FloatingActionButton floatingActionButton = gVar.f9830b;
                cVar.getClass();
                BottomAppBar bottomAppBar = (BottomAppBar) cVar.f68b;
                bottomAppBar.V.n((floatingActionButton.getVisibility() == 0 && bottomAppBar.f4027e0 == 1) ? floatingActionButton.getScaleY() : 0.0f);
            }
        }
    }

    public final void m() {
        ArrayList arrayList = this.f9872u;
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                g gVar = (g) obj;
                a2.c cVar = gVar.f9829a;
                FloatingActionButton floatingActionButton = gVar.f9830b;
                cVar.getClass();
                BottomAppBar bottomAppBar = (BottomAppBar) cVar.f68b;
                int i6 = bottomAppBar.f4027e0;
                y4.j jVar = bottomAppBar.V;
                if (i6 == 1) {
                    float translationX = floatingActionButton.getTranslationX();
                    if (bottomAppBar.getTopEdgeTreatment().f4066g != translationX) {
                        bottomAppBar.getTopEdgeTreatment().f4066g = translationX;
                        jVar.invalidateSelf();
                    }
                    float fMax = Math.max(0.0f, -floatingActionButton.getTranslationY());
                    if (bottomAppBar.getTopEdgeTreatment().f != fMax) {
                        bottomAppBar.getTopEdgeTreatment().v(fMax);
                        jVar.invalidateSelf();
                    }
                    jVar.n(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
                }
            }
        }
    }

    public void n(ColorStateList colorStateList) {
        Drawable drawable = this.f9856c;
        if (drawable != null) {
            f0.b.h(drawable, w4.a.c(colorStateList));
        }
    }

    public final void o(y4.p pVar) {
        this.f9854a = pVar;
        y4.j jVar = this.f9855b;
        if (jVar != null) {
            jVar.setShapeAppearanceModel(pVar);
        }
        Object obj = this.f9856c;
        if (obj instanceof a0) {
            ((a0) obj).setShapeAppearanceModel(pVar);
        }
        b bVar = this.f9857d;
        if (bVar != null) {
            bVar.f9821o = pVar;
            bVar.invalidateSelf();
        }
    }

    public abstract boolean p();

    public abstract void q();

    public final void r() {
        Rect rect = this.f9875x;
        f(rect);
        no.nordicsemi.android.support.v18.scanner.b.h(this.f9858e, "Didn't initialize content background");
        boolean zP = p();
        a2.c cVar = this.f9874w;
        if (zP) {
            super/*android.view.View*/.setBackgroundDrawable(new InsetDrawable((Drawable) this.f9858e, rect.left, rect.top, rect.right, rect.bottom));
        } else {
            LayerDrawable layerDrawable = this.f9858e;
            if (layerDrawable != null) {
                super/*android.view.View*/.setBackgroundDrawable(layerDrawable);
            } else {
                cVar.getClass();
            }
        }
        int i3 = rect.left;
        int i6 = rect.top;
        int i7 = rect.right;
        int i8 = rect.bottom;
        FloatingActionButton floatingActionButton = (FloatingActionButton) cVar.f68b;
        floatingActionButton.f4394l.set(i3, i6, i7, i8);
        int i9 = floatingActionButton.f4391i;
        floatingActionButton.setPadding(i3 + i9, i6 + i9, i7 + i9, i8 + i9);
    }
}
