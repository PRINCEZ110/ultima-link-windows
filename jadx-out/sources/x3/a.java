package x3;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.appcompat.widget.z;
import c3.c;
import com.google.android.gms.common.api.f;
import com.google.android.gms.common.api.g;

/* JADX INFO: loaded from: classes.dex */
public final class a extends c implements com.google.android.gms.common.api.c {
    public final Bundle A;
    public final Integer B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f10771y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final z f10772z;

    public a(Context context, Looper looper, z zVar, Bundle bundle, f fVar, g gVar) {
        super(context, looper, 44, zVar, fVar, gVar);
        this.f10771y = true;
        this.f10772z = zVar;
        this.A = bundle;
        this.B = (Integer) zVar.f;
    }

    @Override // com.google.android.gms.common.api.c
    public final int f() {
        return 12451000;
    }

    @Override // c3.c, com.google.android.gms.common.api.c
    public final boolean k() {
        return this.f10771y;
    }

    @Override // c3.c
    public final IInterface l(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof b ? (b) iInterfaceQueryLocalInterface : new b(iBinder, "com.google.android.gms.signin.internal.ISignInService", 2);
    }

    @Override // c3.c
    public final Bundle n() {
        z zVar = this.f10772z;
        boolean zEquals = this.f2814c.getPackageName().equals((String) zVar.f1005c);
        Bundle bundle = this.A;
        if (!zEquals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) zVar.f1005c);
        }
        return bundle;
    }

    @Override // c3.c
    public final String p() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // c3.c
    public final String q() {
        return "com.google.android.gms.signin.service.START";
    }
}
