package com.google.android.material.datepicker;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p1;

/* JADX INFO: loaded from: classes.dex */
public final class m extends LinearLayoutManager {
    public final /* synthetic */ int E;
    public final /* synthetic */ MaterialCalendar F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(MaterialCalendar materialCalendar, int i3, int i6) {
        super(i3);
        this.F = materialCalendar;
        this.E = i6;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final void v0(RecyclerView recyclerView, int i3) {
        c0 c0Var = new c0(recyclerView.getContext());
        c0Var.f2186a = i3;
        w0(c0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void y0(p1 p1Var, int[] iArr) {
        int i3 = this.E;
        MaterialCalendar materialCalendar = this.F;
        if (i3 == 0) {
            iArr[0] = materialCalendar.f4250j.getWidth();
            iArr[1] = materialCalendar.f4250j.getWidth();
        } else {
            iArr[0] = materialCalendar.f4250j.getHeight();
            iArr[1] = materialCalendar.f4250j.getHeight();
        }
    }
}
