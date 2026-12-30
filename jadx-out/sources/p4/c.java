package p4;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.yscoco.kanha.R;
import java.util.WeakHashMap;
import n0.a1;
import n0.j0;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f9823g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f9824h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ExtendedFloatingActionButton f9825i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ExtendedFloatingActionButton extendedFloatingActionButton, a2.b bVar, f fVar, boolean z4) {
        super(extendedFloatingActionButton, bVar);
        this.f9825i = extendedFloatingActionButton;
        this.f9823g = fVar;
        this.f9824h = z4;
    }

    @Override // p4.a
    public final AnimatorSet a() {
        a4.f fVar = this.f;
        if (fVar == null) {
            if (this.f9808e == null) {
                this.f9808e = a4.f.b(this.f9804a, c());
            }
            fVar = this.f9808e;
            fVar.getClass();
        }
        boolean zG = fVar.g("width");
        f fVar2 = this.f9823g;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f9825i;
        if (zG) {
            PropertyValuesHolder[] propertyValuesHolderArrE = fVar.e("width");
            propertyValuesHolderArrE[0].setFloatValues(extendedFloatingActionButton.getWidth(), fVar2.p());
            fVar.h("width", propertyValuesHolderArrE);
        }
        if (fVar.g("height")) {
            PropertyValuesHolder[] propertyValuesHolderArrE2 = fVar.e("height");
            propertyValuesHolderArrE2[0].setFloatValues(extendedFloatingActionButton.getHeight(), fVar2.c());
            fVar.h("height", propertyValuesHolderArrE2);
        }
        if (fVar.g("paddingStart")) {
            PropertyValuesHolder[] propertyValuesHolderArrE3 = fVar.e("paddingStart");
            PropertyValuesHolder propertyValuesHolder = propertyValuesHolderArrE3[0];
            WeakHashMap weakHashMap = a1.f9068a;
            propertyValuesHolder.setFloatValues(j0.f(extendedFloatingActionButton), fVar2.h());
            fVar.h("paddingStart", propertyValuesHolderArrE3);
        }
        if (fVar.g("paddingEnd")) {
            PropertyValuesHolder[] propertyValuesHolderArrE4 = fVar.e("paddingEnd");
            PropertyValuesHolder propertyValuesHolder2 = propertyValuesHolderArrE4[0];
            WeakHashMap weakHashMap2 = a1.f9068a;
            propertyValuesHolder2.setFloatValues(j0.e(extendedFloatingActionButton), fVar2.f());
            fVar.h("paddingEnd", propertyValuesHolderArrE4);
        }
        if (fVar.g("labelOpacity")) {
            PropertyValuesHolder[] propertyValuesHolderArrE5 = fVar.e("labelOpacity");
            boolean z4 = this.f9824h;
            propertyValuesHolderArrE5[0].setFloatValues(z4 ? 0.0f : 1.0f, z4 ? 1.0f : 0.0f);
            fVar.h("labelOpacity", propertyValuesHolderArrE5);
        }
        return b(fVar);
    }

    @Override // p4.a
    public final int c() {
        return this.f9824h ? R.animator.mtrl_extended_fab_change_size_expand_motion_spec : R.animator.mtrl_extended_fab_change_size_collapse_motion_spec;
    }

    @Override // p4.a
    public final void e() {
        this.f9807d.f65b = null;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f9825i;
        extendedFloatingActionButton.A = false;
        extendedFloatingActionButton.setHorizontallyScrolling(false);
        ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        f fVar = this.f9823g;
        layoutParams.width = fVar.r().width;
        layoutParams.height = fVar.r().height;
    }

    @Override // p4.a
    public final void f(Animator animator) {
        a2.b bVar = this.f9807d;
        Animator animator2 = (Animator) bVar.f65b;
        if (animator2 != null) {
            animator2.cancel();
        }
        bVar.f65b = animator;
        boolean z4 = this.f9824h;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f9825i;
        extendedFloatingActionButton.f4381z = z4;
        extendedFloatingActionButton.A = true;
        extendedFloatingActionButton.setHorizontallyScrolling(true);
    }

    @Override // p4.a
    public final void g() {
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f9825i;
        boolean z4 = this.f9824h;
        extendedFloatingActionButton.f4381z = z4;
        ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (!z4) {
            extendedFloatingActionButton.D = layoutParams.width;
            extendedFloatingActionButton.E = layoutParams.height;
        }
        f fVar = this.f9823g;
        layoutParams.width = fVar.r().width;
        layoutParams.height = fVar.r().height;
        int iH = fVar.h();
        int paddingTop = extendedFloatingActionButton.getPaddingTop();
        int iF = fVar.f();
        int paddingBottom = extendedFloatingActionButton.getPaddingBottom();
        WeakHashMap weakHashMap = a1.f9068a;
        j0.k(extendedFloatingActionButton, iH, paddingTop, iF, paddingBottom);
        extendedFloatingActionButton.requestLayout();
    }

    @Override // p4.a
    public final boolean h() {
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f9825i;
        return this.f9824h == extendedFloatingActionButton.f4381z || extendedFloatingActionButton.getIcon() == null || TextUtils.isEmpty(extendedFloatingActionButton.getText());
    }
}
