package com.google.android.material.bottomappbar;

import androidx.appcompat.widget.ActionMenuView;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActionMenuView f4058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f4060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f4061d;

    public f(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i3, boolean z4) {
        this.f4061d = bottomAppBar;
        this.f4058a = actionMenuView;
        this.f4059b = i3;
        this.f4060c = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = this.f4059b;
        boolean z4 = this.f4060c;
        BottomAppBar bottomAppBar = this.f4061d;
        ActionMenuView actionMenuView = this.f4058a;
        actionMenuView.setTranslationX(bottomAppBar.D(actionMenuView, i3, z4));
    }
}
