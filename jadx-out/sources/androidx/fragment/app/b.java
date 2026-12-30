package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1701a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f1701a) {
            case 0:
                return new BackStackState(parcel);
            case 1:
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = new FragmentManager$LaunchedFragmentInfo();
                fragmentManager$LaunchedFragmentInfo.f1656a = parcel.readString();
                fragmentManager$LaunchedFragmentInfo.f1657b = parcel.readInt();
                return fragmentManager$LaunchedFragmentInfo;
            case 2:
                FragmentManagerState fragmentManagerState = new FragmentManagerState();
                fragmentManagerState.f1662e = null;
                fragmentManagerState.f = new ArrayList();
                fragmentManagerState.f1663g = new ArrayList();
                fragmentManagerState.f1658a = parcel.createTypedArrayList(FragmentState.CREATOR);
                fragmentManagerState.f1659b = parcel.createStringArrayList();
                fragmentManagerState.f1660c = (BackStackState[]) parcel.createTypedArray(BackStackState.CREATOR);
                fragmentManagerState.f1661d = parcel.readInt();
                fragmentManagerState.f1662e = parcel.readString();
                fragmentManagerState.f = parcel.createStringArrayList();
                fragmentManagerState.f1663g = parcel.createTypedArrayList(Bundle.CREATOR);
                fragmentManagerState.f1664h = parcel.createTypedArrayList(FragmentManager$LaunchedFragmentInfo.CREATOR);
                return fragmentManagerState;
            default:
                return new FragmentState(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        switch (this.f1701a) {
            case 0:
                return new BackStackState[i3];
            case 1:
                return new FragmentManager$LaunchedFragmentInfo[i3];
            case 2:
                return new FragmentManagerState[i3];
            default:
                return new FragmentState[i3];
        }
    }
}
