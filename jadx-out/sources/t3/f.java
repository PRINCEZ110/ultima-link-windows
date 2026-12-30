package t3;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import c3.m;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class f implements n3.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f10339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u3.j f10340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f10341c;

    public f(MapView mapView, u3.j jVar) {
        this.f10340b = jVar;
        m.d(mapView);
        this.f10339a = mapView;
    }

    @Override // n3.c
    public final void a() {
        try {
            u3.j jVar = this.f10340b;
            jVar.g(jVar.f(), 3);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // n3.c
    public final void b(Activity activity, Bundle bundle, Bundle bundle2) {
        throw new UnsupportedOperationException("onInflate not allowed on MapViewDelegate");
    }

    @Override // n3.c
    public final View c(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        throw new UnsupportedOperationException("onCreateView not allowed on MapViewDelegate");
    }

    @Override // n3.c
    public final void d() {
        try {
            u3.j jVar = this.f10340b;
            jVar.g(jVar.f(), 4);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // n3.c
    public final void e() {
        throw new UnsupportedOperationException("onDestroyView not allowed on MapViewDelegate");
    }

    @Override // n3.c
    public final void f(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            u3.f.d0(bundle, bundle2);
            u3.j jVar = this.f10340b;
            Parcel parcelF = jVar.f();
            com.google.android.gms.internal.maps.g.a(parcelF, bundle2);
            Parcel parcelB = jVar.b(parcelF, 7);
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
            u3.j jVar = this.f10340b;
            jVar.g(jVar.f(), 5);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // n3.c
    public final void h(Bundle bundle) {
        ViewGroup viewGroup = this.f10339a;
        u3.j jVar = this.f10340b;
        try {
            Bundle bundle2 = new Bundle();
            u3.f.d0(bundle, bundle2);
            Parcel parcelF = jVar.f();
            com.google.android.gms.internal.maps.g.a(parcelF, bundle2);
            jVar.g(parcelF, 2);
            u3.f.d0(bundle2, bundle);
            Parcel parcelB = jVar.b(jVar.f(), 8);
            n3.b bVarG = n3.d.g(parcelB.readStrongBinder());
            parcelB.recycle();
            this.f10341c = (View) n3.d.h(bVarG);
            viewGroup.removeAllViews();
            viewGroup.addView(this.f10341c);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void i(c cVar) {
        try {
            u3.j jVar = this.f10340b;
            e eVar = new e(cVar, 0);
            Parcel parcelF = jVar.f();
            com.google.android.gms.internal.maps.g.b(parcelF, eVar);
            jVar.g(parcelF, 9);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // n3.c
    public final void onLowMemory() {
        try {
            u3.j jVar = this.f10340b;
            jVar.g(jVar.f(), 6);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // n3.c
    public final void onStart() {
        try {
            u3.j jVar = this.f10340b;
            jVar.g(jVar.f(), 12);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // n3.c
    public final void onStop() {
        try {
            u3.j jVar = this.f10340b;
            jVar.g(jVar.f(), 13);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }
}
