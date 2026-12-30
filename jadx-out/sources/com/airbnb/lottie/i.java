package com.airbnb.lottie;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        LottieAnimationView.SavedState savedState = new LottieAnimationView.SavedState(parcel);
        savedState.f2946a = parcel.readString();
        savedState.f2948c = parcel.readFloat();
        savedState.f2949d = parcel.readInt() == 1;
        savedState.f2950e = parcel.readString();
        savedState.f = parcel.readInt();
        savedState.f2951g = parcel.readInt();
        return savedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        return new LottieAnimationView.SavedState[i3];
    }
}
