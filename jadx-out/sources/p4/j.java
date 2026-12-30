package p4;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes.dex */
public final class j implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f9839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f9840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f9841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f9842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f9843e;
    public final /* synthetic */ float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f9844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Matrix f9845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ o f9846i;

    public j(o oVar, float f, float f3, float f7, float f8, float f9, float f10, float f11, Matrix matrix) {
        this.f9846i = oVar;
        this.f9839a = f;
        this.f9840b = f3;
        this.f9841c = f7;
        this.f9842d = f8;
        this.f9843e = f9;
        this.f = f10;
        this.f9844g = f11;
        this.f9845h = matrix;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        o oVar = this.f9846i;
        oVar.f9873v.setAlpha(a4.a.b(this.f9839a, this.f9840b, 0.0f, 0.2f, fFloatValue));
        FloatingActionButton floatingActionButton = oVar.f9873v;
        float f = this.f9841c;
        float f3 = this.f9842d;
        floatingActionButton.setScaleX(a4.a.a(f, f3, fFloatValue));
        oVar.f9873v.setScaleY(a4.a.a(this.f9843e, f3, fFloatValue));
        float f7 = this.f;
        float f8 = this.f9844g;
        oVar.f9867p = a4.a.a(f7, f8, fFloatValue);
        float fA = a4.a.a(f7, f8, fFloatValue);
        Matrix matrix = this.f9845h;
        oVar.a(fA, matrix);
        oVar.f9873v.setImageMatrix(matrix);
    }
}
