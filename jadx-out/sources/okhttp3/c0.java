package okhttp3;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import java.io.Closeable;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 implements Closeable {
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void b(Throwable th, okio.f fVar) throws Exception {
        boolean zIsTerminated;
        if (th != null) {
            try {
                a3.n.x(fVar);
                return;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                return;
            }
        }
        if (fVar instanceof AutoCloseable) {
            fVar.close();
            return;
        }
        if (!(fVar instanceof ExecutorService)) {
            if (fVar instanceof TypedArray) {
                ((TypedArray) fVar).recycle();
                return;
            } else if (fVar instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) fVar).release();
                return;
            } else {
                if (!(fVar instanceof MediaDrm)) {
                    throw new IllegalArgumentException();
                }
                ((MediaDrm) fVar).release();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) fVar;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z4 = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z4) {
                    executorService.shutdownNow();
                    z4 = true;
                }
            }
        }
        if (z4) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        w5.c.c(n());
    }

    public abstract long d();

    public abstract s m();

    public abstract okio.f n();

    public final String q() throws Exception {
        Charset charsetForName;
        okio.f fVarN = n();
        try {
            s sVarM = m();
            if (sVarM != null) {
                charsetForName = StandardCharsets.UTF_8;
                try {
                    String str = sVarM.f9548b;
                    if (str != null) {
                        charsetForName = Charset.forName(str);
                    }
                } catch (IllegalArgumentException unused) {
                }
            } else {
                charsetForName = StandardCharsets.UTF_8;
            }
            int iQ = fVarN.Q(w5.c.f10747e);
            if (iQ != -1) {
                if (iQ == 0) {
                    charsetForName = StandardCharsets.UTF_8;
                } else if (iQ == 1) {
                    charsetForName = StandardCharsets.UTF_16BE;
                } else if (iQ == 2) {
                    charsetForName = StandardCharsets.UTF_16LE;
                } else if (iQ == 3) {
                    charsetForName = w5.c.f;
                } else {
                    if (iQ != 4) {
                        throw new AssertionError();
                    }
                    charsetForName = w5.c.f10748g;
                }
            }
            String strO = fVarN.O(charsetForName);
            b(null, fVarN);
            return strO;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (fVarN != null) {
                    b(th, fVarN);
                }
                throw th2;
            }
        }
    }
}
