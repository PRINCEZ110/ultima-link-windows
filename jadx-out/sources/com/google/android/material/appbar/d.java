package com.google.android.material.appbar;

import android.view.View;
import o0.t;

/* JADX INFO: loaded from: classes.dex */
public final class d implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f3985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f3986b;

    public d(AppBarLayout appBarLayout, boolean z4) {
        this.f3985a = appBarLayout;
        this.f3986b = z4;
    }

    @Override // o0.t
    public final boolean b(View view) {
        this.f3985a.setExpanded(this.f3986b);
        return true;
    }
}
