package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class a2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        StaggeredGridLayoutManager.SavedState savedState = new StaggeredGridLayoutManager.SavedState();
        savedState.f2060a = parcel.readInt();
        savedState.f2061b = parcel.readInt();
        int i3 = parcel.readInt();
        savedState.f2062c = i3;
        if (i3 > 0) {
            int[] iArr = new int[i3];
            savedState.f2063d = iArr;
            parcel.readIntArray(iArr);
        }
        int i6 = parcel.readInt();
        savedState.f2064e = i6;
        if (i6 > 0) {
            int[] iArr2 = new int[i6];
            savedState.f = iArr2;
            parcel.readIntArray(iArr2);
        }
        savedState.f2066h = parcel.readInt() == 1;
        savedState.f2067i = parcel.readInt() == 1;
        savedState.f2068j = parcel.readInt() == 1;
        savedState.f2065g = parcel.readArrayList(StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.class.getClassLoader());
        return savedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        return new StaggeredGridLayoutManager.SavedState[i3];
    }
}
