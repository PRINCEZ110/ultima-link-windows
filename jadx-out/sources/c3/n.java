package c3;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes.dex */
public final class n extends p3.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f2852a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(c cVar, Looper looper) {
        super(looper, 1);
        this.f2852a = cVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        if (this.f2852a.f2831v.get() != message.arg1) {
            int i3 = message.what;
            if (i3 == 2 || i3 == 1 || i3 == 7) {
                j jVar = (j) message.obj;
                jVar.getClass();
                jVar.c();
                return;
            }
            return;
        }
        int i6 = message.what;
        if ((i6 == 1 || i6 == 7 || i6 == 4 || i6 == 5) && !this.f2852a.isConnecting()) {
            j jVar2 = (j) message.obj;
            jVar2.getClass();
            jVar2.c();
            return;
        }
        int i7 = message.what;
        if (i7 == 4) {
            c cVar = this.f2852a;
            cVar.f2828s = new ConnectionResult(message.arg2);
            if (!cVar.f2829t && !TextUtils.isEmpty(cVar.p()) && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName(cVar.p());
                    c cVar2 = this.f2852a;
                    if (!cVar2.f2829t) {
                        cVar2.u(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            c cVar3 = this.f2852a;
            ConnectionResult connectionResult = cVar3.f2828s;
            if (connectionResult == null) {
                connectionResult = new ConnectionResult(8);
            }
            cVar3.f2819i.a(connectionResult);
            System.currentTimeMillis();
            return;
        }
        if (i7 == 5) {
            c cVar4 = this.f2852a;
            ConnectionResult connectionResult2 = cVar4.f2828s;
            if (connectionResult2 == null) {
                connectionResult2 = new ConnectionResult(8);
            }
            cVar4.f2819i.a(connectionResult2);
            System.currentTimeMillis();
            return;
        }
        if (i7 == 3) {
            Object obj = message.obj;
            this.f2852a.f2819i.a(new ConnectionResult(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null));
            System.currentTimeMillis();
            return;
        }
        if (i7 == 6) {
            this.f2852a.u(5, null);
            e eVar = this.f2852a.f2823n;
            if (eVar != null) {
                ((com.google.android.gms.common.api.f) eVar.f2836a).a(message.arg2);
            }
            this.f2852a.s();
            c.t(this.f2852a, 5, 1, null);
            return;
        }
        if (i7 == 2 && !this.f2852a.a()) {
            j jVar3 = (j) message.obj;
            jVar3.getClass();
            jVar3.c();
            return;
        }
        int i8 = message.what;
        if (i8 != 2 && i8 != 1 && i8 != 7) {
            Log.wtf("GmsClient", a3.n.e(i8, "Don't know how to handle message: "), new Exception());
            return;
        }
        j jVar4 = (j) message.obj;
        synchronized (jVar4) {
            try {
                bool = jVar4.f2843a;
                if (jVar4.f2844b) {
                    Log.w("GmsClient", "Callback proxy " + jVar4.toString() + " being reused. This is not safe.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bool != null) {
            c cVar5 = jVar4.f;
            int i9 = jVar4.f2846d;
            if (i9 != 0) {
                cVar5.u(1, null);
                Bundle bundle = jVar4.f2847e;
                jVar4.a(new ConnectionResult(i9, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
            } else if (!jVar4.b()) {
                cVar5.u(1, null);
                jVar4.a(new ConnectionResult(8, null));
            }
        }
        synchronized (jVar4) {
            jVar4.f2844b = true;
        }
        jVar4.c();
    }
}
