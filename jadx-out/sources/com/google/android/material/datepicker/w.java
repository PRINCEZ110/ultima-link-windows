package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class w implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f4357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f4358b;

    public w(y yVar, MaterialCalendarGridView materialCalendarGridView) {
        this.f4358b = yVar;
        this.f4357a = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i3, long j2) {
        MaterialCalendarGridView materialCalendarGridView = this.f4357a;
        v vVarA = materialCalendarGridView.a();
        if (i3 < vVarA.a() || i3 > vVarA.c()) {
            return;
        }
        n nVar = this.f4358b.f4364d;
        long jLongValue = materialCalendarGridView.a().getItem(i3).longValue();
        MaterialCalendar materialCalendar = nVar.f4311a;
        if (materialCalendar.f4245d.f4233c.q(jLongValue)) {
            materialCalendar.f4244c.H(jLongValue);
            Iterator it = materialCalendar.f4366a.iterator();
            while (it.hasNext()) {
                ((r) it.next()).b(materialCalendar.f4244c.A());
            }
            materialCalendar.f4250j.getAdapter().notifyDataSetChanged();
            RecyclerView recyclerView = materialCalendar.f4249i;
            if (recyclerView != null) {
                recyclerView.getAdapter().notifyDataSetChanged();
            }
        }
    }
}
