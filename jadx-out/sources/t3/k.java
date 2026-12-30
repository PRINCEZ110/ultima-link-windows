package t3;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.StrictMode;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import c3.m;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class k implements n3.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fragment f10353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u3.i f10354b;

    public k(SupportMapFragment supportMapFragment, u3.i iVar) {
        this.f10354b = iVar;
        m.d(supportMapFragment);
        this.f10353a = supportMapFragment;
    }

    @Override // n3.c
    public final void a() {
        try {
            u3.i iVar = this.f10354b;
            iVar.g(iVar.f(), 5);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // n3.c
    public final void b(Activity activity, Bundle bundle, Bundle bundle2) {
        GoogleMapOptions googleMapOptions = (GoogleMapOptions) bundle.getParcelable("MapOptions");
        try {
            Bundle bundle3 = new Bundle();
            u3.f.d0(bundle2, bundle3);
            u3.i iVar = this.f10354b;
            n3.d dVar = new n3.d(activity);
            Parcel parcelF = iVar.f();
            com.google.android.gms.internal.maps.g.b(parcelF, dVar);
            com.google.android.gms.internal.maps.g.a(parcelF, googleMapOptions);
            com.google.android.gms.internal.maps.g.a(parcelF, bundle3);
            iVar.g(parcelF, 2);
            u3.f.d0(bundle3, bundle2);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // n3.c
    public final View c(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            u3.f.d0(bundle, bundle2);
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
            try {
                u3.i iVar = this.f10354b;
                n3.d dVar = new n3.d(layoutInflater);
                n3.d dVar2 = new n3.d(viewGroup);
                Parcel parcelF = iVar.f();
                com.google.android.gms.internal.maps.g.b(parcelF, dVar);
                com.google.android.gms.internal.maps.g.b(parcelF, dVar2);
                com.google.android.gms.internal.maps.g.a(parcelF, bundle2);
                Parcel parcelB = iVar.b(parcelF, 4);
                n3.b bVarG = n3.d.g(parcelB.readStrongBinder());
                parcelB.recycle();
                StrictMode.setThreadPolicy(threadPolicy);
                u3.f.d0(bundle2, bundle);
                return (View) n3.d.h(bVarG);
            } catch (Throwable th) {
                StrictMode.setThreadPolicy(threadPolicy);
                throw th;
            }
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // n3.c
    public final void d() {
        try {
            u3.i iVar = this.f10354b;
            iVar.g(iVar.f(), 6);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // n3.c
    public final void e() {
        try {
            u3.i iVar = this.f10354b;
            iVar.g(iVar.f(), 7);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // n3.c
    public final void f(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            u3.f.d0(bundle, bundle2);
            u3.i iVar = this.f10354b;
            Parcel parcelF = iVar.f();
            com.google.android.gms.internal.maps.g.a(parcelF, bundle2);
            Parcel parcelB = iVar.b(parcelF, 10);
            if (parcelB.readInt() != 0) {
                bundle2.readFromParcel(parcelB);
            }
            parcelB.recycle();
            u3.f.d0(bundle2, bundle);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // n3.c
    public final void g() {
        try {
            u3.i iVar = this.f10354b;
            iVar.g(iVar.f(), 8);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // n3.c
    public final void h(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            u3.f.d0(bundle, bundle2);
            Bundle arguments = this.f10353a.getArguments();
            if (arguments != null && arguments.containsKey("MapOptions")) {
                u3.f.e0(bundle2, "MapOptions", arguments.getParcelable("MapOptions"));
            }
            u3.i iVar = this.f10354b;
            Parcel parcelF = iVar.f();
            com.google.android.gms.internal.maps.g.a(parcelF, bundle2);
            iVar.g(parcelF, 3);
            u3.f.d0(bundle2, bundle);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void i(c cVar) {
        try {
            u3.i iVar = this.f10354b;
            e eVar = new e(cVar, 1);
            Parcel parcelF = iVar.f();
            com.google.android.gms.internal.maps.g.b(parcelF, eVar);
            iVar.g(parcelF, 12);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // n3.c
    public final void onLowMemory() {
        try {
            u3.i iVar = this.f10354b;
            iVar.g(iVar.f(), 9);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // n3.c
    public final void onStart() {
        try {
            u3.i iVar = this.f10354b;
            iVar.g(iVar.f(), 15);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // n3.c
    public final void onStop() {
        try {
            u3.i iVar = this.f10354b;
            iVar.g(iVar.f(), 16);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }
}
