package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import com.yscoco.kanha.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class SingleDateSelector implements DateSelector<Long> {
    public static final Parcelable.Creator<SingleDateSelector> CREATOR = new u(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f4270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f4271b;

    @Override // com.google.android.material.datepicker.DateSelector
    public final Object A() {
        return this.f4271b;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final void H(long j2) {
        this.f4271b = Long.valueOf(j2);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final String P() {
        if (TextUtils.isEmpty(this.f4270a)) {
            return null;
        }
        return this.f4270a.toString();
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final String b(Context context) {
        Resources resources = context.getResources();
        Long l6 = this.f4271b;
        return resources.getString(R.string.mtrl_picker_announce_current_selection, l6 == null ? resources.getString(R.string.mtrl_picker_announce_current_selection_none) : o3.e.p(l6.longValue(), Locale.getDefault()));
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final String d(Context context) {
        Resources resources = context.getResources();
        Long l6 = this.f4271b;
        return l6 == null ? resources.getString(R.string.mtrl_picker_date_header_unselected) : resources.getString(R.string.mtrl_picker_date_header_selected, o3.e.p(l6.longValue(), Locale.getDefault()));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final int m(Context context) {
        return o3.e.E(context, R.attr.materialCalendarTheme, s.class.getCanonicalName()).data;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final ArrayList n() {
        return new ArrayList();
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final boolean t() {
        return this.f4271b != null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeValue(this.f4271b);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final ArrayList x() {
        ArrayList arrayList = new ArrayList();
        Long l6 = this.f4271b;
        if (l6 != null) {
            arrayList.add(l6);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final View z(LayoutInflater layoutInflater, ViewGroup viewGroup, CalendarConstraints calendarConstraints, r rVar) {
        View viewInflate = layoutInflater.inflate(R.layout.mtrl_picker_text_input_date, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(R.id.mtrl_picker_text_input_date);
        textInputLayout.setErrorAccessibilityLiveRegion(0);
        EditText editText = textInputLayout.getEditText();
        if (com.google.android.material.internal.d0.k()) {
            editText.setInputType(17);
        }
        SimpleDateFormat simpleDateFormatD = e0.d();
        String strE = e0.e(viewInflate.getResources(), simpleDateFormatD);
        textInputLayout.setPlaceholderText(strE);
        Long l6 = this.f4271b;
        if (l6 != null) {
            editText.setText(simpleDateFormatD.format(l6));
        }
        editText.addTextChangedListener(new b0(this, strE, simpleDateFormatD, textInputLayout, calendarConstraints, rVar, textInputLayout));
        DateSelector.K(editText);
        return viewInflate;
    }
}
