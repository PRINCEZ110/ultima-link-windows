package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ArrayList arrayList = parcel.readArrayList(CalendarConstraints.DateValidator.class.getClassLoader());
        int i3 = parcel.readInt();
        g gVar = CompositeDateValidator.f4238d;
        if (i3 != 2 && i3 == 1) {
            gVar = CompositeDateValidator.f4237c;
        }
        arrayList.getClass();
        return new CompositeDateValidator(arrayList, gVar);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        return new CompositeDateValidator[i3];
    }
}
