package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public interface DateSelector<S> extends Parcelable {
    static void K(EditText... editTextArr) {
        if (editTextArr.length == 0) {
            return;
        }
        j jVar = new j(0, editTextArr);
        for (EditText editText : editTextArr) {
            editText.setOnFocusChangeListener(jVar);
        }
        EditText editText2 = editTextArr[0];
        editText2.requestFocus();
        editText2.post(new a3.l(12, editText2));
    }

    Object A();

    void H(long j2);

    String P();

    String b(Context context);

    String d(Context context);

    int m(Context context);

    ArrayList n();

    boolean t();

    ArrayList x();

    View z(LayoutInflater layoutInflater, ViewGroup viewGroup, CalendarConstraints calendarConstraints, r rVar);
}
