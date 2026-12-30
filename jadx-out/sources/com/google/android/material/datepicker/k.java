package com.google.android.material.datepicker;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.yscoco.kanha.R;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class k extends BaseAdapter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f4304d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f4305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4307c;

    static {
        f4304d = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public k() {
        Calendar calendarG = e0.g(null);
        this.f4305a = calendarG;
        this.f4306b = calendarG.getMaximum(7);
        this.f4307c = calendarG.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f4306b;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i3) {
        int i6 = this.f4306b;
        if (i3 >= i6) {
            return null;
        }
        int i7 = i3 + this.f4307c;
        if (i7 > i6) {
            i7 -= i6;
        }
        return Integer.valueOf(i7);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i3) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public final View getView(int i3, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        int i6 = i3 + this.f4307c;
        int i7 = this.f4306b;
        if (i6 > i7) {
            i6 -= i7;
        }
        Calendar calendar = this.f4305a;
        calendar.set(7, i6);
        textView.setText(calendar.getDisplayName(7, f4304d, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R.string.mtrl_picker_day_of_week_column_header), calendar.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public k(int i3) {
        Calendar calendarG = e0.g(null);
        this.f4305a = calendarG;
        this.f4306b = calendarG.getMaximum(7);
        this.f4307c = i3;
    }
}
