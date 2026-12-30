package com.google.android.material.bottomappbar;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes.dex */
public final class d extends u3.f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f4051n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f4052o;

    public d(BottomAppBar bottomAppBar, int i3) {
        this.f4052o = bottomAppBar;
        this.f4051n = i3;
    }

    @Override // u3.f
    public final void K(FloatingActionButton floatingActionButton) {
        int i3 = BottomAppBar.f4022v0;
        floatingActionButton.setTranslationX(this.f4052o.E(this.f4051n));
        floatingActionButton.l(new c(), true);
    }
}
