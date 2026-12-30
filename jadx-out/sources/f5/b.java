package f5;

import a0.u;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import p4.o;
import u3.f;

/* JADX INFO: loaded from: classes.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8434a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f8435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8437d;

    public b(boolean z4, View view, View view2) {
        this.f8435b = z4;
        this.f8436c = view;
        this.f8437d = view2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f8434a) {
            case 0:
                View view = (View) this.f8437d;
                if (!this.f8435b) {
                    ((View) this.f8436c).setVisibility(4);
                    view.setAlpha(1.0f);
                    view.setVisibility(0);
                }
                break;
            default:
                o oVar = (o) this.f8437d;
                oVar.f9869r = 0;
                oVar.f9864l = null;
                u uVar = (u) this.f8436c;
                if (uVar != null) {
                    ((f) uVar.f38b).L();
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f8434a) {
            case 0:
                View view = (View) this.f8437d;
                if (this.f8435b) {
                    ((View) this.f8436c).setVisibility(0);
                    view.setAlpha(0.0f);
                    view.setVisibility(4);
                }
                break;
            default:
                o oVar = (o) this.f8437d;
                oVar.f9873v.a(0, this.f8435b);
                oVar.f9869r = 2;
                oVar.f9864l = animator;
                break;
        }
    }

    public b(o oVar, boolean z4, u uVar) {
        this.f8437d = oVar;
        this.f8435b = z4;
        this.f8436c = uVar;
    }
}
