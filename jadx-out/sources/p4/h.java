package p4;

import a0.u;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes.dex */
public final class h extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f9833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f9834d;

    public h(o oVar, boolean z4, u uVar) {
        this.f9834d = oVar;
        this.f9832b = z4;
        this.f9833c = uVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f9831a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        o oVar = this.f9834d;
        oVar.f9869r = 0;
        oVar.f9864l = null;
        if (this.f9831a) {
            return;
        }
        FloatingActionButton floatingActionButton = oVar.f9873v;
        boolean z4 = this.f9832b;
        floatingActionButton.a(z4 ? 8 : 4, z4);
        u uVar = this.f9833c;
        if (uVar != null) {
            ((u3.f) uVar.f38b).K((FloatingActionButton) uVar.f39c);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        o oVar = this.f9834d;
        oVar.f9873v.a(0, this.f9832b);
        oVar.f9869r = 1;
        oVar.f9864l = animator;
        this.f9831a = false;
    }
}
