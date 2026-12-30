package o3;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class i extends com.google.android.gms.internal.location.a {
    public final n3.b h(n3.d dVar, String str, int i3, n3.d dVar2) {
        Parcel parcelF = f();
        q3.a.c(parcelF, dVar);
        parcelF.writeString(str);
        parcelF.writeInt(i3);
        q3.a.c(parcelF, dVar2);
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
        Parcel parcelA = a(parcelF, 3);
        n3.b bVarG = n3.d.g(parcelA.readStrongBinder());
        parcelA.recycle();
        return bVarG;
    }
}
