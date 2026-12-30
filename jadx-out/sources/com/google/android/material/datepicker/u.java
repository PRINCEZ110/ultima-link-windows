package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class u implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4349a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f4349a) {
            case 0:
                return Month.a(parcel.readInt(), parcel.readInt());
            case 1:
                return new DateValidatorPointBackward(parcel.readLong());
            case 2:
                return new DateValidatorPointForward(parcel.readLong());
            case 3:
                RangeDateSelector rangeDateSelector = new RangeDateSelector();
                rangeDateSelector.f4267c = null;
                rangeDateSelector.f4268d = null;
                rangeDateSelector.f4269e = null;
                rangeDateSelector.f = null;
                rangeDateSelector.f4267c = (Long) parcel.readValue(Long.class.getClassLoader());
                rangeDateSelector.f4268d = (Long) parcel.readValue(Long.class.getClassLoader());
                return rangeDateSelector;
            default:
                SingleDateSelector singleDateSelector = new SingleDateSelector();
                singleDateSelector.f4271b = (Long) parcel.readValue(Long.class.getClassLoader());
                return singleDateSelector;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        switch (this.f4349a) {
            case 0:
                return new Month[i3];
            case 1:
                return new DateValidatorPointBackward[i3];
            case 2:
                return new DateValidatorPointForward[i3];
            case 3:
                return new RangeDateSelector[i3];
            default:
                return new SingleDateSelector[i3];
        }
    }
}
