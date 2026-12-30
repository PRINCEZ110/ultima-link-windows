package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class y1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = new StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem();
        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f2056a = parcel.readInt();
        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f2057b = parcel.readInt();
        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f2059d = parcel.readInt() == 1;
        int i3 = parcel.readInt();
        if (i3 > 0) {
            int[] iArr = new int[i3];
            staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f2058c = iArr;
            parcel.readIntArray(iArr);
        }
        return staggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        return new StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem[i3];
    }
}
