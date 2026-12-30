package c3;

import android.os.Parcel;
import com.google.android.gms.common.internal.zax;

/* JADX INFO: loaded from: classes.dex */
public final class i extends com.google.android.gms.internal.location.a {
    public final n3.b h(n3.d dVar, zax zaxVar) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f3564c);
        int i3 = p3.a.f9800a;
        parcelObtain.writeStrongBinder(dVar);
        parcelObtain.writeInt(1);
        zaxVar.writeToParcel(parcelObtain, 0);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            try {
                this.f3563b.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                parcelObtain.recycle();
                n3.b bVarG = n3.d.g(parcelObtain2.readStrongBinder());
                parcelObtain2.recycle();
                return bVarG;
            } catch (RuntimeException e7) {
                parcelObtain2.recycle();
                throw e7;
            }
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }
}
