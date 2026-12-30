package b4;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import com.airbnb.lottie.w;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;

/* JADX INFO: loaded from: classes.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2657b;

    public /* synthetic */ e(int i3, Object obj) {
        this.f2656a = i3;
        this.f2657b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i3 = this.f2656a;
        int i6 = 0;
        Object obj = this.f2657b;
        switch (i3) {
            case 0:
                ((CollapsingToolbarLayout) obj).setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 1:
                ((TabLayout) obj).scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                break;
            case 2:
                w wVar = (w) obj;
                z1.c cVar = wVar.f3099p;
                if (cVar != null) {
                    cVar.s(wVar.f3087b.d());
                }
                break;
            case 3:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView textView = (TextView) obj;
                textView.setScaleX(fFloatValue);
                textView.setScaleY(fFloatValue);
                break;
            case 4:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                com.google.android.material.slider.c cVar2 = (com.google.android.material.slider.c) obj;
                ArrayList arrayList = cVar2.f4794k;
                int size = arrayList.size();
                while (i6 < size) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    e5.a aVar = (e5.a) obj2;
                    aVar.L = 1.2f;
                    aVar.J = fFloatValue2;
                    aVar.K = fFloatValue2;
                    aVar.M = a4.a.b(0.0f, 1.0f, 0.19f, 1.0f, fFloatValue2);
                    aVar.invalidateSelf();
                }
                WeakHashMap weakHashMap = a1.f9068a;
                i0.k(cVar2);
                break;
            case 5:
                ((TextInputLayout) obj).t0.p(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 6:
                float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y4.j jVar = ((BottomSheetBehavior) obj).f4080i;
                if (jVar != null) {
                    jVar.n(fFloatValue3);
                }
                break;
            default:
                ((View) obj).invalidate();
                break;
        }
    }
}
