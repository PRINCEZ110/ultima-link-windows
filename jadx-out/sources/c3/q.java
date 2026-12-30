package c3;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes.dex */
public final class q extends j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IBinder f2857g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f2858h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(c cVar, int i3, IBinder iBinder, Bundle bundle) {
        super(cVar, i3, bundle);
        this.f2858h = cVar;
        this.f2857g = iBinder;
    }

    @Override // c3.j
    public final void a(ConnectionResult connectionResult) {
        e eVar = this.f2858h.f2824o;
        if (eVar != null) {
            ((com.google.android.gms.common.api.g) eVar.f2836a).b(connectionResult);
        }
        System.currentTimeMillis();
    }

    @Override // c3.j
    public final boolean b() {
        IBinder iBinder = this.f2857g;
        try {
            m.d(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            c cVar = this.f2858h;
            if (!cVar.p().equals(interfaceDescriptor)) {
                Log.w("GmsClient", "service descriptor mismatch: " + cVar.p() + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface iInterfaceL = cVar.l(iBinder);
            if (iInterfaceL == null || !(c.t(cVar, 2, 4, iInterfaceL) || c.t(cVar, 3, 4, iInterfaceL))) {
                return false;
            }
            cVar.f2828s = null;
            e eVar = cVar.f2823n;
            if (eVar == null) {
                return true;
            }
            ((com.google.android.gms.common.api.f) eVar.f2836a).onConnected();
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
