package u3;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.maps.GoogleMapOptions;

/* JADX INFO: loaded from: classes.dex */
public final class g extends com.google.android.gms.internal.location.a {
    public final b h() {
        b bVar;
        Parcel parcelB = b(f(), 4);
        IBinder strongBinder = parcelB.readStrongBinder();
        if (strongBinder == null) {
            bVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            bVar = iInterfaceQueryLocalInterface instanceof b ? (b) iInterfaceQueryLocalInterface : new b(strongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", 1);
        }
        parcelB.recycle();
        return bVar;
    }

    public final i i(n3.d dVar) {
        i iVar;
        Parcel parcelF = f();
        com.google.android.gms.internal.maps.g.b(parcelF, dVar);
        Parcel parcelB = b(parcelF, 2);
        IBinder strongBinder = parcelB.readStrongBinder();
        if (strongBinder == null) {
            iVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapFragmentDelegate");
            iVar = iInterfaceQueryLocalInterface instanceof i ? (i) iInterfaceQueryLocalInterface : new i(strongBinder, "com.google.android.gms.maps.internal.IMapFragmentDelegate", 1);
        }
        parcelB.recycle();
        return iVar;
    }

    public final j j(n3.d dVar, GoogleMapOptions googleMapOptions) {
        j jVar;
        Parcel parcelF = f();
        com.google.android.gms.internal.maps.g.b(parcelF, dVar);
        com.google.android.gms.internal.maps.g.a(parcelF, googleMapOptions);
        Parcel parcelB = b(parcelF, 3);
        IBinder strongBinder = parcelB.readStrongBinder();
        if (strongBinder == null) {
            jVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            jVar = iInterfaceQueryLocalInterface instanceof j ? (j) iInterfaceQueryLocalInterface : new j(strongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", 1);
        }
        parcelB.recycle();
        return jVar;
    }

    public final d k(n3.d dVar) {
        d dVar2;
        Parcel parcelF = f();
        com.google.android.gms.internal.maps.g.b(parcelF, dVar);
        parcelF.writeInt(0);
        Parcel parcelB = b(parcelF, 7);
        IBinder strongBinder = parcelB.readStrongBinder();
        if (strongBinder == null) {
            dVar2 = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IStreetViewPanoramaViewDelegate");
            dVar2 = iInterfaceQueryLocalInterface instanceof d ? (d) iInterfaceQueryLocalInterface : new d(strongBinder, "com.google.android.gms.maps.internal.IStreetViewPanoramaViewDelegate", 1);
        }
        parcelB.recycle();
        return dVar2;
    }

    public final com.google.android.gms.internal.maps.j l() {
        com.google.android.gms.internal.maps.j hVar;
        Parcel parcelB = b(f(), 5);
        IBinder strongBinder = parcelB.readStrongBinder();
        int i3 = com.google.android.gms.internal.maps.i.f3631b;
        if (strongBinder == null) {
            hVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            hVar = iInterfaceQueryLocalInterface instanceof com.google.android.gms.internal.maps.j ? (com.google.android.gms.internal.maps.j) iInterfaceQueryLocalInterface : new com.google.android.gms.internal.maps.h(strongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", 1);
        }
        parcelB.recycle();
        return hVar;
    }
}
