package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f1726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f1727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f1728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f1729e;

    public d(ViewGroup viewGroup, View view, boolean z4, n1 n1Var, h hVar) {
        this.f1725a = viewGroup;
        this.f1726b = view;
        this.f1727c = z4;
        this.f1728d = n1Var;
        this.f1729e = hVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.f1725a;
        View view = this.f1726b;
        viewGroup.endViewTransition(view);
        if (this.f1727c) {
            this.f1728d.f1800a.a(view);
        }
        this.f1729e.a();
    }
}
