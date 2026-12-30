package com.google.android.material.appbar;

import android.view.View;
import android.widget.ScrollView;
import o0.h;

/* JADX INFO: loaded from: classes.dex */
public final class b extends n0.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout.BaseBehavior f3979d;

    public b(AppBarLayout.BaseBehavior baseBehavior) {
        this.f3979d = baseBehavior;
    }

    @Override // n0.c
    public final void d(View view, h hVar) {
        this.f9077a.onInitializeAccessibilityNodeInfo(view, hVar.f9378a);
        hVar.o(this.f3979d.f3943o);
        hVar.h(ScrollView.class.getName());
    }
}
