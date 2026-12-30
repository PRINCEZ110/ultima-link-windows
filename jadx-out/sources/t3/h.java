package t3;

import a3.n;
import android.os.BadParcelableException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import c3.m;

/* JADX INFO: loaded from: classes.dex */
public final class h extends com.google.android.gms.internal.location.b {
    @Override // com.google.android.gms.internal.location.b
    public final boolean f(int i3, Parcel parcel, Parcel parcel2) {
        u3.c cVar;
        if (i3 != 1) {
            return false;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder != null) {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate");
            cVar = iInterfaceQueryLocalInterface instanceof u3.c ? (u3.c) iInterfaceQueryLocalInterface : new u3.c(strongBinder, "com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate", 1);
        } else {
            cVar = null;
        }
        int i6 = com.google.android.gms.internal.maps.g.f3630a;
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(n.e(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
        m.e(cVar, "delegate");
        throw null;
    }
}
