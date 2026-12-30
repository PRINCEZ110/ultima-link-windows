package b4;

import a3.n;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.app.x0;
import com.google.android.material.appbar.AppBarLayout;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2648c;

    public /* synthetic */ a(int i3, Object obj, Object obj2) {
        this.f2646a = i3;
        this.f2647b = obj;
        this.f2648c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i3 = this.f2646a;
        Object obj = this.f2648c;
        Object obj2 = this.f2647b;
        switch (i3) {
            case 0:
                AppBarLayout appBarLayout = (AppBarLayout) obj2;
                int i6 = AppBarLayout.f3916y;
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((y4.j) obj).l(fFloatValue);
                Drawable drawable = appBarLayout.f3936v;
                if (drawable instanceof y4.j) {
                    ((y4.j) drawable).l(fFloatValue);
                }
                Iterator it = appBarLayout.f3932r.iterator();
                if (it.hasNext()) {
                    throw n.d(it);
                }
                return;
            case 1:
                y4.j jVar = (y4.j) obj;
                int i7 = AppBarLayout.f3916y;
                int iFloatValue = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jVar.setAlpha(iFloatValue);
                ArrayList arrayList = ((AppBarLayout) obj2).f3932r;
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj3 = arrayList.get(i8);
                    i8++;
                    if (obj3 != null) {
                        throw new ClassCastException();
                    }
                    ColorStateList colorStateList = jVar.f10934a.f10919c;
                    if (colorStateList != null) {
                        colorStateList.withAlpha(iFloatValue).getDefaultColor();
                        throw null;
                    }
                }
                return;
            default:
                ((View) ((x0) ((a2.b) obj2).f65b).f437d.getParent()).invalidate();
                return;
        }
    }
}
