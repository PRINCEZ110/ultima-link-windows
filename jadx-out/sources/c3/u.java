package c3;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class u implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f2870a;

    public /* synthetic */ u(v vVar) {
        this.f2870a = vVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i3 = message.what;
        if (i3 == 0) {
            synchronized (this.f2870a.f2874a) {
                try {
                    s sVar = (s) message.obj;
                    t tVar = (t) this.f2870a.f2874a.get(sVar);
                    if (tVar != null && tVar.f2864a.isEmpty()) {
                        if (tVar.f2866c) {
                            tVar.f2869g.f2876c.removeMessages(1, tVar.f2868e);
                            v vVar = tVar.f2869g;
                            vVar.f2877d.a(vVar.f2875b, tVar);
                            tVar.f2866c = false;
                            tVar.f2865b = 2;
                        }
                        this.f2870a.f2874a.remove(sVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        if (i3 != 1) {
            return false;
        }
        synchronized (this.f2870a.f2874a) {
            try {
                s sVar2 = (s) message.obj;
                t tVar2 = (t) this.f2870a.f2874a.get(sVar2);
                if (tVar2 != null && tVar2.f2865b == 3) {
                    Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback ".concat(String.valueOf(sVar2)), new Exception());
                    ComponentName componentName = tVar2.f;
                    if (componentName == null) {
                        sVar2.getClass();
                        componentName = null;
                    }
                    if (componentName == null) {
                        String str = sVar2.f2862b;
                        m.d(str);
                        componentName = new ComponentName(str, "unknown");
                    }
                    tVar2.onServiceDisconnected(componentName);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }
}
