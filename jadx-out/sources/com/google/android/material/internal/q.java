package com.google.android.material.internal;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.u1;

/* JADX INFO: loaded from: classes.dex */
public final class q extends u1 {
    public final /* synthetic */ t f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(t tVar, NavigationMenuView navigationMenuView) {
        super(navigationMenuView);
        this.f = tVar;
    }

    @Override // androidx.recyclerview.widget.u1, n0.c
    public final void d(View view, o0.h hVar) {
        super.d(view, hVar);
        t tVar = this.f.f4529e.f4520d;
        int i3 = tVar.f4526b.getChildCount() == 0 ? 0 : 1;
        for (int i6 = 0; i6 < tVar.f4529e.f4517a.size(); i6++) {
            int itemViewType = tVar.f4529e.getItemViewType(i6);
            if (itemViewType == 0 || itemViewType == 1) {
                i3++;
            }
        }
        hVar.f9378a.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(i3, 1, false));
    }
}
