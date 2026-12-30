package p4;

import android.animation.Animator;
import androidx.appcompat.widget.k3;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.yscoco.kanha.R;

/* JADX INFO: loaded from: classes.dex */
public final class d extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ExtendedFloatingActionButton f9827h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ExtendedFloatingActionButton extendedFloatingActionButton, a2.b bVar) {
        super(extendedFloatingActionButton, bVar);
        this.f9827h = extendedFloatingActionButton;
    }

    @Override // p4.a
    public final int c() {
        return R.animator.mtrl_extended_fab_hide_motion_spec;
    }

    @Override // p4.a
    public final void d() {
        super.d();
        this.f9826g = true;
    }

    @Override // p4.a
    public final void e() {
        this.f9807d.f65b = null;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f9827h;
        extendedFloatingActionButton.f4372q = 0;
        if (this.f9826g) {
            return;
        }
        extendedFloatingActionButton.setVisibility(8);
    }

    @Override // p4.a
    public final void f(Animator animator) {
        a2.b bVar = this.f9807d;
        Animator animator2 = (Animator) bVar.f65b;
        if (animator2 != null) {
            animator2.cancel();
        }
        bVar.f65b = animator;
        this.f9826g = false;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f9827h;
        extendedFloatingActionButton.setVisibility(0);
        extendedFloatingActionButton.f4372q = 1;
    }

    @Override // p4.a
    public final void g() {
        this.f9827h.setVisibility(8);
    }

    @Override // p4.a
    public final boolean h() {
        k3 k3Var = ExtendedFloatingActionButton.F;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f9827h;
        if (extendedFloatingActionButton.getVisibility() == 0) {
            if (extendedFloatingActionButton.f4372q != 1) {
                return false;
            }
        } else if (extendedFloatingActionButton.f4372q == 2) {
            return false;
        }
        return true;
    }
}
