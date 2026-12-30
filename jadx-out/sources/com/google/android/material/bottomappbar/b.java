package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f4050b;

    public /* synthetic */ b(BottomAppBar bottomAppBar, int i3) {
        this.f4049a = i3;
        this.f4050b = bottomAppBar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        int i3 = this.f4049a;
        BottomAppBar bottomAppBar = this.f4050b;
        switch (i3) {
            case 1:
                int i6 = BottomAppBar.f4022v0;
                bottomAppBar.f4023a0 = null;
                break;
            case 2:
                int i7 = BottomAppBar.f4022v0;
                bottomAppBar.f4035n0 = false;
                bottomAppBar.f4024b0 = null;
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i3 = this.f4049a;
        BottomAppBar bottomAppBar = this.f4050b;
        switch (i3) {
            case 0:
                if (!bottomAppBar.f4035n0) {
                    bottomAppBar.G(bottomAppBar.f4025c0, bottomAppBar.f4036o0);
                }
                break;
            case 1:
                int i6 = BottomAppBar.f4022v0;
                break;
            case 2:
                int i7 = BottomAppBar.f4022v0;
                break;
            default:
                bottomAppBar.t0.onAnimationStart(animator);
                View viewC = bottomAppBar.C();
                FloatingActionButton floatingActionButton = viewC instanceof FloatingActionButton ? (FloatingActionButton) viewC : null;
                if (floatingActionButton != null) {
                    floatingActionButton.setTranslationX(bottomAppBar.getFabTranslationX());
                }
                break;
        }
    }
}
