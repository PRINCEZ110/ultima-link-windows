package t3;

import a3.n;
import android.os.BadParcelableException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class e extends com.google.android.gms.internal.location.b implements u3.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f10338c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(c cVar, int i3) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", 1);
        this.f10337b = i3;
        this.f10338c = cVar;
    }

    @Override // u3.a
    public final void c(u3.h hVar) {
        switch (this.f10337b) {
            case 0:
                this.f10338c.onMapReady(new a(hVar));
                break;
            default:
                this.f10338c.onMapReady(new a(hVar));
                break;
        }
    }

    @Override // com.google.android.gms.internal.location.b
    public final boolean f(int i3, Parcel parcel, Parcel parcel2) {
        u3.h hVar;
        if (i3 != 1) {
            return false;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            hVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
            hVar = iInterfaceQueryLocalInterface instanceof u3.h ? (u3.h) iInterfaceQueryLocalInterface : new u3.h(strongBinder, "com.google.android.gms.maps.internal.IGoogleMapDelegate", 1);
        }
        int i6 = com.google.android.gms.internal.maps.g.f3630a;
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(n.e(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
        c(hVar);
        parcel2.writeNoException();
        return true;
    }
}
