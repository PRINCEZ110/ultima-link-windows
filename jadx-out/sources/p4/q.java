package p4;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.yscoco.kanha.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class q extends o {
    public StateListAnimator N;

    @Override // p4.o
    public final float e() {
        return this.f9873v.getElevation();
    }

    @Override // p4.o
    public final void f(Rect rect) {
        if (((FloatingActionButton) this.f9874w.f68b).f4393k) {
            super.f(rect);
            return;
        }
        if (this.f) {
            FloatingActionButton floatingActionButton = this.f9873v;
            int sizeDimension = floatingActionButton.getSizeDimension();
            int i3 = this.f9863k;
            if (sizeDimension < i3) {
                int sizeDimension2 = (i3 - floatingActionButton.getSizeDimension()) / 2;
                rect.set(sizeDimension2, sizeDimension2, sizeDimension2, sizeDimension2);
                return;
            }
        }
        rect.set(0, 0, 0, 0);
    }

    @Override // p4.o
    public final void g(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i3) {
        Drawable layerDrawable;
        y4.p pVar = this.f9854a;
        pVar.getClass();
        p pVar2 = new p(pVar);
        this.f9855b = pVar2;
        pVar2.setTintList(colorStateList);
        if (mode != null) {
            this.f9855b.setTintMode(mode);
        }
        y4.j jVar = this.f9855b;
        FloatingActionButton floatingActionButton = this.f9873v;
        jVar.k(floatingActionButton.getContext());
        if (i3 > 0) {
            Context context = floatingActionButton.getContext();
            y4.p pVar3 = this.f9854a;
            pVar3.getClass();
            b bVar = new b(pVar3);
            int iA = c0.d.a(context, R.color.design_fab_stroke_top_outer_color);
            int iA2 = c0.d.a(context, R.color.design_fab_stroke_top_inner_color);
            int iA3 = c0.d.a(context, R.color.design_fab_stroke_end_inner_color);
            int iA4 = c0.d.a(context, R.color.design_fab_stroke_end_outer_color);
            bVar.f9816i = iA;
            bVar.f9817j = iA2;
            bVar.f9818k = iA3;
            bVar.f9819l = iA4;
            float f = i3;
            if (bVar.f9815h != f) {
                bVar.f9815h = f;
                bVar.f9810b.setStrokeWidth(f * 1.3333f);
                bVar.f9820n = true;
                bVar.invalidateSelf();
            }
            if (colorStateList != null) {
                bVar.m = colorStateList.getColorForState(bVar.getState(), bVar.m);
            }
            bVar.f9822p = colorStateList;
            bVar.f9820n = true;
            bVar.invalidateSelf();
            this.f9857d = bVar;
            b bVar2 = this.f9857d;
            bVar2.getClass();
            y4.j jVar2 = this.f9855b;
            jVar2.getClass();
            layerDrawable = new LayerDrawable(new Drawable[]{bVar2, jVar2});
        } else {
            this.f9857d = null;
            layerDrawable = this.f9855b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(w4.a.c(colorStateList2), layerDrawable, null);
        this.f9856c = rippleDrawable;
        this.f9858e = rippleDrawable;
    }

    @Override // p4.o
    public final void i() {
        r();
    }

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
    @Override // p4.o
    public final void k(float f, float f3, float f7) {
        int i3 = Build.VERSION.SDK_INT;
        FloatingActionButton floatingActionButton = this.f9873v;
        if (floatingActionButton.getStateListAnimator() == this.N) {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(o.H, s(f, f7));
            stateListAnimator.addState(o.I, s(f, f3));
            stateListAnimator.addState(o.J, s(f, f3));
            stateListAnimator.addState(o.K, s(f, f3));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f).setDuration(0L));
            if (i3 <= 24) {
                arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(o.C);
            stateListAnimator.addState(o.L, animatorSet);
            stateListAnimator.addState(o.M, s(0.0f, 0.0f));
            this.N = stateListAnimator;
            floatingActionButton.setStateListAnimator(stateListAnimator);
        }
        if (p()) {
            r();
        }
    }

    @Override // p4.o
    public final void n(ColorStateList colorStateList) {
        Drawable drawable = this.f9856c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(w4.a.c(colorStateList));
        } else {
            super.n(colorStateList);
        }
    }

    @Override // p4.o
    public final boolean p() {
        if (((FloatingActionButton) this.f9874w.f68b).f4393k) {
            return true;
        }
        return this.f && this.f9873v.getSizeDimension() < this.f9863k;
    }

    public final AnimatorSet s(float f, float f3) {
        AnimatorSet animatorSet = new AnimatorSet();
        float[] fArr = {f};
        FloatingActionButton floatingActionButton = this.f9873v;
        animatorSet.play(ObjectAnimator.ofFloat(floatingActionButton, "elevation", fArr).setDuration(0L)).with(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f3).setDuration(100L));
        animatorSet.setInterpolator(o.C);
        return animatorSet;
    }

    @Override // p4.o
    public final void h() {
    }

    @Override // p4.o
    public final void q() {
    }

    @Override // p4.o
    public final void j(int[] iArr) {
    }
}
