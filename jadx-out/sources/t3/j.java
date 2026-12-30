package t3;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.maps.StreetViewPanoramaView;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j extends n3.a {
    public a2.c f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f10351h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Context f10352i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10349e = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f10350g = new ArrayList();

    public j(StreetViewPanoramaView streetViewPanoramaView, Context context) {
        this.f10351h = streetViewPanoramaView;
        this.f10352i = context;
    }

    @Override // n3.a
    public final void a(a2.c cVar) {
        switch (this.f10349e) {
            case 0:
                this.f = cVar;
                ArrayList arrayList = this.f10350g;
                Context context = this.f10352i;
                if (this.f9246a == null) {
                    try {
                        synchronized (b.class) {
                            b.a(context);
                        }
                        this.f.x(new i((StreetViewPanoramaView) this.f10351h, m2.a.S(context).k(new n3.d(context))));
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj = arrayList.get(i3);
                            i3++;
                            if (obj != null) {
                                throw new ClassCastException();
                            }
                            ((i) this.f9246a).i();
                        }
                        arrayList.clear();
                        return;
                    } catch (RemoteException e7) {
                        throw new RuntimeRemoteException(e7);
                    } catch (GooglePlayServicesNotAvailableException unused) {
                        return;
                    }
                }
                return;
            default:
                this.f = cVar;
                d();
                return;
        }
    }

    public void d() {
        ArrayList arrayList = this.f10350g;
        Activity activity = (Activity) this.f10352i;
        if (activity == null || this.f == null || this.f9246a != null) {
            return;
        }
        try {
            synchronized (b.class) {
                b.a(activity);
            }
            u3.i iVarI = m2.a.S((Activity) this.f10352i).i(new n3.d((Activity) this.f10352i));
            if (iVarI == null) {
                return;
            }
            this.f.x(new k((SupportMapFragment) this.f10351h, iVarI));
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((k) this.f9246a).i((c) obj);
            }
            arrayList.clear();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        } catch (GooglePlayServicesNotAvailableException unused) {
        }
    }

    public j(SupportMapFragment supportMapFragment) {
        this.f10351h = supportMapFragment;
    }
}
