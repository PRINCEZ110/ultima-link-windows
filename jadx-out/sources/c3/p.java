package c3;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final class p implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f2856b;

    public p(c cVar, int i3) {
        this.f2856b = cVar;
        this.f2855a = i3;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i3;
        int i6;
        c cVar = this.f2856b;
        if (iBinder == null) {
            synchronized (cVar.f) {
                i3 = cVar.m;
            }
            if (i3 == 3) {
                cVar.f2829t = true;
                i6 = 5;
            } else {
                i6 = 4;
            }
            n nVar = cVar.f2816e;
            nVar.sendMessage(nVar.obtainMessage(i6, cVar.f2831v.get(), 16));
            return;
        }
        synchronized (cVar.f2817g) {
            try {
                c cVar2 = this.f2856b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                cVar2.f2818h = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof l)) ? new l(iBinder) : (l) iInterfaceQueryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        c cVar3 = this.f2856b;
        int i7 = this.f2855a;
        r rVar = new r(cVar3, 0);
        n nVar2 = cVar3.f2816e;
        nVar2.sendMessage(nVar2.obtainMessage(7, i7, -1, rVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        c cVar;
        synchronized (this.f2856b.f2817g) {
            cVar = this.f2856b;
            cVar.f2818h = null;
        }
        int i3 = this.f2855a;
        n nVar = cVar.f2816e;
        nVar.sendMessage(nVar.obtainMessage(6, i3, 1));
    }
}
