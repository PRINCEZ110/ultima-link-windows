package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class l implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f4309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendar f4310c;

    public /* synthetic */ l(MaterialCalendar materialCalendar, y yVar, int i3) {
        this.f4308a = i3;
        this.f4310c = materialCalendar;
        this.f4309b = yVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f4308a) {
            case 0:
                MaterialCalendar materialCalendar = this.f4310c;
                int iJ0 = ((LinearLayoutManager) materialCalendar.f4250j.getLayoutManager()).J0() - 1;
                if (iJ0 >= 0) {
                    Calendar calendarC = e0.c(this.f4309b.f4361a.f4231a.f4259a);
                    calendarC.add(2, iJ0);
                    materialCalendar.h(new Month(calendarC));
                }
                break;
            default:
                MaterialCalendar materialCalendar2 = this.f4310c;
                int iI0 = ((LinearLayoutManager) materialCalendar2.f4250j.getLayoutManager()).I0() + 1;
                if (iI0 < materialCalendar2.f4250j.getAdapter().getItemCount()) {
                    Calendar calendarC2 = e0.c(this.f4309b.f4361a.f4231a.f4259a);
                    calendarC2.add(2, iI0);
                    materialCalendar2.h(new Month(calendarC2));
                }
                break;
        }
    }
}
