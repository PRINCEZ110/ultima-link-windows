package com.google.android.material.datepicker;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g1;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class p extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f4315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialButton f4316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendar f4317c;

    public p(MaterialCalendar materialCalendar, y yVar, MaterialButton materialButton) {
        this.f4317c = materialCalendar;
        this.f4315a = yVar;
        this.f4316b = materialButton;
    }

    @Override // androidx.recyclerview.widget.g1
    public final void a(RecyclerView recyclerView, int i3) {
        if (i3 == 0) {
            recyclerView.announceForAccessibility(this.f4316b.getText());
        }
    }

    @Override // androidx.recyclerview.widget.g1
    public final void b(RecyclerView recyclerView, int i3, int i6) {
        CalendarConstraints calendarConstraints = this.f4315a.f4361a;
        MaterialCalendar materialCalendar = this.f4317c;
        int iI0 = i3 < 0 ? ((LinearLayoutManager) materialCalendar.f4250j.getLayoutManager()).I0() : ((LinearLayoutManager) materialCalendar.f4250j.getLayoutManager()).J0();
        Calendar calendarC = e0.c(calendarConstraints.f4231a.f4259a);
        calendarC.add(2, iI0);
        materialCalendar.f = new Month(calendarC);
        Calendar calendarC2 = e0.c(calendarConstraints.f4231a.f4259a);
        calendarC2.add(2, iI0);
        this.f4316b.setText(new Month(calendarC2).e());
    }
}
