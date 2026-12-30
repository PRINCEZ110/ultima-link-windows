package a3;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public final class z extends s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y3.c f170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f171c;

    public z(f fVar, y3.c cVar) {
        super(4);
        this.f170b = cVar;
        this.f171c = fVar;
    }

    @Override // a3.s
    public final boolean a(o oVar) {
        if (oVar.f.get(this.f171c) == null) {
            return false;
        }
        throw new ClassCastException();
    }

    @Override // a3.s
    public final Feature[] b(o oVar) {
        if (oVar.f.get(this.f171c) == null) {
            return null;
        }
        throw new ClassCastException();
    }

    @Override // a3.s
    public final void c(Status status) {
        this.f170b.a(new ApiException(status));
    }

    @Override // a3.s
    public final void d(Exception exc) {
        this.f170b.a(exc);
    }

    @Override // a3.s
    public final void e(o oVar) throws DeadObjectException {
        try {
            h(oVar);
        } catch (DeadObjectException e7) {
            c(s.g(e7));
            throw e7;
        } catch (RemoteException e8) {
            c(s.g(e8));
        } catch (RuntimeException e9) {
            this.f170b.a(e9);
        }
    }

    public final void h(o oVar) {
        if (oVar.f.remove(this.f171c) != null) {
            throw new ClassCastException();
        }
        y3.c cVar = this.f170b;
        Boolean bool = Boolean.FALSE;
        y3.j jVar = cVar.f10894a;
        synchronized (jVar.f10904a) {
            try {
                if (jVar.f10906c) {
                    return;
                }
                jVar.f10906c = true;
                jVar.f10908e = bool;
                jVar.f10905b.b(jVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // a3.s
    public final /* bridge */ /* synthetic */ void f(a0.u uVar, boolean z4) {
    }
}
