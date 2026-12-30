package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class o extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f4733a;

    public o(q qVar) {
        this.f4733a = qVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        q qVar = this.f4733a;
        if (!qVar.f4735a.c()) {
            qVar.f4735a.d();
        }
        qVar.f4735a.setTransitionState(SearchView.TransitionState.f4711d);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        q qVar = this.f4733a;
        qVar.f4737c.setVisibility(0);
        qVar.f4735a.setTransitionState(SearchView.TransitionState.f4710c);
    }
}
