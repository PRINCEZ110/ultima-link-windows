package com.google.android.material.internal;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class k extends n0.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f4516e;
    public final /* synthetic */ l f;

    public k(l lVar, int i3, boolean z4) {
        this.f = lVar;
        this.f4515d = i3;
        this.f4516e = z4;
    }

    @Override // n0.c
    public final void d(View view, o0.h hVar) {
        this.f9077a.onInitializeAccessibilityNodeInfo(view, hVar.f9378a);
        t tVar = this.f.f4520d;
        int i3 = this.f4515d;
        int i6 = i3;
        for (int i7 = 0; i7 < i3; i7++) {
            if (tVar.f4529e.getItemViewType(i7) == 2) {
                i6--;
            }
        }
        if (tVar.f4526b.getChildCount() == 0) {
            i6--;
        }
        hVar.i(a5.e.a(i6, 1, 1, 1, this.f4516e, view.isSelected()));
    }
}
