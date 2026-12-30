package f5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.Drawable;
import android.view.View;
import m1.n;
import n0.i1;
import n0.n1;
import n0.s1;

/* JADX INFO: loaded from: classes.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8440c;

    public /* synthetic */ c(int i3, Object obj, Object obj2) {
        this.f8438a = i3;
        this.f8439b = obj;
        this.f8440c = obj2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f8438a) {
            case 2:
                ((i1) this.f8439b).b((View) this.f8440c);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f8438a) {
            case 0:
                ((j4.e) this.f8439b).setCircularRevealOverlayDrawable(null);
                break;
            case 1:
                ((p.b) this.f8439b).remove(animator);
                ((n) this.f8440c).m.remove(animator);
                break;
            case 2:
                ((i1) this.f8439b).a();
                break;
            default:
                ((s1) this.f8439b).f9136a.d(1.0f);
                n1.e((View) this.f8440c);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f8438a) {
            case 0:
                ((j4.e) this.f8439b).setCircularRevealOverlayDrawable((Drawable) this.f8440c);
                break;
            case 1:
                ((n) this.f8440c).m.add(animator);
                break;
            case 2:
                ((i1) this.f8439b).c();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public c(n nVar, p.b bVar) {
        this.f8438a = 1;
        this.f8440c = nVar;
        this.f8439b = bVar;
    }
}
