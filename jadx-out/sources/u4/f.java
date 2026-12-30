package u4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class f extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f10547b;

    public /* synthetic */ f(g gVar, int i3) {
        this.f10546a = i3;
        this.f10547b = gVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f10546a) {
            case 1:
                super.onAnimationEnd(animator);
                g gVar = this.f10547b;
                gVar.a();
                c cVar = gVar.f10558k;
                if (cVar != null) {
                    cVar.a((n) gVar.f9782a);
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.f10546a) {
            case 0:
                super.onAnimationRepeat(animator);
                g gVar = this.f10547b;
                gVar.f10555h = (gVar.f10555h + 4) % gVar.f10554g.f10540c.length;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }
}
