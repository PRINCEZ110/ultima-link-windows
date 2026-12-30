package a3;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f142a;

    public s(int i3) {
        this.f142a = i3;
    }

    public static Status g(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    public abstract boolean a(o oVar);

    public abstract Feature[] b(o oVar);

    public abstract void c(Status status);

    public abstract void d(Exception exc);

    public abstract void e(o oVar);

    public abstract void f(a0.u uVar, boolean z4);
}
