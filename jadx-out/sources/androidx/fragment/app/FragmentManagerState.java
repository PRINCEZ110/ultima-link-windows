package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new b(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f1658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f1659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BackStackState[] f1660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f1662e;
    public ArrayList f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f1663g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f1664h;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeTypedList(this.f1658a);
        parcel.writeStringList(this.f1659b);
        parcel.writeTypedArray(this.f1660c, i3);
        parcel.writeInt(this.f1661d);
        parcel.writeString(this.f1662e);
        parcel.writeStringList(this.f);
        parcel.writeTypedList(this.f1663g);
        parcel.writeTypedList(this.f1664h);
    }
}
