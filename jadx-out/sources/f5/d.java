package f5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j4.e f8442b;

    public /* synthetic */ d(j4.e eVar, int i3) {
        this.f8441a = i3;
        this.f8442b = eVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f8441a) {
            case 0:
                j4.e eVar = this.f8442b;
                j4.d revealInfo = eVar.getRevealInfo();
                revealInfo.f8852c = Float.MAX_VALUE;
                eVar.setRevealInfo(revealInfo);
                break;
            default:
                this.f8442b.d();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f8441a) {
            case 1:
                this.f8442b.f();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
