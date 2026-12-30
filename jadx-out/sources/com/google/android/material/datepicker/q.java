package com.google.android.material.datepicker;

import android.view.View;
import androidx.fragment.app.Fragment;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class q implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Fragment f4319b;

    public /* synthetic */ q(Fragment fragment, int i3) {
        this.f4318a = i3;
        this.f4319b = fragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f4318a) {
            case 0:
                s sVar = (s) this.f4319b;
                Iterator it = sVar.f4322a.iterator();
                if (!it.hasNext()) {
                    sVar.dismiss();
                    return;
                } else {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    sVar.h().getClass();
                    throw null;
                }
            case 1:
                s sVar2 = (s) this.f4319b;
                Iterator it2 = sVar2.f4323b.iterator();
                while (it2.hasNext()) {
                    ((View.OnClickListener) it2.next()).onClick(view);
                }
                sVar2.dismiss();
                return;
            case 2:
                s sVar3 = (s) this.f4319b;
                sVar3.f4342w.setEnabled(sVar3.h().t());
                sVar3.f4340u.toggle();
                sVar3.l(sVar3.f4340u);
                sVar3.k();
                return;
            default:
                MaterialCalendar materialCalendar = (MaterialCalendar) this.f4319b;
                MaterialCalendar.CalendarSelector calendarSelector = materialCalendar.f4247g;
                MaterialCalendar.CalendarSelector calendarSelector2 = MaterialCalendar.CalendarSelector.f4254a;
                MaterialCalendar.CalendarSelector calendarSelector3 = MaterialCalendar.CalendarSelector.f4255b;
                if (calendarSelector == calendarSelector3) {
                    materialCalendar.i(calendarSelector2);
                    return;
                } else {
                    if (calendarSelector == calendarSelector2) {
                        materialCalendar.i(calendarSelector3);
                        return;
                    }
                    return;
                }
        }
    }
}
