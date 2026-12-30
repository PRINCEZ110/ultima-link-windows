package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import com.yscoco.kanha.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class RangeDateSelector implements DateSelector<m0.c> {
    public static final Parcelable.Creator<RangeDateSelector> CREATOR = new u(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f4265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f4267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Long f4268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f4269e;
    public Long f;

    public static void a(RangeDateSelector rangeDateSelector, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, r rVar) {
        Long l6 = rangeDateSelector.f4269e;
        if (l6 == null || rangeDateSelector.f == null) {
            if (textInputLayout.getError() != null && rangeDateSelector.f4266b.contentEquals(textInputLayout.getError())) {
                textInputLayout.setError(null);
            }
            if (textInputLayout2.getError() != null && " ".contentEquals(textInputLayout2.getError())) {
                textInputLayout2.setError(null);
            }
            rVar.a();
        } else if (l6.longValue() <= rangeDateSelector.f.longValue()) {
            Long l7 = rangeDateSelector.f4269e;
            rangeDateSelector.f4267c = l7;
            Long l8 = rangeDateSelector.f;
            rangeDateSelector.f4268d = l8;
            rVar.b(new m0.c(l7, l8));
        } else {
            textInputLayout.setError(rangeDateSelector.f4266b);
            textInputLayout2.setError(" ");
            rVar.a();
        }
        if (!TextUtils.isEmpty(textInputLayout.getError())) {
            rangeDateSelector.f4265a = textInputLayout.getError();
        } else if (TextUtils.isEmpty(textInputLayout2.getError())) {
            rangeDateSelector.f4265a = null;
        } else {
            rangeDateSelector.f4265a = textInputLayout2.getError();
        }
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final Object A() {
        return new m0.c(this.f4267c, this.f4268d);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final void H(long j2) {
        Long l6 = this.f4267c;
        if (l6 == null) {
            this.f4267c = Long.valueOf(j2);
        } else if (this.f4268d == null && l6.longValue() <= j2) {
            this.f4268d = Long.valueOf(j2);
        } else {
            this.f4268d = null;
            this.f4267c = Long.valueOf(j2);
        }
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final String P() {
        if (TextUtils.isEmpty(this.f4265a)) {
            return null;
        }
        return this.f4265a.toString();
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final String b(Context context) {
        Resources resources = context.getResources();
        m0.c cVarJ = o3.e.j(this.f4267c, this.f4268d);
        Object obj = cVarJ.f8950a;
        String string = obj == null ? resources.getString(R.string.mtrl_picker_announce_current_selection_none) : (String) obj;
        Object obj2 = cVarJ.f8951b;
        return resources.getString(R.string.mtrl_picker_announce_current_range_selection, string, obj2 == null ? resources.getString(R.string.mtrl_picker_announce_current_selection_none) : (String) obj2);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final String d(Context context) {
        Resources resources = context.getResources();
        Long l6 = this.f4267c;
        if (l6 == null && this.f4268d == null) {
            return resources.getString(R.string.mtrl_picker_range_header_unselected);
        }
        Long l7 = this.f4268d;
        if (l7 == null) {
            return resources.getString(R.string.mtrl_picker_range_header_only_start_selected, o3.e.k(l6.longValue()));
        }
        if (l6 == null) {
            return resources.getString(R.string.mtrl_picker_range_header_only_end_selected, o3.e.k(l7.longValue()));
        }
        m0.c cVarJ = o3.e.j(l6, l7);
        return resources.getString(R.string.mtrl_picker_range_header_selected, cVarJ.f8950a, cVarJ.f8951b);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final int m(Context context) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return o3.e.E(context, Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > resources.getDimensionPixelSize(R.dimen.mtrl_calendar_maximum_default_fullscreen_minor_axis) ? R.attr.materialCalendarTheme : R.attr.materialCalendarFullscreenTheme, s.class.getCanonicalName()).data;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final ArrayList n() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new m0.c(this.f4267c, this.f4268d));
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final boolean t() {
        Long l6 = this.f4267c;
        return (l6 == null || this.f4268d == null || l6.longValue() > this.f4268d.longValue()) ? false : true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeValue(this.f4267c);
        parcel.writeValue(this.f4268d);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final ArrayList x() {
        ArrayList arrayList = new ArrayList();
        Long l6 = this.f4267c;
        if (l6 != null) {
            arrayList.add(l6);
        }
        Long l7 = this.f4268d;
        if (l7 != null) {
            arrayList.add(l7);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final View z(LayoutInflater layoutInflater, ViewGroup viewGroup, CalendarConstraints calendarConstraints, r rVar) {
        View viewInflate = layoutInflater.inflate(R.layout.mtrl_picker_text_input_date_range, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(R.id.mtrl_picker_text_input_range_start);
        TextInputLayout textInputLayout2 = (TextInputLayout) viewInflate.findViewById(R.id.mtrl_picker_text_input_range_end);
        textInputLayout.setErrorAccessibilityLiveRegion(0);
        textInputLayout2.setErrorAccessibilityLiveRegion(0);
        EditText editText = textInputLayout.getEditText();
        EditText editText2 = textInputLayout2.getEditText();
        if (com.google.android.material.internal.d0.k()) {
            editText.setInputType(17);
            editText2.setInputType(17);
        }
        this.f4266b = viewInflate.getResources().getString(R.string.mtrl_picker_invalid_range);
        SimpleDateFormat simpleDateFormatD = e0.d();
        Long l6 = this.f4267c;
        if (l6 != null) {
            editText.setText(simpleDateFormatD.format(l6));
            this.f4269e = this.f4267c;
        }
        Long l7 = this.f4268d;
        if (l7 != null) {
            editText2.setText(simpleDateFormatD.format(l7));
            this.f = this.f4268d;
        }
        String strE = e0.e(viewInflate.getResources(), simpleDateFormatD);
        textInputLayout.setPlaceholderText(strE);
        textInputLayout2.setPlaceholderText(strE);
        editText.addTextChangedListener(new a0(this, strE, simpleDateFormatD, textInputLayout, calendarConstraints, textInputLayout, textInputLayout2, rVar, 0));
        editText2.addTextChangedListener(new a0(this, strE, simpleDateFormatD, textInputLayout2, calendarConstraints, textInputLayout, textInputLayout2, rVar, 1));
        DateSelector.K(editText, editText2);
        return viewInflate;
    }
}
