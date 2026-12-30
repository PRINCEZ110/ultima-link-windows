package b6;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import okhttp3.internal.http2.ErrorCode;

/* JADX INFO: loaded from: classes.dex */
public final class u extends okio.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2775k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f2776l;

    public /* synthetic */ u(int i3, Object obj) {
        this.f2775k = i3;
        this.f2776l = obj;
    }

    @Override // okio.c
    public IOException l(IOException iOException) {
        switch (this.f2775k) {
            case 0:
                SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
                if (iOException != null) {
                    socketTimeoutException.initCause(iOException);
                }
                return socketTimeoutException;
            case 1:
                SocketTimeoutException socketTimeoutException2 = new SocketTimeoutException("timeout");
                if (iOException != null) {
                    socketTimeoutException2.initCause(iOException);
                }
                return socketTimeoutException2;
            default:
                return super.l(iOException);
        }
    }

    @Override // okio.c
    public final void m() {
        switch (this.f2775k) {
            case 0:
                ((v) this.f2776l).e(ErrorCode.CANCEL);
                o oVar = ((v) this.f2776l).f2780d;
                synchronized (oVar) {
                    try {
                        long j2 = oVar.m;
                        long j5 = oVar.f2739l;
                        if (j2 < j5) {
                            return;
                        }
                        oVar.f2739l = j5 + 1;
                        oVar.f2740n = System.nanoTime() + 1000000000;
                        try {
                            oVar.f2735h.execute(new h(oVar, new Object[]{oVar.f2732d}));
                            return;
                        } catch (RejectedExecutionException unused) {
                            return;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 1:
                Socket socket = (Socket) this.f2776l;
                try {
                    socket.close();
                    return;
                } catch (AssertionError e7) {
                    if (e7.getCause() == null || e7.getMessage() == null || !e7.getMessage().contains("getsockname failed")) {
                        throw e7;
                    }
                    okio.j.f9646a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e7);
                    return;
                } catch (Exception e8) {
                    okio.j.f9646a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e8);
                    return;
                }
            default:
                ((y5.i) this.f2776l).a();
                return;
        }
    }

    public void n() {
        if (k()) {
            throw l(null);
        }
    }
}
