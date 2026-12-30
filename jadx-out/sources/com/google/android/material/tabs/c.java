package com.google.android.material.tabs;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class c implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f4868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TabLayout.TabView f4869b;

    public c(TabLayout.TabView tabView, View view) {
        this.f4869b = tabView;
        this.f4868a = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i3, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        View view2 = this.f4868a;
        if (view2.getVisibility() == 0) {
            int i13 = TabLayout.TabView.f4851l;
            this.f4869b.c(view2);
        }
    }
}
