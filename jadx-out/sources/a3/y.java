package a3;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class y extends s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y3.c f168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z2.e f169d;

    public y(int i3, x xVar, y3.c cVar, z2.e eVar) {
        super(i3);
        this.f168c = cVar;
        this.f167b = xVar;
        this.f169d = eVar;
        if (i3 == 2 && xVar.f164c) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // a3.s
    public final boolean a(o oVar) {
        return this.f167b.f164c;
    }

    @Override // a3.s
    public final Feature[] b(o oVar) {
        return (Feature[]) this.f167b.f165d;
    }

    @Override // a3.s
    public final void c(Status status) {
        this.f169d.getClass();
        this.f168c.a(status.f3402c != null ? new ResolvableApiException(status) : new ApiException(status));
    }

    @Override // a3.s
    public final void d(Exception exc) {
        this.f168c.a(exc);
    }

    @Override // a3.s
    public final void e(o oVar) throws DeadObjectException {
        y3.c cVar = this.f168c;
        try {
            x xVar = this.f167b;
            ((h) ((a0.u) xVar.f166e).f38b).accept(oVar.f125b, cVar);
        } catch (DeadObjectException e7) {
            throw e7;
        } catch (RemoteException e8) {
            c(s.g(e8));
        } catch (RuntimeException e9) {
            cVar.a(e9);
        }
    }

    @Override // a3.s
    public final void f(a0.u uVar, boolean z4) {
        Boolean boolValueOf = Boolean.valueOf(z4);
        Map map = (Map) uVar.f39c;
        y3.c cVar = this.f168c;
        map.put(cVar, boolValueOf);
        y3.j jVar = cVar.f10894a;
        a0.u uVar2 = new a0.u(2, uVar, cVar);
        jVar.getClass();
        jVar.f10905b.a(new y3.f(y3.d.f10895a, uVar2));
        jVar.g();
    }
}
