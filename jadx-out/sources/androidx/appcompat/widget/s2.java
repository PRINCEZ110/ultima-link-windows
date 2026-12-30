package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.internal.ClippableRoundedCornerLayout;

/* JADX INFO: loaded from: classes.dex */
public final class s2 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f942c;

    public /* synthetic */ s2(int i3, Object obj) {
        this.f940a = i3;
        this.f942c = obj;
        this.f941b = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f940a) {
            case 0:
                this.f941b = true;
                break;
            case 1:
                this.f941b = true;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f940a) {
            case 0:
                ScrollingTabContainerView scrollingTabContainerView = (ScrollingTabContainerView) this.f942c;
                if (!this.f941b) {
                    scrollingTabContainerView.setVisibility(0);
                    break;
                }
                break;
            case 1:
                androidx.recyclerview.widget.z zVar = (androidx.recyclerview.widget.z) this.f942c;
                if (this.f941b) {
                    this.f941b = false;
                } else if (((Float) zVar.f2342z.getAnimatedValue()).floatValue() != 0.0f) {
                    zVar.A = 2;
                    zVar.f2335s.invalidate();
                } else {
                    zVar.A = 0;
                    zVar.f(0);
                }
                break;
            default:
                com.google.android.material.search.q qVar = (com.google.android.material.search.q) this.f942c;
                boolean z4 = this.f941b;
                com.google.android.material.search.q.a(qVar, z4 ? 1.0f : 0.0f);
                if (z4) {
                    ClippableRoundedCornerLayout clippableRoundedCornerLayout = qVar.f4737c;
                    clippableRoundedCornerLayout.f4421a = null;
                    clippableRoundedCornerLayout.invalidate();
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f940a) {
            case 0:
                ((ScrollingTabContainerView) this.f942c).setVisibility(0);
                this.f941b = false;
                break;
            case 1:
            default:
                super.onAnimationStart(animator);
                break;
            case 2:
                com.google.android.material.search.q.a((com.google.android.material.search.q) this.f942c, this.f941b ? 0.0f : 1.0f);
                break;
        }
    }

    public s2(com.google.android.material.search.q qVar, boolean z4) {
        this.f940a = 2;
        this.f942c = qVar;
        this.f941b = z4;
    }
}
