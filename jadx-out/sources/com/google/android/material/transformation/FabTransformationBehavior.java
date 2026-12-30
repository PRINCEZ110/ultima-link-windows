package com.google.android.material.transformation;

import a0.u;
import a4.a;
import a4.b;
import a4.d;
import a4.f;
import a4.g;
import a4.h;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.yscoco.kanha.R;
import f5.c;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n0.a1;
import n0.l0;
import n0.o0;
import p.k;
import y.e;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f5078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f5079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f5080e;
    public final int[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f5081g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f5082h;

    public FabTransformationBehavior() {
        this.f5078c = new Rect();
        this.f5079d = new RectF();
        this.f5080e = new RectF();
        this.f = new int[2];
    }

    public static Pair u(float f, float f3, boolean z4, u uVar) {
        g gVarF;
        g gVarF2;
        if (f == 0.0f || f3 == 0.0f) {
            gVarF = ((f) uVar.f38b).f("translationXLinear");
            gVarF2 = ((f) uVar.f38b).f("translationYLinear");
        } else if ((!z4 || f3 >= 0.0f) && (z4 || f3 <= 0.0f)) {
            gVarF = ((f) uVar.f38b).f("translationXCurveDownwards");
            gVarF2 = ((f) uVar.f38b).f("translationYCurveDownwards");
        } else {
            gVarF = ((f) uVar.f38b).f("translationXCurveUpwards");
            gVarF2 = ((f) uVar.f38b).f("translationYCurveUpwards");
        }
        return new Pair(gVarF, gVarF2);
    }

    public static float x(u uVar, g gVar, float f) {
        long j2 = gVar.f184a;
        long j5 = gVar.f185b;
        g gVarF = ((f) uVar.f38b).f("expansion");
        return a.a(f, 0.0f, gVar.b().getInterpolation((((gVarF.f184a + gVarF.f185b) + 17) - j2) / j5));
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, y.b
    public final boolean b(View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    @Override // y.b
    public final void c(e eVar) {
        if (eVar.f10792h == 0) {
            eVar.f10792h = 80;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0152  */
    /* JADX WARN: Code duplicated, block: B:99:0x0364  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    public final AnimatorSet t(View view, View view2, boolean z4, boolean z6) {
        ObjectAnimator objectAnimatorOfFloat;
        int i3;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3;
        ArrayList arrayList;
        AnimatorSet animatorSet;
        int i6;
        ObjectAnimator objectAnimatorOfFloat4;
        ObjectAnimator objectAnimatorOfInt;
        ObjectAnimator objectAnimatorOfInt2;
        u uVarZ = z(view2.getContext(), z4);
        if (z4) {
            this.f5081g = view.getTranslationX();
            this.f5082h = view.getTranslationY();
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        WeakHashMap weakHashMap = a1.f9068a;
        float fI = o0.i(view2) - o0.i(view);
        if (z4) {
            if (!z6) {
                view2.setTranslationZ(-fI);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -fI);
        }
        ((f) uVarZ.f38b).f("elevation").a(objectAnimatorOfFloat);
        arrayList2.add(objectAnimatorOfFloat);
        float fV = v(view, view2, (h) uVarZ.f39c);
        float fW = w(view, view2, (h) uVarZ.f39c);
        Pair pairU = u(fV, fW, z4, uVarZ);
        g gVar = (g) pairU.first;
        g gVar2 = (g) pairU.second;
        RectF rectF = this.f5080e;
        Rect rect = this.f5078c;
        RectF rectF2 = this.f5079d;
        if (z4) {
            i3 = 0;
            if (!z6) {
                view2.setTranslationX(-fV);
                view2.setTranslationY(-fW);
            }
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            float fX = x(uVarZ, gVar, -fV);
            float fX2 = x(uVarZ, gVar2, -fW);
            view2.getWindowVisibleDisplayFrame(rect);
            rectF2.set(rect);
            y(view2, rectF);
            rectF.offset(fX, fX2);
            rectF.intersect(rectF2);
            rectF2.set(rectF);
            objectAnimatorOfFloat3 = objectAnimatorOfFloat6;
            objectAnimatorOfFloat2 = objectAnimatorOfFloat5;
        } else {
            i3 = 0;
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fV);
            objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fW);
        }
        gVar.a(objectAnimatorOfFloat2);
        gVar2.a(objectAnimatorOfFloat3);
        arrayList2.add(objectAnimatorOfFloat2);
        arrayList2.add(objectAnimatorOfFloat3);
        float fWidth = rectF2.width();
        float fHeight = rectF2.height();
        float fV2 = v(view, view2, (h) uVarZ.f39c);
        float fW2 = w(view, view2, (h) uVarZ.f39c);
        Pair pairU2 = u(fV2, fW2, z4, uVarZ);
        g gVar3 = (g) pairU2.first;
        g gVar4 = (g) pairU2.second;
        Property property = View.TRANSLATION_X;
        if (!z4) {
            fV2 = this.f5081g;
        }
        float f = fW2;
        float[] fArr = new float[1];
        fArr[i3] = fV2;
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr);
        Property property2 = View.TRANSLATION_Y;
        if (!z4) {
            f = this.f5082h;
        }
        float[] fArr2 = new float[1];
        fArr2[i3] = f;
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fArr2);
        gVar3.a(objectAnimatorOfFloat7);
        gVar4.a(objectAnimatorOfFloat8);
        arrayList2.add(objectAnimatorOfFloat7);
        arrayList2.add(objectAnimatorOfFloat8);
        boolean z7 = view2 instanceof j4.e;
        if (z7 && (view instanceof ImageView)) {
            j4.e eVar = (j4.e) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                arrayList = arrayList3;
            } else {
                drawable.mutate();
                if (z4) {
                    if (!z6) {
                        drawable.setAlpha(255);
                    }
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, d.f179a, i3);
                } else {
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, d.f179a, 255);
                }
                objectAnimatorOfInt2.addUpdateListener(new b4.e(7, view2));
                ((f) uVarZ.f38b).f("iconFade").a(objectAnimatorOfInt2);
                arrayList2.add(objectAnimatorOfInt2);
                c cVar = new c(i3, eVar, drawable);
                arrayList = arrayList3;
                arrayList.add(cVar);
            }
        } else {
            arrayList = arrayList3;
        }
        if (z7) {
            j4.e eVar2 = (j4.e) view2;
            h hVar = (h) uVarZ.f39c;
            y(view, rectF2);
            rectF2.offset(this.f5081g, this.f5082h);
            y(view2, rectF);
            rectF.offset(-v(view, view2, hVar), 0.0f);
            float fCenterX = rectF2.centerX() - rectF.left;
            h hVar2 = (h) uVarZ.f39c;
            y(view, rectF2);
            rectF2.offset(this.f5081g, this.f5082h);
            y(view2, rectF);
            rectF.offset(0.0f, -w(view, view2, hVar2));
            float fCenterY = rectF2.centerY() - rectF.top;
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (l0.c(floatingActionButton)) {
                rect.set(0, 0, floatingActionButton.getWidth(), floatingActionButton.getHeight());
                floatingActionButton.j(rect);
            }
            float fWidth2 = rect.width() / 2.0f;
            g gVarF = ((f) uVarZ.f38b).f("expansion");
            if (z4) {
                if (!z6) {
                    eVar2.setRevealInfo(new j4.d(fCenterX, fCenterY, fWidth2));
                }
                if (z6) {
                    fWidth2 = eVar2.getRevealInfo().f8852c;
                }
                AnimatorSet animatorSetI = m2.a.i(eVar2, fCenterX, fCenterY, m2.a.q(fCenterX, fCenterY, fWidth, fHeight));
                animatorSetI.addListener(new f5.d(eVar2, 0));
                long j2 = gVarF.f184a;
                int i7 = (int) fCenterX;
                int i8 = (int) fCenterY;
                if (j2 > 0) {
                    Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view2, i7, i8, fWidth2, fWidth2);
                    animatorCreateCircularReveal.setStartDelay(0L);
                    animatorCreateCircularReveal.setDuration(j2);
                    arrayList2.add(animatorCreateCircularReveal);
                }
                animatorSet = animatorSetI;
            } else {
                float f3 = eVar2.getRevealInfo().f8852c;
                AnimatorSet animatorSetI2 = m2.a.i(eVar2, fCenterX, fCenterY, fWidth2);
                long j5 = gVarF.f184a;
                int i9 = (int) fCenterX;
                int i10 = (int) fCenterY;
                if (j5 > 0) {
                    Animator animatorCreateCircularReveal2 = ViewAnimationUtils.createCircularReveal(view2, i9, i10, f3, f3);
                    animatorCreateCircularReveal2.setStartDelay(0L);
                    animatorCreateCircularReveal2.setDuration(j5);
                    arrayList2.add(animatorCreateCircularReveal2);
                }
                long j6 = gVarF.f184a;
                long j7 = gVarF.f185b;
                k kVar = ((f) uVarZ.f38b).f182a;
                int i11 = kVar.f9790c;
                long jMax = 0;
                int i12 = 0;
                while (i12 < i11) {
                    k kVar2 = kVar;
                    g gVar5 = (g) kVar.j(i12);
                    jMax = Math.max(jMax, gVar5.f184a + gVar5.f185b);
                    i12++;
                    kVar = kVar2;
                    j6 = j6;
                }
                long j8 = j6 + j7;
                if (j8 < jMax) {
                    Animator animatorCreateCircularReveal3 = ViewAnimationUtils.createCircularReveal(view2, i9, i10, fWidth2, fWidth2);
                    animatorCreateCircularReveal3.setStartDelay(j8);
                    animatorCreateCircularReveal3.setDuration(jMax - j8);
                    arrayList2.add(animatorCreateCircularReveal3);
                }
                animatorSet = animatorSetI2;
            }
            gVarF.a(animatorSet);
            arrayList2.add(animatorSet);
            arrayList.add(new f5.d(eVar2, 1));
        }
        if (z7) {
            j4.e eVar3 = (j4.e) view2;
            WeakHashMap weakHashMap2 = a1.f9068a;
            ColorStateList colorStateListG = o0.g(view);
            int colorForState = colorStateListG != null ? colorStateListG.getColorForState(view.getDrawableState(), colorStateListG.getDefaultColor()) : 0;
            int i13 = 16777215 & colorForState;
            if (z4) {
                if (!z6) {
                    eVar3.setCircularRevealScrimColor(colorForState);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(eVar3, j4.c.f8849a, i13);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(eVar3, j4.c.f8849a, colorForState);
            }
            objectAnimatorOfInt.setEvaluator(b.f177a);
            ((f) uVarZ.f38b).f("color").a(objectAnimatorOfInt);
            arrayList2.add(objectAnimatorOfInt);
        }
        if (view2 instanceof ViewGroup) {
            View viewFindViewById = view2.findViewById(R.id.mtrl_child_content_container);
            ViewGroup viewGroup = null;
            if (viewFindViewById != null) {
                if (viewFindViewById instanceof ViewGroup) {
                    viewGroup = (ViewGroup) viewFindViewById;
                }
            } else if ((view2 instanceof TransformationChildLayout) || (view2 instanceof TransformationChildCard)) {
                View childAt = ((ViewGroup) view2).getChildAt(0);
                if (childAt instanceof ViewGroup) {
                    viewGroup = (ViewGroup) childAt;
                }
            } else {
                viewGroup = (ViewGroup) view2;
            }
            if (viewGroup == null) {
                i6 = 0;
            } else {
                if (z4) {
                    if (!z6) {
                        a4.c.f178a.set(viewGroup, Float.valueOf(0.0f));
                    }
                    i6 = 0;
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, a4.c.f178a, 1.0f);
                } else {
                    i6 = 0;
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, a4.c.f178a, 0.0f);
                }
                ((f) uVarZ.f38b).f("contentFade").a(objectAnimatorOfFloat4);
                arrayList2.add(objectAnimatorOfFloat4);
            }
        } else {
            i6 = 0;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        no.nordicsemi.android.support.v18.scanner.b.Q(animatorSet2, arrayList2);
        animatorSet2.addListener(new f5.b(z4, view2, view));
        int size = arrayList.size();
        for (int i14 = i6; i14 < size; i14++) {
            animatorSet2.addListener((Animator.AnimatorListener) arrayList.get(i14));
        }
        return animatorSet2;
    }

    public final float v(View view, View view2, h hVar) {
        RectF rectF = this.f5079d;
        y(view, rectF);
        rectF.offset(this.f5081g, this.f5082h);
        RectF rectF2 = this.f5080e;
        y(view2, rectF2);
        hVar.getClass();
        return (rectF2.centerX() - rectF.centerX()) + 0.0f;
    }

    public final float w(View view, View view2, h hVar) {
        RectF rectF = this.f5079d;
        y(view, rectF);
        rectF.offset(this.f5081g, this.f5082h);
        RectF rectF2 = this.f5080e;
        y(view2, rectF2);
        hVar.getClass();
        return (rectF2.centerY() - rectF.centerY()) + 0.0f;
    }

    public final void y(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    public abstract u z(Context context, boolean z4);

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5078c = new Rect();
        this.f5079d = new RectF();
        this.f5080e = new RectF();
        this.f = new int[2];
    }
}
