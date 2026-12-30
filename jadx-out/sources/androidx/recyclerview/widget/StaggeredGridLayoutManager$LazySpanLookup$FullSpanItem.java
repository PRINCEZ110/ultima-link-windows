package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
class StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem implements Parcelable {
    public static final Parcelable.Creator<StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> CREATOR = new y1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f2058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2059d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f2056a + ", mGapDir=" + this.f2057b + ", mHasUnwantedGapAfter=" + this.f2059d + ", mGapPerSpan=" + Arrays.toString(this.f2058c) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f2056a);
        parcel.writeInt(this.f2057b);
        parcel.writeInt(this.f2059d ? 1 : 0);
        int[] iArr = this.f2058c;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f2058c);
        }
    }
}
