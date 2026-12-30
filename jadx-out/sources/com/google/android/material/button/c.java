package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.yscoco.kanha.R;
import java.util.WeakHashMap;
import n0.a1;
import n0.j0;
import y4.a0;
import y4.j;
import y4.p;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialButton f4134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p f4135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4138e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4139g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4140h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f4141i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f4142j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f4143k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f4144l;
    public j m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4148q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public RippleDrawable f4150s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4151t;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4145n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4146o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4147p = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4149r = true;

    public c(MaterialButton materialButton, p pVar) {
        this.f4134a = materialButton;
        this.f4135b = pVar;
    }

    public final a0 a() {
        RippleDrawable rippleDrawable = this.f4150s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f4150s.getNumberOfLayers() > 2 ? (a0) this.f4150s.getDrawable(2) : (a0) this.f4150s.getDrawable(1);
    }

    public final j b(boolean z4) {
        RippleDrawable rippleDrawable = this.f4150s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (j) ((LayerDrawable) ((InsetDrawable) this.f4150s.getDrawable(0)).getDrawable()).getDrawable(!z4 ? 1 : 0);
    }

    public final void c(p pVar) {
        this.f4135b = pVar;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(pVar);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(pVar);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(pVar);
        }
    }

    public final void d(int i3, int i6) {
        WeakHashMap weakHashMap = a1.f9068a;
        MaterialButton materialButton = this.f4134a;
        int iF = j0.f(materialButton);
        int paddingTop = materialButton.getPaddingTop();
        int iE = j0.e(materialButton);
        int paddingBottom = materialButton.getPaddingBottom();
        int i7 = this.f4138e;
        int i8 = this.f;
        this.f = i6;
        this.f4138e = i3;
        if (!this.f4146o) {
            e();
        }
        j0.k(materialButton, iF, (paddingTop + i3) - i7, iE, (paddingBottom + i6) - i8);
    }

    public final void e() {
        j jVar = new j(this.f4135b);
        MaterialButton materialButton = this.f4134a;
        jVar.k(materialButton.getContext());
        f0.b.h(jVar, this.f4142j);
        PorterDuff.Mode mode = this.f4141i;
        if (mode != null) {
            f0.b.i(jVar, mode);
        }
        float f = this.f4140h;
        ColorStateList colorStateList = this.f4143k;
        jVar.s(f);
        jVar.r(colorStateList);
        j jVar2 = new j(this.f4135b);
        jVar2.setTint(0);
        float f3 = this.f4140h;
        int iP = this.f4145n ? u3.f.p(materialButton, R.attr.colorSurface) : 0;
        jVar2.s(f3);
        jVar2.r(ColorStateList.valueOf(iP));
        j jVar3 = new j(this.f4135b);
        this.m = jVar3;
        f0.b.g(jVar3, -1);
        RippleDrawable rippleDrawable = new RippleDrawable(w4.a.c(this.f4144l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{jVar2, jVar}), this.f4136c, this.f4138e, this.f4137d, this.f), this.m);
        this.f4150s = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        j jVarB = b(false);
        if (jVarB != null) {
            jVarB.l(this.f4151t);
            jVarB.setState(materialButton.getDrawableState());
        }
    }

    public final void f() {
        j jVarB = b(false);
        j jVarB2 = b(true);
        if (jVarB != null) {
            float f = this.f4140h;
            ColorStateList colorStateList = this.f4143k;
            jVarB.s(f);
            jVarB.r(colorStateList);
            if (jVarB2 != null) {
                float f3 = this.f4140h;
                int iP = this.f4145n ? u3.f.p(this.f4134a, R.attr.colorSurface) : 0;
                jVarB2.s(f3);
                jVarB2.r(ColorStateList.valueOf(iP));
            }
        }
    }
}
