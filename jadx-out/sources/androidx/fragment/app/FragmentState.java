package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new b(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1669e;
    public final String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f1670g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f1671h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f1672i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Bundle f1673j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f1674k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f1675l;
    public Bundle m;

    public FragmentState(Fragment fragment) {
        this.f1665a = fragment.getClass().getName();
        this.f1666b = fragment.mWho;
        this.f1667c = fragment.mFromLayout;
        this.f1668d = fragment.mFragmentId;
        this.f1669e = fragment.mContainerId;
        this.f = fragment.mTag;
        this.f1670g = fragment.mRetainInstance;
        this.f1671h = fragment.mRemoving;
        this.f1672i = fragment.mDetached;
        this.f1673j = fragment.mArguments;
        this.f1674k = fragment.mHidden;
        this.f1675l = fragment.mMaxState.ordinal();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f1665a);
        sb.append(" (");
        sb.append(this.f1666b);
        sb.append(")}:");
        if (this.f1667c) {
            sb.append(" fromLayout");
        }
        int i3 = this.f1669e;
        if (i3 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i3));
        }
        String str = this.f;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.f1670g) {
            sb.append(" retainInstance");
        }
        if (this.f1671h) {
            sb.append(" removing");
        }
        if (this.f1672i) {
            sb.append(" detached");
        }
        if (this.f1674k) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f1665a);
        parcel.writeString(this.f1666b);
        parcel.writeInt(this.f1667c ? 1 : 0);
        parcel.writeInt(this.f1668d);
        parcel.writeInt(this.f1669e);
        parcel.writeString(this.f);
        parcel.writeInt(this.f1670g ? 1 : 0);
        parcel.writeInt(this.f1671h ? 1 : 0);
        parcel.writeInt(this.f1672i ? 1 : 0);
        parcel.writeBundle(this.f1673j);
        parcel.writeInt(this.f1674k ? 1 : 0);
        parcel.writeBundle(this.m);
        parcel.writeInt(this.f1675l);
    }

    public FragmentState(Parcel parcel) {
        this.f1665a = parcel.readString();
        this.f1666b = parcel.readString();
        this.f1667c = parcel.readInt() != 0;
        this.f1668d = parcel.readInt();
        this.f1669e = parcel.readInt();
        this.f = parcel.readString();
        this.f1670g = parcel.readInt() != 0;
        this.f1671h = parcel.readInt() != 0;
        this.f1672i = parcel.readInt() != 0;
        this.f1673j = parcel.readBundle();
        this.f1674k = parcel.readInt() != 0;
        this.m = parcel.readBundle();
        this.f1675l = parcel.readInt();
    }
}
