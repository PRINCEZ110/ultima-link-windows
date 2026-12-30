package o1;

import a3.n;
import android.os.Parcel;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f9384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f9385e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f9386g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f9387h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9388i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9389j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9390k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new p.b(), new p.b(), new p.b());
    }

    @Override // o1.a
    public final b a() {
        Parcel parcel = this.f9385e;
        int iDataPosition = parcel.dataPosition();
        int i3 = this.f9389j;
        if (i3 == this.f) {
            i3 = this.f9386g;
        }
        return new b(parcel, iDataPosition, i3, n.m(new StringBuilder(), this.f9387h, "  "), this.f9381a, this.f9382b, this.f9383c);
    }

    @Override // o1.a
    public final boolean e(int i3) {
        while (this.f9389j < this.f9386g) {
            int i6 = this.f9390k;
            if (i6 == i3) {
                return true;
            }
            if (String.valueOf(i6).compareTo(String.valueOf(i3)) > 0) {
                return false;
            }
            int i7 = this.f9389j;
            Parcel parcel = this.f9385e;
            parcel.setDataPosition(i7);
            int i8 = parcel.readInt();
            this.f9390k = parcel.readInt();
            this.f9389j += i8;
        }
        return this.f9390k == i3;
    }

    @Override // o1.a
    public final void h(int i3) {
        int i6 = this.f9388i;
        SparseIntArray sparseIntArray = this.f9384d;
        Parcel parcel = this.f9385e;
        if (i6 >= 0) {
            int i7 = sparseIntArray.get(i6);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i7);
            parcel.writeInt(iDataPosition - i7);
            parcel.setDataPosition(iDataPosition);
        }
        this.f9388i = i3;
        sparseIntArray.put(i3, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i3);
    }

    public b(Parcel parcel, int i3, int i6, String str, p.b bVar, p.b bVar2, p.b bVar3) {
        super(bVar, bVar2, bVar3);
        this.f9384d = new SparseIntArray();
        this.f9388i = -1;
        this.f9390k = -1;
        this.f9385e = parcel;
        this.f = i3;
        this.f9386g = i6;
        this.f9389j = i3;
        this.f9387h = str;
    }
}
