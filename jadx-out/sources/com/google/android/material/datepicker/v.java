package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.yscoco.kanha.R;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class v extends BaseAdapter {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f4350g = e0.g(null).getMaximum(4);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f4351h = (e0.g(null).getMaximum(7) + e0.g(null).getMaximum(5)) - 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Month f4352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DateSelector f4353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Collection f4354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f4355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CalendarConstraints f4356e;
    public final DayViewDecorator f;

    public v(Month month, DateSelector dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        this.f4352a = month;
        this.f4353b = dateSelector;
        this.f4356e = calendarConstraints;
        this.f = dayViewDecorator;
        this.f4354c = dateSelector.x();
    }

    public final int a() {
        int firstDayOfWeek = this.f4356e.f4235e;
        Month month = this.f4352a;
        Calendar calendar = month.f4259a;
        int i3 = calendar.get(7);
        if (firstDayOfWeek <= 0) {
            firstDayOfWeek = calendar.getFirstDayOfWeek();
        }
        int i6 = i3 - firstDayOfWeek;
        return i6 < 0 ? i6 + month.f4262d : i6;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i3) {
        if (i3 < a() || i3 > c()) {
            return null;
        }
        int iA = (i3 - a()) + 1;
        Calendar calendarC = e0.c(this.f4352a.f4259a);
        calendarC.set(5, iA);
        return Long.valueOf(calendarC.getTimeInMillis());
    }

    public final int c() {
        return (a() + this.f4352a.f4263e) - 1;
    }

    public final void d(TextView textView, long j2, int i3) {
        boolean z4;
        boolean z6;
        androidx.recyclerview.widget.b bVar;
        Object obj;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        boolean z7 = true;
        boolean z8 = e0.f().getTimeInMillis() == j2;
        DateSelector dateSelector = this.f4353b;
        ArrayList arrayListN = dateSelector.n();
        int size = arrayListN.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                z4 = false;
                break;
            }
            Object obj2 = arrayListN.get(i6);
            i6++;
            Object obj3 = ((m0.c) obj2).f8950a;
            if (obj3 != null && ((Long) obj3).longValue() == j2) {
                z4 = true;
                break;
            }
        }
        ArrayList arrayListN2 = dateSelector.n();
        int size2 = arrayListN2.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size2) {
                z6 = false;
                break;
            }
            Object obj4 = arrayListN2.get(i7);
            i7++;
            Object obj5 = ((m0.c) obj4).f8951b;
            if (obj5 != null && ((Long) obj5).longValue() == j2) {
                z6 = true;
                break;
            }
        }
        Calendar calendarF = e0.f();
        Calendar calendarG = e0.g(null);
        calendarG.setTimeInMillis(j2);
        String str = calendarF.get(1) == calendarG.get(1) ? e0.b("MMMEd", Locale.getDefault()).format(new Date(j2)) : e0.b("yMMMEd", Locale.getDefault()).format(new Date(j2));
        if (z8) {
            str = String.format(context.getString(R.string.mtrl_picker_today_description), str);
        }
        if (z4) {
            str = String.format(context.getString(R.string.mtrl_picker_start_date_description), str);
        } else if (z6) {
            str = String.format(context.getString(R.string.mtrl_picker_end_date_description), str);
        }
        textView.setContentDescription(str);
        if (this.f4356e.f4233c.q(j2)) {
            textView.setEnabled(true);
            ArrayList arrayListX = dateSelector.x();
            int size3 = arrayListX.size();
            int i8 = 0;
            do {
                if (i8 >= size3) {
                    z7 = false;
                    break;
                } else {
                    obj = arrayListX.get(i8);
                    i8++;
                }
            } while (e0.a(j2) != e0.a(((Long) obj).longValue()));
            textView.setSelected(z7);
            if (z7) {
                bVar = (androidx.recyclerview.widget.b) this.f4355d.f4284b;
            } else {
                bVar = e0.f().getTimeInMillis() == j2 ? (androidx.recyclerview.widget.b) this.f4355d.f4285c : (androidx.recyclerview.widget.b) this.f4355d.f4283a;
            }
        } else {
            textView.setEnabled(false);
            bVar = (androidx.recyclerview.widget.b) this.f4355d.f4288g;
        }
        if (this.f == null || i3 == -1) {
            bVar.m(textView);
            return;
        }
        int i9 = this.f4352a.f4261c;
        bVar.m(textView);
        textView.setCompoundDrawables(null, null, null, null);
        textView.setContentDescription(str);
    }

    public final void e(MaterialCalendarGridView materialCalendarGridView, long j2) {
        Month monthC = Month.c(j2);
        Month month = this.f4352a;
        if (monthC.equals(month)) {
            Calendar calendarC = e0.c(month.f4259a);
            calendarC.setTimeInMillis(j2);
            int i3 = calendarC.get(5);
            d((TextView) materialCalendarGridView.getChildAt((materialCalendarGridView.a().a() + (i3 - 1)) - materialCalendarGridView.getFirstVisiblePosition()), j2, i3);
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return f4351h;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i3) {
        return i3 / this.f4352a.f4262d;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d  */
    @Override // android.widget.Adapter
    public final View getView(int i3, View view, ViewGroup viewGroup) {
        int i6;
        Context context = viewGroup.getContext();
        if (this.f4355d == null) {
            this.f4355d = new c(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int iA = i3 - a();
        if (iA >= 0) {
            Month month = this.f4352a;
            if (iA >= month.f4263e) {
                textView.setVisibility(8);
                textView.setEnabled(false);
                i6 = -1;
            } else {
                i6 = iA + 1;
                textView.setTag(month);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i6)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
            i6 = -1;
        }
        Long item = getItem(i3);
        if (item == null) {
            return textView;
        }
        d(textView, item.longValue(), i6);
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
