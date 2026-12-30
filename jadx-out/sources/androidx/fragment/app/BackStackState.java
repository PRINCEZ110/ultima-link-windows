package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new b(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f1638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f1639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f1640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f1641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1642e;
    public final String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1644h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CharSequence f1645i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1646j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CharSequence f1647k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f1648l;
    public final ArrayList m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f1649n;

    public BackStackState(a aVar) {
        int size = aVar.f1707a.size();
        this.f1638a = new int[size * 5];
        if (!aVar.f1712g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f1639b = new ArrayList(size);
        this.f1640c = new int[size];
        this.f1641d = new int[size];
        int i3 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            a1 a1Var = (a1) aVar.f1707a.get(i6);
            int i7 = i3 + 1;
            this.f1638a[i3] = a1Var.f1694a;
            ArrayList arrayList = this.f1639b;
            Fragment fragment = a1Var.f1695b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f1638a;
            iArr[i7] = a1Var.f1696c;
            iArr[i3 + 2] = a1Var.f1697d;
            int i8 = i3 + 4;
            iArr[i3 + 3] = a1Var.f1698e;
            i3 += 5;
            iArr[i8] = a1Var.f;
            this.f1640c[i6] = a1Var.f1699g.ordinal();
            this.f1641d[i6] = a1Var.f1700h.ordinal();
        }
        this.f1642e = aVar.f;
        this.f = aVar.f1713h;
        this.f1643g = aVar.f1691r;
        this.f1644h = aVar.f1714i;
        this.f1645i = aVar.f1715j;
        this.f1646j = aVar.f1716k;
        this.f1647k = aVar.f1717l;
        this.f1648l = aVar.m;
        this.m = aVar.f1718n;
        this.f1649n = aVar.f1719o;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeIntArray(this.f1638a);
        parcel.writeStringList(this.f1639b);
        parcel.writeIntArray(this.f1640c);
        parcel.writeIntArray(this.f1641d);
        parcel.writeInt(this.f1642e);
        parcel.writeString(this.f);
        parcel.writeInt(this.f1643g);
        parcel.writeInt(this.f1644h);
        TextUtils.writeToParcel(this.f1645i, parcel, 0);
        parcel.writeInt(this.f1646j);
        TextUtils.writeToParcel(this.f1647k, parcel, 0);
        parcel.writeStringList(this.f1648l);
        parcel.writeStringList(this.m);
        parcel.writeInt(this.f1649n ? 1 : 0);
    }

    public BackStackState(Parcel parcel) {
        this.f1638a = parcel.createIntArray();
        this.f1639b = parcel.createStringArrayList();
        this.f1640c = parcel.createIntArray();
        this.f1641d = parcel.createIntArray();
        this.f1642e = parcel.readInt();
        this.f = parcel.readString();
        this.f1643g = parcel.readInt();
        this.f1644h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f1645i = (CharSequence) creator.createFromParcel(parcel);
        this.f1646j = parcel.readInt();
        this.f1647k = (CharSequence) creator.createFromParcel(parcel);
        this.f1648l = parcel.createStringArrayList();
        this.m = parcel.createStringArrayList();
        this.f1649n = parcel.readInt() != 0;
    }
}
