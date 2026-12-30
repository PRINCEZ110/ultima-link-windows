package t3;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import c3.m;
import com.google.android.gms.maps.model.AdvancedMarkerOptions;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u3.h f10331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a2.c f10332b;

    public a(u3.h hVar) {
        new HashMap();
        new HashMap();
        m.d(hVar);
        this.f10331a = hVar;
    }

    public final void a(MarkerOptions markerOptions) {
        if (markerOptions instanceof AdvancedMarkerOptions) {
            markerOptions.f3836q = 1;
        }
        try {
            u3.h hVar = this.f10331a;
            Parcel parcelF = hVar.f();
            com.google.android.gms.internal.maps.g.a(parcelF, markerOptions);
            Parcel parcelB = hVar.b(parcelF, 11);
            IBinder strongBinder = parcelB.readStrongBinder();
            int i3 = com.google.android.gms.internal.maps.a.f3623b;
            if (strongBinder != null) {
                strongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
            }
            parcelB.recycle();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }
}
