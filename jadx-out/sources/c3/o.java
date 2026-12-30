package c3;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.zzk;

/* JADX INFO: loaded from: classes.dex */
public final class o extends com.google.android.gms.internal.location.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f2853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2854c;

    public o(c cVar, int i3) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", 2);
        this.f2853b = cVar;
        this.f2854c = i3;
    }

    @Override // com.google.android.gms.internal.location.b
    public final boolean f(int i3, Parcel parcel, Parcel parcel2) {
        if (i3 == 1) {
            int i6 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) q3.a.a(parcel, Bundle.CREATOR);
            q3.a.b(parcel);
            m.e(this.f2853b, "onPostInitComplete can be called only once per call to getRemoteService");
            c cVar = this.f2853b;
            int i7 = this.f2854c;
            cVar.getClass();
            q qVar = new q(cVar, i6, strongBinder, bundle);
            n nVar = cVar.f2816e;
            nVar.sendMessage(nVar.obtainMessage(1, i7, -1, qVar));
            this.f2853b = null;
        } else if (i3 == 2) {
            parcel.readInt();
            q3.a.b(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i3 != 3) {
                return false;
            }
            int i8 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            zzk zzkVar = (zzk) q3.a.a(parcel, zzk.CREATOR);
            q3.a.b(parcel);
            c cVar2 = this.f2853b;
            m.e(cVar2, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            m.d(zzkVar);
            cVar2.f2830u = zzkVar;
            if (cVar2 instanceof com.google.android.gms.internal.location.g) {
                ConnectionTelemetryConfiguration connectionTelemetryConfiguration = zzkVar.f3485d;
                e eVarB = e.b();
                RootTelemetryConfiguration rootTelemetryConfiguration = connectionTelemetryConfiguration == null ? null : connectionTelemetryConfiguration.f3434a;
                synchronized (eVarB) {
                    try {
                        if (rootTelemetryConfiguration == null) {
                            rootTelemetryConfiguration = e.f2834c;
                        } else {
                            RootTelemetryConfiguration rootTelemetryConfiguration2 = (RootTelemetryConfiguration) eVarB.f2836a;
                            if (rootTelemetryConfiguration2 == null || rootTelemetryConfiguration2.f3461a < rootTelemetryConfiguration.f3461a) {
                            }
                        }
                        eVarB.f2836a = rootTelemetryConfiguration;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            Bundle bundle2 = zzkVar.f3482a;
            m.e(this.f2853b, "onPostInitComplete can be called only once per call to getRemoteService");
            c cVar3 = this.f2853b;
            int i9 = this.f2854c;
            cVar3.getClass();
            q qVar2 = new q(cVar3, i8, strongBinder2, bundle2);
            n nVar2 = cVar3.f2816e;
            nVar2.sendMessage(nVar2.obtainMessage(1, i9, -1, qVar2));
            this.f2853b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
