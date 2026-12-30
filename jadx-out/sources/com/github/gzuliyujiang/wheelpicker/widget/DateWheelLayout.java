package com.github.gzuliyujiang.wheelpicker.widget;

import a2.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.github.gzuliyujiang.wheelpicker.entity.DateEntity;
import com.github.gzuliyujiang.wheelview.widget.NumberWheelView;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import com.yscoco.kanha.R;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import q2.a;
import r2.c;

/* JADX INFO: loaded from: classes.dex */
public class DateWheelLayout extends BaseWheelLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public NumberWheelView f3284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public NumberWheelView f3285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public NumberWheelView f3286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f3287e;
    public TextView f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f3288g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public DateEntity f3289h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public DateEntity f3290i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Integer f3291j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer f3292k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Integer f3293l;
    public boolean m;

    public DateWheelLayout(Context context) {
        super(context);
        this.m = true;
    }

    public static int m(int i3, int i6) {
        if (i6 == 1) {
            return 31;
        }
        if (i6 != 2) {
            return (i6 == 3 || i6 == 5 || i6 == 10 || i6 == 12 || i6 == 7 || i6 == 8) ? 31 : 30;
        }
        if (i3 <= 0) {
            return 29;
        }
        return ((i3 % 4 != 0 || i3 % 100 == 0) && i3 % 400 != 0) ? 28 : 29;
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout, v2.a
    public final void a(WheelView wheelView, int i3) {
        int id = wheelView.getId();
        if (id == R.id.wheel_picker_date_year_wheel) {
            this.f3285c.setEnabled(i3 == 0);
            this.f3286d.setEnabled(i3 == 0);
        } else if (id == R.id.wheel_picker_date_month_wheel) {
            this.f3284b.setEnabled(i3 == 0);
            this.f3286d.setEnabled(i3 == 0);
        } else if (id == R.id.wheel_picker_date_day_wheel) {
            this.f3284b.setEnabled(i3 == 0);
            this.f3285c.setEnabled(i3 == 0);
        }
    }

    @Override // v2.a
    public final void d(WheelView wheelView, int i3) {
        int id = wheelView.getId();
        if (id == R.id.wheel_picker_date_year_wheel) {
            Integer num = (Integer) this.f3284b.j(i3);
            this.f3291j = num;
            if (this.m) {
                this.f3292k = null;
                this.f3293l = null;
            }
            l(num.intValue());
            return;
        }
        if (id != R.id.wheel_picker_date_month_wheel) {
            if (id == R.id.wheel_picker_date_day_wheel) {
                this.f3293l = (Integer) this.f3286d.j(i3);
            }
        } else {
            this.f3292k = (Integer) this.f3285c.j(i3);
            if (this.m) {
                this.f3293l = null;
            }
            k(this.f3291j.intValue(), this.f3292k.intValue());
        }
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout
    public final void g(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f9911b);
        setDateMode(typedArrayObtainStyledAttributes.getInt(0, 0));
        String string = typedArrayObtainStyledAttributes.getString(3);
        String string2 = typedArrayObtainStyledAttributes.getString(2);
        String string3 = typedArrayObtainStyledAttributes.getString(1);
        typedArrayObtainStyledAttributes.recycle();
        this.f3287e.setText(string);
        this.f.setText(string2);
        this.f3288g.setText(string3);
        setDateFormatter(new s2.a());
    }

    public final TextView getDayLabelView() {
        return this.f3288g;
    }

    public final NumberWheelView getDayWheelView() {
        return this.f3286d;
    }

    public final DateEntity getEndValue() {
        return this.f3290i;
    }

    public final TextView getMonthLabelView() {
        return this.f;
    }

    public final NumberWheelView getMonthWheelView() {
        return this.f3285c;
    }

    public final int getSelectedDay() {
        return ((Integer) this.f3286d.getCurrentItem()).intValue();
    }

    public final int getSelectedMonth() {
        return ((Integer) this.f3285c.getCurrentItem()).intValue();
    }

    public final int getSelectedYear() {
        return ((Integer) this.f3284b.getCurrentItem()).intValue();
    }

    public final DateEntity getStartValue() {
        return this.f3289h;
    }

    public final TextView getYearLabelView() {
        return this.f3287e;
    }

    public final NumberWheelView getYearWheelView() {
        return this.f3284b;
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout
    public final void h(Context context) {
        this.f3284b = (NumberWheelView) findViewById(R.id.wheel_picker_date_year_wheel);
        this.f3285c = (NumberWheelView) findViewById(R.id.wheel_picker_date_month_wheel);
        this.f3286d = (NumberWheelView) findViewById(R.id.wheel_picker_date_day_wheel);
        this.f3287e = (TextView) findViewById(R.id.wheel_picker_date_year_label);
        this.f = (TextView) findViewById(R.id.wheel_picker_date_month_label);
        this.f3288g = (TextView) findViewById(R.id.wheel_picker_date_day_label);
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout
    public final int i() {
        return R.layout.wheel_picker_date;
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout
    public final List j() {
        return Arrays.asList(this.f3284b, this.f3285c, this.f3286d);
    }

    public final void k(int i3, int i6) {
        int iA;
        int iA2;
        if (i3 == this.f3289h.c() && i6 == this.f3289h.b() && i3 == this.f3290i.c() && i6 == this.f3290i.b()) {
            iA2 = this.f3289h.a();
            iA = this.f3290i.a();
        } else if (i3 == this.f3289h.c() && i6 == this.f3289h.b()) {
            int iA3 = this.f3289h.a();
            iA = m(i3, i6);
            iA2 = iA3;
        } else {
            iA = (i3 == this.f3290i.c() && i6 == this.f3290i.b()) ? this.f3290i.a() : m(i3, i6);
            iA2 = 1;
        }
        Integer num = this.f3293l;
        if (num == null) {
            this.f3293l = Integer.valueOf(iA2);
        } else {
            int iMax = Math.max(num.intValue(), iA2);
            this.f3293l = Integer.valueOf(iMax);
            this.f3293l = Integer.valueOf(Math.min(iMax, iA));
        }
        this.f3286d.p(iA2, iA, 1);
        this.f3286d.setDefaultValue(this.f3293l);
    }

    public final void l(int i3) {
        int iB;
        int iB2;
        if (this.f3289h.c() == this.f3290i.c()) {
            iB2 = Math.min(this.f3289h.b(), this.f3290i.b());
            iB = Math.max(this.f3289h.b(), this.f3290i.b());
        } else {
            iB = 12;
            if (i3 == this.f3289h.c()) {
                iB2 = this.f3289h.b();
            } else {
                iB = i3 == this.f3290i.c() ? this.f3290i.b() : 12;
                iB2 = 1;
            }
        }
        Integer num = this.f3292k;
        if (num == null) {
            this.f3292k = Integer.valueOf(iB2);
        } else {
            Integer numValueOf = Integer.valueOf(Math.max(num.intValue(), iB2));
            this.f3292k = numValueOf;
            this.f3292k = Integer.valueOf(Math.min(numValueOf.intValue(), iB));
        }
        this.f3285c.p(iB2, iB, 1);
        this.f3285c.setDefaultValue(this.f3292k);
        k(i3, this.f3292k.intValue());
    }

    public final void n(DateEntity dateEntity, DateEntity dateEntity2, DateEntity dateEntity3) {
        if (dateEntity == null) {
            Calendar calendar = Calendar.getInstance();
            dateEntity = DateEntity.d(calendar.get(1), calendar.get(2) + 1, calendar.get(5));
        }
        if (dateEntity2 == null) {
            Calendar calendar2 = Calendar.getInstance();
            calendar2.add(1, 30);
            dateEntity2 = DateEntity.d(calendar2.get(1), calendar2.get(2) + 1, calendar2.get(5));
        }
        if (dateEntity2.e() < dateEntity.e()) {
            throw new IllegalArgumentException("Ensure the start date is less than the end date");
        }
        this.f3289h = dateEntity;
        this.f3290i = dateEntity2;
        if (dateEntity3 != null) {
            this.f3291j = Integer.valueOf(dateEntity3.c());
            this.f3292k = Integer.valueOf(dateEntity3.b());
            this.f3293l = Integer.valueOf(dateEntity3.a());
        } else {
            this.f3291j = null;
            this.f3292k = null;
            this.f3293l = null;
        }
        int iMin = Math.min(this.f3289h.c(), this.f3290i.c());
        int iMax = Math.max(this.f3289h.c(), this.f3290i.c());
        Integer num = this.f3291j;
        if (num == null) {
            this.f3291j = Integer.valueOf(iMin);
        } else {
            int iMax2 = Math.max(num.intValue(), iMin);
            this.f3291j = Integer.valueOf(iMax2);
            this.f3291j = Integer.valueOf(Math.min(iMax2, iMax));
        }
        this.f3284b.p(iMin, iMax, 1);
        this.f3284b.setDefaultValue(this.f3291j);
        l(this.f3291j.intValue());
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i3) {
        super.onVisibilityChanged(view, i3);
        if (i3 == 0 && this.f3289h == null && this.f3290i == null) {
            Calendar calendar = Calendar.getInstance();
            DateEntity dateEntityD = DateEntity.d(calendar.get(1), calendar.get(2) + 1, calendar.get(5));
            Calendar calendar2 = Calendar.getInstance();
            calendar2.add(1, 30);
            DateEntity dateEntityD2 = DateEntity.d(calendar2.get(1), calendar2.get(2) + 1, calendar2.get(5));
            Calendar calendar3 = Calendar.getInstance();
            n(dateEntityD, dateEntityD2, DateEntity.d(calendar3.get(1), calendar3.get(2) + 1, calendar3.get(5)));
        }
    }

    public void setDateFormatter(r2.a aVar) {
        if (aVar == null) {
            return;
        }
        this.f3284b.setFormatter(new t2.a(aVar, 0));
        this.f3285c.setFormatter(new b(28, aVar));
        this.f3286d.setFormatter(new t2.a(aVar, 1));
    }

    public void setDateMode(int i3) {
        this.f3284b.setVisibility(0);
        this.f3287e.setVisibility(0);
        this.f3285c.setVisibility(0);
        this.f.setVisibility(0);
        this.f3286d.setVisibility(0);
        this.f3288g.setVisibility(0);
        if (i3 == -1) {
            this.f3284b.setVisibility(8);
            this.f3287e.setVisibility(8);
            this.f3285c.setVisibility(8);
            this.f.setVisibility(8);
            this.f3286d.setVisibility(8);
            this.f3288g.setVisibility(8);
            return;
        }
        if (i3 == 2) {
            this.f3284b.setVisibility(8);
            this.f3287e.setVisibility(8);
        } else if (i3 == 1) {
            this.f3286d.setVisibility(8);
            this.f3288g.setVisibility(8);
        }
    }

    public void setDefaultValue(DateEntity dateEntity) {
        n(this.f3289h, this.f3290i, dateEntity);
    }

    public void setResetWhenLinkage(boolean z4) {
        this.m = z4;
    }

    public DateWheelLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = true;
    }

    public DateWheelLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.m = true;
    }

    public void setOnDateSelectedListener(c cVar) {
    }
}
