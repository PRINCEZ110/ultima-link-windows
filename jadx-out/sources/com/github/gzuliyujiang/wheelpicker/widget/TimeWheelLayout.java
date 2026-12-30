package com.github.gzuliyujiang.wheelpicker.widget;

import a2.b;
import a2.c;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.github.gzuliyujiang.wheelpicker.entity.TimeEntity;
import com.github.gzuliyujiang.wheelview.widget.NumberWheelView;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import com.yscoco.kanha.R;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import q2.a;
import r2.h;
import r2.i;
import r2.j;
import y4.f;
import z2.e;

/* JADX INFO: loaded from: classes.dex */
public class TimeWheelLayout extends BaseWheelLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public NumberWheelView f3309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public NumberWheelView f3310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public NumberWheelView f3311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f3312e;
    public TextView f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f3313g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WheelView f3314h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TimeEntity f3315i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TimeEntity f3316j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer f3317k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Integer f3318l;
    public Integer m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3319n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3320o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f3321p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f3322q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f3323r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3324s;

    public TimeWheelLayout(Context context) {
        super(context);
        this.f3321p = 1;
        this.f3322q = 1;
        this.f3323r = 1;
        this.f3324s = true;
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout, v2.a
    public final void a(WheelView wheelView, int i3) {
        int id = wheelView.getId();
        if (id == R.id.wheel_picker_time_hour_wheel) {
            this.f3310c.setEnabled(i3 == 0);
            this.f3311d.setEnabled(i3 == 0);
        } else if (id == R.id.wheel_picker_time_minute_wheel) {
            this.f3309b.setEnabled(i3 == 0);
            this.f3311d.setEnabled(i3 == 0);
        } else if (id == R.id.wheel_picker_time_second_wheel) {
            this.f3309b.setEnabled(i3 == 0);
            this.f3310c.setEnabled(i3 == 0);
        }
    }

    @Override // v2.a
    public final void d(WheelView wheelView, int i3) {
        int id = wheelView.getId();
        if (id == R.id.wheel_picker_time_hour_wheel) {
            Integer num = (Integer) this.f3309b.j(i3);
            this.f3317k = num;
            if (this.f3324s) {
                this.f3318l = null;
                this.m = null;
            }
            k(num.intValue());
            return;
        }
        if (id != R.id.wheel_picker_time_minute_wheel) {
            if (id == R.id.wheel_picker_time_second_wheel) {
                this.m = (Integer) this.f3311d.j(i3);
                return;
            } else {
                if (id == R.id.wheel_picker_time_meridiem_wheel) {
                    this.f3319n = "AM".equalsIgnoreCase((String) this.f3314h.j(i3));
                    return;
                }
                return;
            }
        }
        this.f3318l = (Integer) this.f3310c.j(i3);
        if (this.f3324s) {
            this.m = null;
        }
        if (this.m == null) {
            this.m = 0;
        }
        this.f3311d.p(0, 59, this.f3323r);
        this.f3311d.setDefaultValue(this.m);
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout
    public final void g(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f9915g);
        setTimeMode(typedArrayObtainStyledAttributes.getInt(3, 0));
        String string = typedArrayObtainStyledAttributes.getString(0);
        String string2 = typedArrayObtainStyledAttributes.getString(1);
        String string3 = typedArrayObtainStyledAttributes.getString(2);
        typedArrayObtainStyledAttributes.recycle();
        this.f3312e.setText(string);
        this.f.setText(string2);
        this.f3313g.setText(string3);
        setTimeFormatter(new c(25, this));
    }

    public final TimeEntity getEndValue() {
        return this.f3316j;
    }

    public final TextView getHourLabelView() {
        return this.f3312e;
    }

    public final NumberWheelView getHourWheelView() {
        return this.f3309b;
    }

    @Deprecated
    public final TextView getMeridiemLabelView() {
        throw new UnsupportedOperationException("Use getMeridiemWheelView instead");
    }

    public final WheelView getMeridiemWheelView() {
        return this.f3314h;
    }

    public final TextView getMinuteLabelView() {
        return this.f;
    }

    public final NumberWheelView getMinuteWheelView() {
        return this.f3310c;
    }

    public final TextView getSecondLabelView() {
        return this.f3313g;
    }

    public final NumberWheelView getSecondWheelView() {
        return this.f3311d;
    }

    public final int getSelectedHour() {
        int iIntValue = ((Integer) this.f3309b.getCurrentItem()).intValue();
        if (!l()) {
            return iIntValue;
        }
        if (iIntValue == 0) {
            iIntValue = 24;
        }
        return iIntValue > 12 ? iIntValue - 12 : iIntValue;
    }

    public final int getSelectedMinute() {
        return ((Integer) this.f3310c.getCurrentItem()).intValue();
    }

    public final int getSelectedSecond() {
        int i3 = this.f3320o;
        if (i3 == 2 || i3 == 0) {
            return 0;
        }
        return ((Integer) this.f3311d.getCurrentItem()).intValue();
    }

    public final TimeEntity getStartValue() {
        return this.f3315i;
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout
    public final void h(Context context) {
        this.f3309b = (NumberWheelView) findViewById(R.id.wheel_picker_time_hour_wheel);
        this.f3310c = (NumberWheelView) findViewById(R.id.wheel_picker_time_minute_wheel);
        this.f3311d = (NumberWheelView) findViewById(R.id.wheel_picker_time_second_wheel);
        this.f3312e = (TextView) findViewById(R.id.wheel_picker_time_hour_label);
        this.f = (TextView) findViewById(R.id.wheel_picker_time_minute_label);
        this.f3313g = (TextView) findViewById(R.id.wheel_picker_time_second_label);
        this.f3314h = (WheelView) findViewById(R.id.wheel_picker_time_meridiem_wheel);
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout
    public final int i() {
        return R.layout.wheel_picker_time;
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout
    public final List j() {
        return Arrays.asList(this.f3309b, this.f3310c, this.f3311d, this.f3314h);
    }

    public final void k(int i3) {
        int iB;
        int iB2;
        if (i3 == this.f3315i.a() && i3 == this.f3316j.a()) {
            iB = this.f3315i.b();
            iB2 = this.f3316j.b();
        } else {
            if (i3 == this.f3315i.a()) {
                iB = this.f3315i.b();
            } else if (i3 == this.f3316j.a()) {
                iB2 = this.f3316j.b();
                iB = 0;
            } else {
                iB = 0;
            }
            iB2 = 59;
        }
        Integer num = this.f3318l;
        if (num == null) {
            this.f3318l = Integer.valueOf(iB);
        } else {
            int iMax = Math.max(num.intValue(), iB);
            this.f3318l = Integer.valueOf(iMax);
            this.f3318l = Integer.valueOf(Math.min(iMax, iB2));
        }
        this.f3310c.p(iB, iB2, this.f3322q);
        this.f3310c.setDefaultValue(this.f3318l);
        if (this.m == null) {
            this.m = 0;
        }
        this.f3311d.p(0, 59, this.f3323r);
        this.f3311d.setDefaultValue(this.m);
    }

    public final boolean l() {
        int i3 = this.f3320o;
        return i3 == 2 || i3 == 3;
    }

    public final void m(TimeEntity timeEntity, TimeEntity timeEntity2, TimeEntity timeEntity3) {
        if (timeEntity == null) {
            timeEntity = TimeEntity.d(l() ? 1 : 0, 0, 0);
        }
        if (timeEntity2 == null) {
            timeEntity2 = TimeEntity.d(l() ? 12 : 23, 59, 59);
        }
        if (timeEntity2.e() < timeEntity.e()) {
            throw new IllegalArgumentException("Ensure the start time is less than the time date");
        }
        this.f3315i = timeEntity;
        this.f3316j = timeEntity2;
        if (timeEntity3 == null) {
            timeEntity3 = timeEntity;
        }
        this.f3319n = timeEntity3.a() < 12 || timeEntity3.a() == 24;
        int iA = timeEntity3.a();
        if (l()) {
            int i3 = iA != 0 ? iA : 24;
            iA = i3 > 12 ? i3 - 12 : i3;
        }
        this.f3317k = Integer.valueOf(iA);
        this.f3318l = Integer.valueOf(timeEntity3.b());
        this.m = Integer.valueOf(timeEntity3.c());
        int iMin = Math.min(this.f3315i.a(), this.f3316j.a());
        int iMax = Math.max(this.f3315i.a(), this.f3316j.a());
        boolean zL = l();
        int i6 = l() ? 12 : 23;
        int iMax2 = Math.max(zL ? 1 : 0, iMin);
        int iMin2 = Math.min(i6, iMax);
        Integer num = this.f3317k;
        if (num == null) {
            this.f3317k = Integer.valueOf(iMax2);
        } else {
            int iMax3 = Math.max(num.intValue(), iMax2);
            this.f3317k = Integer.valueOf(iMax3);
            this.f3317k = Integer.valueOf(Math.min(iMax3, iMin2));
        }
        this.f3309b.p(iMax2, iMin2, this.f3321p);
        this.f3309b.setDefaultValue(this.f3317k);
        k(this.f3317k.intValue());
        this.f3314h.setDefaultValue(this.f3319n ? "AM" : "PM");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i3) {
        super.onVisibilityChanged(view, i3);
        if (i3 == 0 && this.f3315i == null && this.f3316j == null) {
            TimeEntity timeEntityD = TimeEntity.d(0, 0, 0);
            TimeEntity timeEntityD2 = TimeEntity.d(23, 59, 59);
            Calendar calendar = Calendar.getInstance();
            m(timeEntityD, timeEntityD2, TimeEntity.d(calendar.get(11), calendar.get(12), calendar.get(13)));
        }
    }

    public void setDefaultValue(TimeEntity timeEntity) {
        m(this.f3315i, this.f3316j, timeEntity);
    }

    public void setResetWhenLinkage(boolean z4) {
        this.f3324s = z4;
    }

    public void setTimeFormatter(j jVar) {
        if (jVar == null) {
            return;
        }
        this.f3309b.setFormatter(new b(29, jVar));
        this.f3310c.setFormatter(new f(jVar));
        this.f3311d.setFormatter(new e(jVar));
    }

    public void setTimeMode(int i3) {
        this.f3320o = i3;
        this.f3309b.setVisibility(0);
        this.f3312e.setVisibility(0);
        this.f3310c.setVisibility(0);
        this.f.setVisibility(0);
        this.f3311d.setVisibility(0);
        this.f3313g.setVisibility(0);
        this.f3314h.setVisibility(8);
        if (i3 == -1) {
            this.f3309b.setVisibility(8);
            this.f3312e.setVisibility(8);
            this.f3310c.setVisibility(8);
            this.f.setVisibility(8);
            this.f3311d.setVisibility(8);
            this.f3313g.setVisibility(8);
            this.f3320o = i3;
            return;
        }
        if (i3 == 2 || i3 == 0) {
            this.f3311d.setVisibility(8);
            this.f3313g.setVisibility(8);
        }
        if (l()) {
            this.f3314h.setVisibility(0);
            this.f3314h.setData(Arrays.asList("AM", "PM"));
        }
    }

    public TimeWheelLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3321p = 1;
        this.f3322q = 1;
        this.f3323r = 1;
        this.f3324s = true;
    }

    public TimeWheelLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f3321p = 1;
        this.f3322q = 1;
        this.f3323r = 1;
        this.f3324s = true;
    }

    public void setOnTimeMeridiemSelectedListener(h hVar) {
    }

    public void setOnTimeSelectedListener(i iVar) {
    }
}
