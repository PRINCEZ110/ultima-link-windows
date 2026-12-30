package c3;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class x extends com.google.android.gms.internal.location.a implements k {
    @Override // c3.k
    public final int d() {
        Parcel parcelA = a(f(), 2);
        int i3 = parcelA.readInt();
        parcelA.recycle();
        return i3;
    }

    @Override // c3.k
    public final n3.b e() {
        Parcel parcelA = a(f(), 1);
        n3.b bVarG = n3.d.g(parcelA.readStrongBinder());
        parcelA.recycle();
        return bVarG;
    }
}
