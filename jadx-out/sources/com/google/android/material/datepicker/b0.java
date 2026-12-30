package com.google.android.material.datepicker;

import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r f4280g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f4281h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ SingleDateSelector f4282i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(SingleDateSelector singleDateSelector, String str, SimpleDateFormat simpleDateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, r rVar, TextInputLayout textInputLayout2) {
        super(str, simpleDateFormat, textInputLayout, calendarConstraints);
        this.f4282i = singleDateSelector;
        this.f4280g = rVar;
        this.f4281h = textInputLayout2;
    }

    @Override // com.google.android.material.datepicker.i
    public final void a() {
        this.f4282i.f4270a = this.f4281h.getError();
        this.f4280g.a();
    }

    @Override // com.google.android.material.datepicker.i
    public final void b(Long l6) {
        SingleDateSelector singleDateSelector = this.f4282i;
        if (l6 == null) {
            singleDateSelector.f4271b = null;
        } else {
            singleDateSelector.f4271b = l6;
        }
        singleDateSelector.f4270a = null;
        this.f4280g.b(singleDateSelector.f4271b);
    }
}
