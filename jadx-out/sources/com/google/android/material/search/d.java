package com.google.android.material.search;

import android.view.View;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.d0;
import com.google.android.material.internal.f0;
import com.google.android.material.internal.g0;
import n0.g2;
import n0.y;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements f0, y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchView f4717a;

    public /* synthetic */ d(SearchView searchView) {
        this.f4717a = searchView;
    }

    @Override // n0.y
    public g2 g(View view, g2 g2Var) {
        SearchView.a(this.f4717a, g2Var);
        return g2Var;
    }

    @Override // com.google.android.material.internal.f0
    public g2 t(View view, g2 g2Var, g0 g0Var) {
        MaterialToolbar materialToolbar = this.f4717a.f4687g;
        boolean zL = d0.l(materialToolbar);
        materialToolbar.setPadding(g2Var.b() + (zL ? g0Var.f4511c : g0Var.f4509a), g0Var.f4510b, g2Var.c() + (zL ? g0Var.f4509a : g0Var.f4511c), g0Var.f4512d);
        return g2Var;
    }
}
