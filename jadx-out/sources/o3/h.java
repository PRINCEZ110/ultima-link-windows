package o3;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class h extends com.google.android.gms.internal.location.a {
    public final n3.b h(n3.d dVar, String str, int i3) {
        Parcel parcelF = f();
        q3.a.c(parcelF, dVar);
        parcelF.writeString(str);
        parcelF.writeInt(i3);
        Parcel parcelA = a(parcelF, 2);
        n3.b bVarG = n3.d.g(parcelA.readStrongBinder());
        parcelA.recycle();
        return bVarG;
    }

    public final n3.b i(n3.d dVar, String str, int i3, n3.d dVar2) {
        Parcel parcelF = f();
        q3.a.c(parcelF, dVar);
        parcelF.writeString(str);
        parcelF.writeInt(i3);
        q3.a.c(parcelF, dVar2);
        Parcel parcelA = a(parcelF, 8);
        n3.b bVarG = n3.d.g(parcelA.readStrongBinder());
        parcelA.recycle();
        return bVarG;
    }

    public final n3.b j(n3.d dVar, String str, int i3) {
        Parcel parcelF = f();
        q3.a.c(parcelF, dVar);
        parcelF.writeString(str);
        parcelF.writeInt(i3);
        Parcel parcelA = a(parcelF, 4);
        n3.b bVarG = n3.d.g(parcelA.readStrongBinder());
        parcelA.recycle();
        return bVarG;
    }

    public final n3.b k(n3.d dVar, String str, boolean z4, long j2) {
        Parcel parcelF = f();
        q3.a.c(parcelF, dVar);
        parcelF.writeString(str);
        parcelF.writeInt(z4 ? 1 : 0);
        parcelF.writeLong(j2);
        Parcel parcelA = a(parcelF, 7);
        n3.b bVarG = n3.d.g(parcelA.readStrongBinder());
        parcelA.recycle();
        return bVarG;
    }
}
