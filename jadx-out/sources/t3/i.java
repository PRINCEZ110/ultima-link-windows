package t3;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import c3.m;
import com.google.android.gms.maps.StreetViewPanoramaView;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class i implements n3.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f10346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u3.d f10347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f10348c;

    public i(StreetViewPanoramaView streetViewPanoramaView, u3.d dVar) {
        m.d(dVar);
        this.f10347b = dVar;
        m.d(streetViewPanoramaView);
        this.f10346a = streetViewPanoramaView;
    }

    @Override // n3.c
    public final void a() {
        try {
            u3.d dVar = this.f10347b;
            dVar.g(dVar.f(), 3);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // n3.c
    public final void b(Activity activity, Bundle bundle, Bundle bundle2) {
        throw new UnsupportedOperationException("onInflate not allowed on StreetViewPanoramaViewDelegate");
    }

    @Override // n3.c
    public final View c(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        throw new UnsupportedOperationException("onCreateView not allowed on StreetViewPanoramaViewDelegate");
    }

    @Override // n3.c
    public final void d() {
        try {
            u3.d dVar = this.f10347b;
            dVar.g(dVar.f(), 4);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // n3.c
    public final void e() {
        throw new UnsupportedOperationException("onDestroyView not allowed on StreetViewPanoramaViewDelegate");
    }

    @Override // n3.c
    public final void f(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            u3.f.d0(bundle, bundle2);
            u3.d dVar = this.f10347b;
            Parcel parcelF = dVar.f();
            com.google.android.gms.internal.maps.g.a(parcelF, bundle2);
            Parcel parcelB = dVar.b(parcelF, 7);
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
            u3.d dVar = this.f10347b;
            dVar.g(dVar.f(), 5);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // n3.c
    public final void h(Bundle bundle) {
        ViewGroup viewGroup = this.f10346a;
        u3.d dVar = this.f10347b;
        try {
            Bundle bundle2 = new Bundle();
            u3.f.d0(bundle, bundle2);
            Parcel parcelF = dVar.f();
            com.google.android.gms.internal.maps.g.a(parcelF, bundle2);
            dVar.g(parcelF, 2);
            u3.f.d0(bundle2, bundle);
            Parcel parcelB = dVar.b(dVar.f(), 8);
            n3.b bVarG = n3.d.g(parcelB.readStrongBinder());
            parcelB.recycle();
            this.f10348c = (View) n3.d.h(bVarG);
            viewGroup.removeAllViews();
            viewGroup.addView(this.f10348c);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void i() {
        try {
            u3.d dVar = this.f10347b;
            h hVar = new h("com.google.android.gms.maps.internal.IOnStreetViewPanoramaReadyCallback", 1);
            Parcel parcelF = dVar.f();
            com.google.android.gms.internal.maps.g.b(parcelF, hVar);
            dVar.g(parcelF, 9);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // n3.c
    public final void onLowMemory() {
        try {
            u3.d dVar = this.f10347b;
            dVar.g(dVar.f(), 6);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // n3.c
    public final void onStart() {
        try {
            u3.d dVar = this.f10347b;
            dVar.g(dVar.f(), 10);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // n3.c
    public final void onStop() {
        try {
            u3.d dVar = this.f10347b;
            dVar.g(dVar.f(), 11);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }
}
