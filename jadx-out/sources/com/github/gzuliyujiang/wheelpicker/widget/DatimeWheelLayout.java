package com.github.gzuliyujiang.wheelpicker.widget;

import a2.c;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.github.gzuliyujiang.wheelpicker.entity.DatimeEntity;
import com.github.gzuliyujiang.wheelview.widget.NumberWheelView;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import com.yscoco.kanha.R;
import java.util.ArrayList;
import java.util.List;
import q2.a;
import r2.d;
import r2.j;

/* JADX INFO: loaded from: classes.dex */
public class DatimeWheelLayout extends BaseWheelLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DateWheelLayout f3294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TimeWheelLayout f3295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public DatimeEntity f3296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public DatimeEntity f3297e;

    public DatimeWheelLayout(Context context) {
        super(context);
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout, v2.a
    public final void a(WheelView wheelView, int i3) {
        this.f3294b.a(wheelView, i3);
        this.f3295c.a(wheelView, i3);
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout, v2.a
    public final void b() {
        this.f3294b.getClass();
        this.f3295c.getClass();
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout, v2.a
    public final void c() {
        this.f3294b.getClass();
        this.f3295c.getClass();
    }

    @Override // v2.a
    public final void d(WheelView wheelView, int i3) {
        this.f3294b.d(wheelView, i3);
        this.f3295c.d(wheelView, i3);
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout
    public final void g(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f9912c);
        setDateMode(typedArrayObtainStyledAttributes.getInt(0, 0));
        setTimeMode(typedArrayObtainStyledAttributes.getInt(6, 0));
        String string = typedArrayObtainStyledAttributes.getString(7);
        String string2 = typedArrayObtainStyledAttributes.getString(4);
        String string3 = typedArrayObtainStyledAttributes.getString(1);
        DateWheelLayout dateWheelLayout = this.f3294b;
        dateWheelLayout.f3287e.setText(string);
        dateWheelLayout.f.setText(string2);
        dateWheelLayout.f3288g.setText(string3);
        String string4 = typedArrayObtainStyledAttributes.getString(2);
        String string5 = typedArrayObtainStyledAttributes.getString(3);
        String string6 = typedArrayObtainStyledAttributes.getString(5);
        typedArrayObtainStyledAttributes.recycle();
        TimeWheelLayout timeWheelLayout = this.f3295c;
        timeWheelLayout.f3312e.setText(string4);
        timeWheelLayout.f.setText(string5);
        timeWheelLayout.f3313g.setText(string6);
        setDateFormatter(new s2.a());
        setTimeFormatter(new c(25, this.f3295c));
    }

    public final DateWheelLayout getDateWheelLayout() {
        return this.f3294b;
    }

    public final TextView getDayLabelView() {
        return this.f3294b.getDayLabelView();
    }

    public final NumberWheelView getDayWheelView() {
        return this.f3294b.getDayWheelView();
    }

    public final DatimeEntity getEndValue() {
        return this.f3297e;
    }

    public final TextView getHourLabelView() {
        return this.f3295c.getHourLabelView();
    }

    public final NumberWheelView getHourWheelView() {
        return this.f3295c.getHourWheelView();
    }

    public final WheelView getMeridiemWheelView() {
        return this.f3295c.getMeridiemWheelView();
    }

    public final TextView getMinuteLabelView() {
        return this.f3295c.getMinuteLabelView();
    }

    public final NumberWheelView getMinuteWheelView() {
        return this.f3295c.getMinuteWheelView();
    }

    public final TextView getMonthLabelView() {
        return this.f3294b.getMonthLabelView();
    }

    public final NumberWheelView getMonthWheelView() {
        return this.f3294b.getMonthWheelView();
    }

    public final TextView getSecondLabelView() {
        return this.f3295c.getSecondLabelView();
    }

    public final NumberWheelView getSecondWheelView() {
        return this.f3295c.getSecondWheelView();
    }

    public final int getSelectedDay() {
        return this.f3294b.getSelectedDay();
    }

    public final int getSelectedHour() {
        return this.f3295c.getSelectedHour();
    }

    public final int getSelectedMinute() {
        return this.f3295c.getSelectedMinute();
    }

    public final int getSelectedMonth() {
        return this.f3294b.getSelectedMonth();
    }

    public final int getSelectedSecond() {
        return this.f3295c.getSelectedSecond();
    }

    public final int getSelectedYear() {
        return this.f3294b.getSelectedYear();
    }

    public final DatimeEntity getStartValue() {
        return this.f3296d;
    }

    public final TimeWheelLayout getTimeWheelLayout() {
        return this.f3295c;
    }

    public final TextView getYearLabelView() {
        return this.f3294b.getYearLabelView();
    }

    public final NumberWheelView getYearWheelView() {
        return this.f3294b.getYearWheelView();
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout
    public final void h(Context context) {
        this.f3294b = (DateWheelLayout) findViewById(R.id.wheel_picker_date_wheel);
        this.f3295c = (TimeWheelLayout) findViewById(R.id.wheel_picker_time_wheel);
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout
    public final int i() {
        return R.layout.wheel_picker_datime;
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout
    public final List j() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f3294b.j());
        arrayList.addAll(this.f3295c.j());
        return arrayList;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i3) {
        super.onVisibilityChanged(view, i3);
        if (i3 == 0 && this.f3296d == null && this.f3297e == null) {
            DatimeEntity datimeEntityC = DatimeEntity.c();
            DatimeEntity datimeEntityD = DatimeEntity.d(30);
            DatimeEntity datimeEntityC2 = DatimeEntity.c();
            this.f3294b.n(datimeEntityC.a(), datimeEntityD.a(), datimeEntityC2.a());
            this.f3295c.m(null, null, datimeEntityC2.b());
            this.f3296d = datimeEntityC;
            this.f3297e = datimeEntityD;
        }
    }

    public void setDateFormatter(r2.a aVar) {
        this.f3294b.setDateFormatter(aVar);
    }

    public void setDateMode(int i3) {
        this.f3294b.setDateMode(i3);
    }

    public void setDefaultValue(DatimeEntity datimeEntity) {
        if (datimeEntity == null) {
            datimeEntity = DatimeEntity.c();
        }
        this.f3294b.setDefaultValue(datimeEntity.a());
        this.f3295c.setDefaultValue(datimeEntity.b());
    }

    public void setTimeFormatter(j jVar) {
        this.f3295c.setTimeFormatter(jVar);
    }

    public void setTimeMode(int i3) {
        this.f3295c.setTimeMode(i3);
    }

    public DatimeWheelLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DatimeWheelLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
    }

    public void setOnDatimeSelectedListener(d dVar) {
    }
}
