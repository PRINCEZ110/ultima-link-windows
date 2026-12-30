package com.google.android.material.datepicker;

import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f4272g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f4273h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f4274i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ r f4275j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ RangeDateSelector f4276k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a0(RangeDateSelector rangeDateSelector, String str, SimpleDateFormat simpleDateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, r rVar, int i3) {
        super(str, simpleDateFormat, textInputLayout, calendarConstraints);
        this.f4272g = i3;
        this.f4276k = rangeDateSelector;
        this.f4273h = textInputLayout2;
        this.f4274i = textInputLayout3;
        this.f4275j = rVar;
    }

    @Override // com.google.android.material.datepicker.i
    public final void a() {
        switch (this.f4272g) {
            case 0:
                RangeDateSelector rangeDateSelector = this.f4276k;
                rangeDateSelector.f4269e = null;
                RangeDateSelector.a(rangeDateSelector, this.f4273h, this.f4274i, this.f4275j);
                break;
            default:
                RangeDateSelector rangeDateSelector2 = this.f4276k;
                rangeDateSelector2.f = null;
                RangeDateSelector.a(rangeDateSelector2, this.f4273h, this.f4274i, this.f4275j);
                break;
        }
    }

    @Override // com.google.android.material.datepicker.i
    public final void b(Long l6) {
        switch (this.f4272g) {
            case 0:
                RangeDateSelector rangeDateSelector = this.f4276k;
                rangeDateSelector.f4269e = l6;
                RangeDateSelector.a(rangeDateSelector, this.f4273h, this.f4274i, this.f4275j);
                break;
            default:
                RangeDateSelector rangeDateSelector2 = this.f4276k;
                rangeDateSelector2.f = l6;
                RangeDateSelector.a(rangeDateSelector2, this.f4273h, this.f4274i, this.f4275j);
                break;
        }
    }
}
