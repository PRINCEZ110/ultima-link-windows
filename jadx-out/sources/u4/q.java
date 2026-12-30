package u4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class q extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f10592b;

    public /* synthetic */ q(r rVar, int i3) {
        this.f10591a = i3;
        this.f10592b = rVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f10591a) {
            case 1:
                super.onAnimationEnd(animator);
                r rVar = this.f10592b;
                rVar.a();
                c cVar = rVar.f10601k;
                if (cVar != null) {
                    cVar.a((n) rVar.f9782a);
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.f10591a) {
            case 0:
                super.onAnimationRepeat(animator);
                r rVar = this.f10592b;
                rVar.f10598h = (rVar.f10598h + 1) % rVar.f10597g.f10540c.length;
                rVar.f10599i = true;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }
}
