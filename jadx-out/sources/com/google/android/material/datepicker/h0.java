package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.s1;
import androidx.recyclerview.widget.t0;
import com.yscoco.kanha.R;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialCalendar f4296a;

    public h0(MaterialCalendar materialCalendar) {
        this.f4296a = materialCalendar;
    }

    @Override // androidx.recyclerview.widget.t0
    public final int getItemCount() {
        return this.f4296a.f4245d.f;
    }

    @Override // androidx.recyclerview.widget.t0
    public final void onBindViewHolder(s1 s1Var, int i3) {
        g0 g0Var = (g0) s1Var;
        MaterialCalendar materialCalendar = this.f4296a;
        int i6 = materialCalendar.f4245d.f4231a.f4261c + i3;
        g0Var.f4293a.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(i6)));
        TextView textView = g0Var.f4293a;
        Context context = textView.getContext();
        textView.setContentDescription(e0.f().get(1) == i6 ? String.format(context.getString(R.string.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i6)) : String.format(context.getString(R.string.mtrl_picker_navigate_to_year_description), Integer.valueOf(i6)));
        c cVar = materialCalendar.f4248h;
        Calendar calendarF = e0.f();
        androidx.recyclerview.widget.b bVar = (androidx.recyclerview.widget.b) (calendarF.get(1) == i6 ? cVar.f : cVar.f4286d);
        ArrayList arrayListX = materialCalendar.f4244c.x();
        int size = arrayListX.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayListX.get(i7);
            i7++;
            calendarF.setTimeInMillis(((Long) obj).longValue());
            if (calendarF.get(1) == i6) {
                bVar = (androidx.recyclerview.widget.b) cVar.f4287e;
            }
        }
        bVar.m(textView);
        textView.setOnClickListener(new f0(this, i6));
    }

    @Override // androidx.recyclerview.widget.t0
    public final s1 onCreateViewHolder(ViewGroup viewGroup, int i3) {
        return new g0((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }
}
