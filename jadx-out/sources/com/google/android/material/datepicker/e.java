package com.google.android.material.datepicker;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e implements g {
    @Override // com.google.android.material.datepicker.g
    public final boolean a(ArrayList arrayList, long j2) {
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            CalendarConstraints.DateValidator dateValidator = (CalendarConstraints.DateValidator) obj;
            if (dateValidator != null && !dateValidator.q(j2)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.material.datepicker.g
    public final int getId() {
        return 2;
    }
}
