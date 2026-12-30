package com.google.android.material.internal;

import android.view.View;
import java.util.WeakHashMap;
import n0.a1;
import n0.g2;
import n0.j0;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f4505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f4506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f4507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2.b f4508d;

    public e0(boolean z4, boolean z6, boolean z7, a2.b bVar) {
        this.f4505a = z4;
        this.f4506b = z6;
        this.f4507c = z7;
        this.f4508d = bVar;
    }

    @Override // com.google.android.material.internal.f0
    public final g2 t(View view, g2 g2Var, g0 g0Var) {
        if (this.f4505a) {
            g0Var.f4512d = g2Var.a() + g0Var.f4512d;
        }
        boolean zL = d0.l(view);
        if (this.f4506b) {
            if (zL) {
                g0Var.f4511c = g2Var.b() + g0Var.f4511c;
            } else {
                g0Var.f4509a = g2Var.b() + g0Var.f4509a;
            }
        }
        if (this.f4507c) {
            if (zL) {
                g0Var.f4509a = g2Var.c() + g0Var.f4509a;
            } else {
                g0Var.f4511c = g2Var.c() + g0Var.f4511c;
            }
        }
        int i3 = g0Var.f4509a;
        int i6 = g0Var.f4510b;
        int i7 = g0Var.f4511c;
        int i8 = g0Var.f4512d;
        WeakHashMap weakHashMap = a1.f9068a;
        j0.k(view, i3, i6, i7, i8);
        this.f4508d.t(view, g2Var, g0Var);
        return g2Var;
    }
}
