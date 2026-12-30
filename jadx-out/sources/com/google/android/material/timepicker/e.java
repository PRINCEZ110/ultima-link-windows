package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yscoco.kanha.R;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;
import n0.j0;
import y4.l;
import y4.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0.a f5070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y4.j f5072c;

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        y4.j jVar = new y4.j();
        this.f5072c = jVar;
        l lVar = new l(0.5f);
        n nVarG = jVar.f10934a.f10917a.g();
        nVarG.f10961e = lVar;
        nVarG.f = lVar;
        nVarG.f10962g = lVar;
        nVarG.f10963h = lVar;
        jVar.setShapeAppearanceModel(nVarG.a());
        this.f5072c.m(ColorStateList.valueOf(-1));
        y4.j jVar2 = this.f5072c;
        WeakHashMap weakHashMap = a1.f9068a;
        i0.q(this, jVar2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z3.a.P, R.attr.materialClockStyle, 0);
        this.f5071b = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f5070a = new a0.a(10, this);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i3, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap weakHashMap = a1.f9068a;
            view.setId(j0.a());
        }
        Handler handler = getHandler();
        if (handler != null) {
            a0.a aVar = this.f5070a;
            handler.removeCallbacks(aVar);
            handler.post(aVar);
        }
    }

    public abstract void e();

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        e();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            a0.a aVar = this.f5070a;
            handler.removeCallbacks(aVar);
            handler.post(aVar);
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i3) {
        this.f5072c.m(ColorStateList.valueOf(i3));
    }
}
