package c3;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.view.View;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.zax;
import com.google.android.gms.dynamic.RemoteCreator$RemoteCreatorException;

/* JADX INFO: loaded from: classes.dex */
public final class e implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static e f2833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final RootTelemetryConfiguration f2834c = new RootTelemetryConfiguration(0, 0, 0, false, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f2835d = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f2836a;

    public /* synthetic */ e(Object obj) {
        this.f2836a = obj;
    }

    public static synchronized e b() {
        try {
            if (f2833b == null) {
                f2833b = new e();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2833b;
    }

    public static View e(Context context, int i3, int i6) throws RemoteCreator$RemoteCreatorException {
        e eVar = f2835d;
        try {
            return (View) n3.d.h(((i) eVar.d(context)).h(new n3.d(context), new zax(1, i3, i6, null)));
        } catch (Exception e7) {
            throw new RemoteCreator$RemoteCreatorException("Could not get button with size " + i3 + " and color " + i6, e7);
        }
    }

    @Override // c3.b
    public void a(ConnectionResult connectionResult) {
        x3.a aVar = (x3.a) this.f2836a;
        if (connectionResult.f3386b == 0) {
            aVar.g(null, aVar.f2832w);
            return;
        }
        e eVar = aVar.f2824o;
        if (eVar != null) {
            ((com.google.android.gms.common.api.g) eVar.f2836a).b(connectionResult);
        }
    }

    public i c(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ISignInButtonCreator");
        return iInterfaceQueryLocalInterface instanceof i ? (i) iInterfaceQueryLocalInterface : new i(iBinder, "com.google.android.gms.common.internal.ISignInButtonCreator", 2);
    }

    public Object d(Context context) throws RemoteCreator$RemoteCreatorException {
        Context contextCreatePackageContext;
        if (((i) this.f2836a) == null) {
            m.d(context);
            int i3 = z2.d.f11141c;
            try {
                contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 3);
            } catch (PackageManager.NameNotFoundException unused) {
                contextCreatePackageContext = null;
            }
            if (contextCreatePackageContext == null) {
                throw new RemoteCreator$RemoteCreatorException("Could not get remote context.");
            }
            try {
                this.f2836a = c((IBinder) contextCreatePackageContext.getClassLoader().loadClass("com.google.android.gms.common.ui.SignInButtonCreatorImpl").newInstance());
            } catch (ClassNotFoundException e7) {
                throw new RemoteCreator$RemoteCreatorException("Could not load creator class.", e7);
            } catch (IllegalAccessException e8) {
                throw new RemoteCreator$RemoteCreatorException("Could not access creator.", e8);
            } catch (InstantiationException e9) {
                throw new RemoteCreator$RemoteCreatorException("Could not instantiate creator.", e9);
            }
        }
        return (i) this.f2836a;
    }
}
