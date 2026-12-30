package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class p extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f4734a;

    public p(q qVar) {
        this.f4734a = qVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        q qVar = this.f4734a;
        qVar.f4737c.setVisibility(8);
        if (!qVar.f4735a.c()) {
            qVar.f4735a.b();
        }
        qVar.f4735a.setTransitionState(SearchView.TransitionState.f4709b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f4734a.f4735a.setTransitionState(SearchView.TransitionState.f4708a);
    }
}
