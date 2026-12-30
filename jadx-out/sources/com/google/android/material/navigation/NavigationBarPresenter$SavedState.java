package com.google.android.material.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.internal.ParcelableSparseArray;

/* JADX INFO: loaded from: classes.dex */
class NavigationBarPresenter$SavedState implements Parcelable {
    public static final Parcelable.Creator<NavigationBarPresenter$SavedState> CREATOR = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ParcelableSparseArray f4623b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f4622a);
        parcel.writeParcelable(this.f4623b, 0);
    }
}
