package t3;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import c3.m;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.maps.MapsInitializer$Renderer;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f10333a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static MapsInitializer$Renderer f10334b = MapsInitializer$Renderer.f3770a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static u3.b f10335c;

    public static synchronized int a(Context context) {
        try {
            m.e(context, "Context is null");
            Log.d("b", "preferredRenderer: ".concat("null"));
            if (!f10333a) {
                try {
                    u3.g gVarS = m2.a.S(context);
                    try {
                        u3.b bVarH = gVarS.h();
                        m.d(bVarH);
                        f10335c = bVarH;
                        com.google.android.gms.internal.maps.j jVarL = gVarS.l();
                        if (no.nordicsemi.android.support.v18.scanner.b.f == null) {
                            m.e(jVarL, "delegate must not be null");
                            no.nordicsemi.android.support.v18.scanner.b.f = jVarL;
                        }
                        f10333a = true;
                        try {
                            Parcel parcelB = gVarS.b(gVarS.f(), 9);
                            int i3 = parcelB.readInt();
                            parcelB.recycle();
                            if (i3 == 2) {
                                f10334b = MapsInitializer$Renderer.f3771b;
                            }
                            n3.d dVar = new n3.d(context);
                            Parcel parcelF = gVarS.f();
                            com.google.android.gms.internal.maps.g.b(parcelF, dVar);
                            parcelF.writeInt(0);
                            gVarS.g(parcelF, 10);
                        } catch (RemoteException e7) {
                            Log.e("b", "Failed to retrieve renderer type or log initialization.", e7);
                        }
                        Log.d("b", "loadedRenderer: ".concat(String.valueOf(f10334b)));
                    } catch (RemoteException e8) {
                        throw new RuntimeRemoteException(e8);
                    }
                } catch (GooglePlayServicesNotAvailableException e9) {
                    return e9.errorCode;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return 0;
    }
}
