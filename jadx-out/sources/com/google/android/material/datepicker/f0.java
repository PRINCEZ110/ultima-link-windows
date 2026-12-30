package com.google.android.material.datepicker;

import android.view.View;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class f0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0 f4292b;

    public f0(h0 h0Var, int i3) {
        this.f4292b = h0Var;
        this.f4291a = i3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MaterialCalendar materialCalendar = this.f4292b.f4296a;
        Month monthA = Month.a(this.f4291a, materialCalendar.f.f4260b);
        CalendarConstraints calendarConstraints = materialCalendar.f4245d;
        Month month = calendarConstraints.f4232b;
        Month month2 = calendarConstraints.f4231a;
        Calendar calendar = monthA.f4259a;
        if (calendar.compareTo(month2.f4259a) < 0) {
            monthA = month2;
        } else if (calendar.compareTo(month.f4259a) > 0) {
            monthA = month;
        }
        materialCalendar.h(monthA);
        materialCalendar.i(MaterialCalendar.CalendarSelector.f4254a);
    }
}
