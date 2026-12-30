package b6;

import java.io.IOException;
import okhttp3.internal.http2.ErrorCode;

/* JADX INFO: loaded from: classes.dex */
public final class n extends w5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2725b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f2727d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, r rVar) {
        super("OkHttp %s", oVar.f2732d);
        this.f2726c = oVar;
        this.f2727d = rVar;
    }

    @Override // w5.a
    public final void a() throws Throwable {
        int i3;
        v[] vVarArr;
        long j2;
        ErrorCode errorCode;
        switch (this.f2725b) {
            case 0:
                v vVar = (v) this.f2727d;
                o oVar = (o) ((n) this.f2726c).f2726c;
                try {
                    oVar.f2730b.b(vVar);
                    return;
                } catch (IOException e7) {
                    c6.i.f2931a.m(4, "Http2Connection.Listener failure for " + oVar.f2732d, e7);
                    try {
                        vVar.c(ErrorCode.PROTOCOL_ERROR, e7);
                        return;
                    } catch (IOException unused) {
                        return;
                    }
                }
            case 1:
                n nVar = (n) this.f2726c;
                androidx.appcompat.app.i iVar = (androidx.appcompat.app.i) this.f2727d;
                synchronized (((o) nVar.f2726c).f2746t) {
                    synchronized (((o) nVar.f2726c)) {
                        try {
                            int iC = ((o) nVar.f2726c).f2744r.c();
                            androidx.appcompat.app.i iVar2 = ((o) nVar.f2726c).f2744r;
                            iVar2.getClass();
                            for (int i6 = 0; i6 < 10; i6++) {
                                boolean z4 = true;
                                if (((1 << i6) & iVar.f361a) == 0) {
                                    z4 = false;
                                }
                                if (z4) {
                                    iVar2.d(i6, ((int[]) iVar.f362b)[i6]);
                                }
                            }
                            int iC2 = ((o) nVar.f2726c).f2744r.c();
                            vVarArr = null;
                            if (iC2 == -1 || iC2 == iC) {
                                j2 = 0;
                            } else {
                                j2 = iC2 - iC;
                                if (!((o) nVar.f2726c).f2731c.isEmpty()) {
                                    vVarArr = (v[]) ((o) nVar.f2726c).f2731c.values().toArray(new v[((o) nVar.f2726c).f2731c.size()]);
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    try {
                        o oVar2 = (o) nVar.f2726c;
                        oVar2.f2746t.b(oVar2.f2744r);
                    } catch (IOException e8) {
                        ((o) nVar.f2726c).d(e8);
                    }
                    break;
                }
                if (vVarArr != null) {
                    for (v vVar2 : vVarArr) {
                        synchronized (vVar2) {
                            vVar2.f2778b += j2;
                            if (j2 > 0) {
                                vVar2.notifyAll();
                            }
                        }
                    }
                }
                o.f2728w.execute(new h(nVar, new Object[]{((o) nVar.f2726c).f2732d}));
                return;
            default:
                o oVar3 = (o) this.f2726c;
                r rVar = (r) this.f2727d;
                ErrorCode errorCode2 = ErrorCode.INTERNAL_ERROR;
                IOException e9 = null;
                try {
                    rVar.m(this);
                    while (rVar.d(false, this)) {
                    }
                    errorCode = ErrorCode.NO_ERROR;
                    try {
                        try {
                            oVar3.b(errorCode, ErrorCode.CANCEL, null);
                        } catch (IOException e10) {
                            e9 = e10;
                            ErrorCode errorCode3 = ErrorCode.PROTOCOL_ERROR;
                            oVar3.b(errorCode3, errorCode3, e9);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        oVar3.b(errorCode, errorCode2, e9);
                        w5.c.c(rVar);
                        throw th;
                    }
                } catch (IOException e11) {
                    e9 = e11;
                    errorCode = errorCode2;
                } catch (Throwable th3) {
                    th = th3;
                    errorCode = errorCode2;
                    oVar3.b(errorCode, errorCode2, e9);
                    w5.c.c(rVar);
                    throw th;
                }
                w5.c.c(rVar);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(n nVar, Object[] objArr, v vVar) {
        super("OkHttp %s stream %d", objArr);
        this.f2726c = nVar;
        this.f2727d = vVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(n nVar, Object[] objArr, androidx.appcompat.app.i iVar) {
        super("OkHttp %s ACK Settings", objArr);
        this.f2726c = nVar;
        this.f2727d = iVar;
    }
}
