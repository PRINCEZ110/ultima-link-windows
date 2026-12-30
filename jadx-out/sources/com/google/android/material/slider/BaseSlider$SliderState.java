package com.google.android.material.slider;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class BaseSlider$SliderState extends View.BaseSavedState {
    public static final Parcelable.Creator<BaseSlider$SliderState> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f4766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f4767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f4768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f4769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4770e;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeFloat(this.f4766a);
        parcel.writeFloat(this.f4767b);
        parcel.writeList(this.f4768c);
        parcel.writeFloat(this.f4769d);
        parcel.writeBooleanArray(new boolean[]{this.f4770e});
    }
}
