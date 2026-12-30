package e3;

import a3.o;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.appcompat.widget.z;
import c3.f;
import com.google.android.gms.common.Feature;

/* JADX INFO: loaded from: classes.dex */
public final class c extends c3.c {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final f f8421y;

    public c(Context context, Looper looper, z zVar, f fVar, o oVar, o oVar2) {
        super(context, looper, 270, zVar, oVar, oVar2);
        this.f8421y = fVar;
    }

    @Override // com.google.android.gms.common.api.c
    public final int f() {
        return 203400000;
    }

    @Override // c3.c
    public final IInterface l(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new a(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", 2);
    }

    @Override // c3.c
    public final Feature[] m() {
        return p3.b.f9802b;
    }

    @Override // c3.c
    public final Bundle n() {
        this.f8421y.getClass();
        return new Bundle();
    }

    @Override // c3.c
    public final String p() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // c3.c
    public final String q() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // c3.c
    public final boolean r() {
        return true;
    }
}
