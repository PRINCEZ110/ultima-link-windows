package t3;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g extends n3.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MapView f10342e;
    public final Context f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a2.c f10343g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final GoogleMapOptions f10344h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f10345i = new ArrayList();

    public g(MapView mapView, Context context, GoogleMapOptions googleMapOptions) {
        this.f10342e = mapView;
        this.f = context;
        this.f10344h = googleMapOptions;
    }

    @Override // n3.a
    public final void a(a2.c cVar) {
        this.f10343g = cVar;
        ArrayList arrayList = this.f10345i;
        Context context = this.f;
        if (this.f9246a == null) {
            try {
                synchronized (b.class) {
                    b.a(context);
                }
                u3.j jVarJ = m2.a.S(context).j(new n3.d(context), this.f10344h);
                if (jVarJ == null) {
                    return;
                }
                this.f10343g.x(new f(this.f10342e, jVarJ));
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ((f) this.f9246a).i((c) obj);
                }
                arrayList.clear();
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            } catch (GooglePlayServicesNotAvailableException unused) {
            }
        }
    }
}
