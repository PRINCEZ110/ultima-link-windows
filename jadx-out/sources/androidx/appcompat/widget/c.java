package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.transformation.ExpandableTransformationBehavior;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f735b;

    public /* synthetic */ c(int i3, Object obj) {
        this.f734a = i3;
        this.f735b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f734a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f735b;
                actionBarOverlayLayout.f535w = null;
                actionBarOverlayLayout.f524k = false;
                break;
            case 8:
                ((p4.a) this.f735b).d();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f734a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f735b;
                actionBarOverlayLayout.f535w = null;
                actionBarOverlayLayout.f524k = false;
                break;
            case 1:
                androidx.appcompat.app.u0 u0Var = (androidx.appcompat.app.u0) this.f735b;
                if (((ValueAnimator) u0Var.f423c) == animator) {
                    u0Var.f423c = null;
                }
                break;
            case 2:
                super.onAnimationEnd(animator);
                com.google.android.material.slider.c cVar = (com.google.android.material.slider.c) this.f735b;
                ViewGroup viewGroupH = com.google.android.material.internal.d0.h(cVar);
                a2.b bVar = viewGroupH == null ? null : new a2.b(viewGroupH);
                ArrayList arrayList = cVar.f4794k;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ((ViewOverlay) bVar.f65b).remove((e5.a) obj);
                }
                break;
            case 3:
                com.google.android.material.textfield.j jVar = (com.google.android.material.textfield.j) this.f735b;
                jVar.p();
                jVar.f4957r.start();
                break;
            case 4:
                ((HideBottomViewOnScrollBehavior) this.f735b).f4015i = null;
                break;
            case 5:
                ((ExpandableTransformationBehavior) this.f735b).f5077b = null;
                break;
            case 6:
                ((m1.n) this.f735b).m();
                animator.removeListener(this);
                break;
            case 7:
                n1.f fVar = (n1.f) this.f735b;
                ArrayList arrayList2 = new ArrayList(fVar.f9184e);
                int size2 = arrayList2.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    ((u4.c) arrayList2.get(i6)).a(fVar);
                }
                break;
            case 8:
                ((p4.a) this.f735b).e();
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.f734a) {
            case 9:
                super.onAnimationRepeat(animator);
                u4.p pVar = (u4.p) this.f735b;
                pVar.f10588g = (pVar.f10588g + 1) % pVar.f.f10540c.length;
                pVar.f10589h = true;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f734a) {
            case 7:
                n1.f fVar = (n1.f) this.f735b;
                ArrayList arrayList = new ArrayList(fVar.f9184e);
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((u4.c) arrayList.get(i3)).b(fVar);
                }
                break;
            case 8:
                ((p4.a) this.f735b).f(animator);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
