package p4;

import android.animation.Animator;
import androidx.appcompat.widget.k3;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.yscoco.kanha.R;

/* JADX INFO: loaded from: classes.dex */
public final class e extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ExtendedFloatingActionButton f9828g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ExtendedFloatingActionButton extendedFloatingActionButton, a2.b bVar) {
        super(extendedFloatingActionButton, bVar);
        this.f9828g = extendedFloatingActionButton;
    }

    @Override // p4.a
    public final int c() {
        return R.animator.mtrl_extended_fab_show_motion_spec;
    }

    @Override // p4.a
    public final void e() {
        this.f9807d.f65b = null;
        this.f9828g.f4372q = 0;
    }

    @Override // p4.a
    public final void f(Animator animator) {
        a2.b bVar = this.f9807d;
        Animator animator2 = (Animator) bVar.f65b;
        if (animator2 != null) {
            animator2.cancel();
        }
        bVar.f65b = animator;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f9828g;
        extendedFloatingActionButton.setVisibility(0);
        extendedFloatingActionButton.f4372q = 2;
    }

    @Override // p4.a
    public final void g() {
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f9828g;
        extendedFloatingActionButton.setVisibility(0);
        extendedFloatingActionButton.setAlpha(1.0f);
        extendedFloatingActionButton.setScaleY(1.0f);
        extendedFloatingActionButton.setScaleX(1.0f);
    }

    @Override // p4.a
    public final boolean h() {
        k3 k3Var = ExtendedFloatingActionButton.F;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f9828g;
        if (extendedFloatingActionButton.getVisibility() != 0) {
            if (extendedFloatingActionButton.f4372q != 2) {
                return false;
            }
        } else if (extendedFloatingActionButton.f4372q == 1) {
            return false;
        }
        return true;
    }
}
