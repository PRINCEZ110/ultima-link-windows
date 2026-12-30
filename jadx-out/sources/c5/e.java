package c5;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.appcompat.widget.ActionMenuView;
import com.google.android.material.internal.d0;

/* JADX INFO: loaded from: classes.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f2904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f2905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f2906d;

    public e(ActionMenuView actionMenuView, ActionMenuView actionMenuView2) {
        this.f2903a = 1;
        this.f2904b = actionMenuView;
        this.f2905c = actionMenuView2;
        this.f2906d = new float[2];
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f2903a) {
            case 0:
                ((f) this.f2906d).c(this.f2904b, this.f2905c, valueAnimator.getAnimatedFraction());
                break;
            default:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float[] fArr = (float[]) this.f2906d;
                d0.a(fFloatValue, fArr);
                View view = this.f2904b;
                if (view != null) {
                    view.setAlpha(fArr[0]);
                }
                View view2 = this.f2905c;
                if (view2 != null) {
                    view2.setAlpha(fArr[1]);
                }
                break;
        }
    }

    public e(f fVar, View view, View view2) {
        this.f2903a = 0;
        this.f2906d = fVar;
        this.f2904b = view;
        this.f2905c = view2;
    }
}
