package com.google.android.material.datepicker;

import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.s1;
import androidx.recyclerview.widget.t0;
import com.yscoco.kanha.R;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class y extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CalendarConstraints f4361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DateSelector f4362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DayViewDecorator f4363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f4364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4365e;

    public y(ContextThemeWrapper contextThemeWrapper, DateSelector dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator, n nVar) {
        Month month = calendarConstraints.f4231a;
        Month month2 = calendarConstraints.f4232b;
        Month month3 = calendarConstraints.f4234d;
        if (month.f4259a.compareTo(month3.f4259a) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (month3.f4259a.compareTo(month2.f4259a) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f4365e = (contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * v.f4350g) + (s.j(contextThemeWrapper, android.R.attr.windowFullscreen) ? contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0);
        this.f4361a = calendarConstraints;
        this.f4362b = dateSelector;
        this.f4363c = dayViewDecorator;
        this.f4364d = nVar;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.t0
    public final int getItemCount() {
        return this.f4361a.f4236g;
    }

    @Override // androidx.recyclerview.widget.t0
    public final long getItemId(int i3) {
        Calendar calendarC = e0.c(this.f4361a.f4231a.f4259a);
        calendarC.add(2, i3);
        return new Month(calendarC).f4259a.getTimeInMillis();
    }

    @Override // androidx.recyclerview.widget.t0
    public final void onBindViewHolder(s1 s1Var, int i3) {
        x xVar = (x) s1Var;
        CalendarConstraints calendarConstraints = this.f4361a;
        Calendar calendarC = e0.c(calendarConstraints.f4231a.f4259a);
        calendarC.add(2, i3);
        Month month = new Month(calendarC);
        xVar.f4359a.setText(month.e());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) xVar.f4360b.findViewById(R.id.month_grid);
        if (materialCalendarGridView.a() == null || !month.equals(materialCalendarGridView.a().f4352a)) {
            v vVar = new v(month, this.f4362b, calendarConstraints, this.f4363c);
            materialCalendarGridView.setNumColumns(month.f4262d);
            materialCalendarGridView.setAdapter((ListAdapter) vVar);
        } else {
            materialCalendarGridView.invalidate();
            v vVarA = materialCalendarGridView.a();
            DateSelector dateSelector = vVarA.f4353b;
            Iterator it = vVarA.f4354c.iterator();
            while (it.hasNext()) {
                vVarA.e(materialCalendarGridView, ((Long) it.next()).longValue());
            }
            if (dateSelector != null) {
                ArrayList arrayListX = dateSelector.x();
                int size = arrayListX.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayListX.get(i6);
                    i6++;
                    vVarA.e(materialCalendarGridView, ((Long) obj).longValue());
                }
                vVarA.f4354c = dateSelector.x();
            }
        }
        materialCalendarGridView.setOnItemClickListener(new w(this, materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.t0
    public final s1 onCreateViewHolder(ViewGroup viewGroup, int i3) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!s.j(viewGroup.getContext(), android.R.attr.windowFullscreen)) {
            return new x(linearLayout, false);
        }
        linearLayout.setLayoutParams(new e1(-1, this.f4365e));
        return new x(linearLayout, true);
    }
}
