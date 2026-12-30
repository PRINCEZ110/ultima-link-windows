package f5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.WeakHashMap;
import m1.v;
import m1.x;
import n0.a1;
import n0.i0;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f8444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8445c;

    public e(View view, boolean z4) {
        this.f8443a = 0;
        this.f8445c = z4;
        this.f8444b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f8443a) {
            case 0:
                if (!this.f8445c) {
                    this.f8444b.setVisibility(4);
                }
                break;
            default:
                x xVar = v.f9032a;
                View view = this.f8444b;
                xVar.g0(view, 1.0f);
                if (this.f8445c) {
                    view.setLayerType(0, null);
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i3 = this.f8443a;
        View view = this.f8444b;
        switch (i3) {
            case 0:
                if (this.f8445c) {
                    view.setVisibility(0);
                }
                break;
            default:
                WeakHashMap weakHashMap = a1.f9068a;
                if (i0.h(view) && view.getLayerType() == 0) {
                    this.f8445c = true;
                    view.setLayerType(2, null);
                    break;
                }
                break;
        }
    }

    public e(View view) {
        this.f8443a = 1;
        this.f8445c = false;
        this.f8444b = view;
    }
}
