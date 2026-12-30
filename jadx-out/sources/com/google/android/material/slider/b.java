package com.google.android.material.slider;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        BaseSlider$SliderState baseSlider$SliderState = new BaseSlider$SliderState(parcel);
        baseSlider$SliderState.f4766a = parcel.readFloat();
        baseSlider$SliderState.f4767b = parcel.readFloat();
        ArrayList arrayList = new ArrayList();
        baseSlider$SliderState.f4768c = arrayList;
        parcel.readList(arrayList, Float.class.getClassLoader());
        baseSlider$SliderState.f4769d = parcel.readFloat();
        baseSlider$SliderState.f4770e = parcel.createBooleanArray()[0];
        return baseSlider$SliderState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        return new BaseSlider$SliderState[i3];
    }
}
