package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class n extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f4732a;

    public n(q qVar) {
        this.f4732a = qVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        q qVar = this.f4732a;
        qVar.f4737c.setVisibility(8);
        if (!qVar.f4735a.c()) {
            qVar.f4735a.b();
        }
        qVar.f4735a.setTransitionState(SearchView.TransitionState.f4709b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f4732a.f4735a.setTransitionState(SearchView.TransitionState.f4708a);
    }
}
