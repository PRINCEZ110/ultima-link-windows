package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
class AppCompatDelegateImpl$PanelFeatureState$SavedState implements Parcelable {
    public static final Parcelable.Creator<AppCompatDelegateImpl$PanelFeatureState$SavedState> CREATOR = new e0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f274c;

    public static AppCompatDelegateImpl$PanelFeatureState$SavedState a(Parcel parcel, ClassLoader classLoader) {
        AppCompatDelegateImpl$PanelFeatureState$SavedState appCompatDelegateImpl$PanelFeatureState$SavedState = new AppCompatDelegateImpl$PanelFeatureState$SavedState();
        appCompatDelegateImpl$PanelFeatureState$SavedState.f272a = parcel.readInt();
        boolean z4 = parcel.readInt() == 1;
        appCompatDelegateImpl$PanelFeatureState$SavedState.f273b = z4;
        if (z4) {
            appCompatDelegateImpl$PanelFeatureState$SavedState.f274c = parcel.readBundle(classLoader);
        }
        return appCompatDelegateImpl$PanelFeatureState$SavedState;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f272a);
        parcel.writeInt(this.f273b ? 1 : 0);
        if (this.f273b) {
            parcel.writeBundle(this.f274c);
        }
    }
}
