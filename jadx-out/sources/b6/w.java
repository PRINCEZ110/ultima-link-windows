package b6;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.http2.ErrorCode;

/* JADX INFO: loaded from: classes.dex */
public final class w implements Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Logger f2788g = Logger.getLogger(e.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final okio.e f2789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final okio.d f2791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2793e;
    public final c f;

    public w(okio.m mVar, boolean z4) {
        this.f2789a = mVar;
        this.f2790b = z4;
        okio.d dVar = new okio.d();
        this.f2791c = dVar;
        this.f = new c(dVar);
        this.f2792d = 16384;
    }

    public final synchronized void b(androidx.appcompat.app.i iVar) {
        try {
            if (this.f2793e) {
                throw new IOException("closed");
            }
            int i3 = this.f2792d;
            int i6 = iVar.f361a;
            if ((i6 & 32) != 0) {
                i3 = ((int[]) iVar.f362b)[5];
            }
            this.f2792d = i3;
            if (((i6 & 2) != 0 ? ((int[]) iVar.f362b)[1] : -1) != -1) {
                c cVar = this.f;
                int iMin = Math.min((i6 & 2) != 0 ? ((int[]) iVar.f362b)[1] : -1, 16384);
                int i7 = cVar.f2695d;
                if (i7 != iMin) {
                    if (iMin < i7) {
                        cVar.f2693b = Math.min(cVar.f2693b, iMin);
                    }
                    cVar.f2694c = true;
                    cVar.f2695d = iMin;
                    int i8 = cVar.f2698h;
                    if (iMin < i8) {
                        if (iMin == 0) {
                            Arrays.fill(cVar.f2696e, (Object) null);
                            cVar.f = cVar.f2696e.length - 1;
                            cVar.f2697g = 0;
                            cVar.f2698h = 0;
                        } else {
                            cVar.a(i8 - iMin);
                        }
                    }
                }
            }
            m(0, 0, (byte) 4, (byte) 1);
            this.f2789a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f2793e = true;
        this.f2789a.close();
    }

    public final synchronized void d(boolean z4, int i3, okio.d dVar, int i6) {
        if (this.f2793e) {
            throw new IOException("closed");
        }
        m(i3, i6, (byte) 0, z4 ? (byte) 1 : (byte) 0);
        if (i6 > 0) {
            this.f2789a.f(i6, dVar);
        }
    }

    public final synchronized void flush() {
        if (this.f2793e) {
            throw new IOException("closed");
        }
        this.f2789a.flush();
    }

    public final void m(int i3, int i6, byte b3, byte b5) {
        Level level = Level.FINE;
        Logger logger = f2788g;
        if (logger.isLoggable(level)) {
            logger.fine(e.a(false, i3, i6, b3, b5));
        }
        int i7 = this.f2792d;
        if (i6 > i7) {
            e.b("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i7), Integer.valueOf(i6));
            throw null;
        }
        if ((Integer.MIN_VALUE & i3) != 0) {
            e.b("reserved bit set: %s", Integer.valueOf(i3));
            throw null;
        }
        okio.e eVar = this.f2789a;
        eVar.writeByte((i6 >>> 16) & 255);
        eVar.writeByte((i6 >>> 8) & 255);
        eVar.writeByte(i6 & 255);
        eVar.writeByte(b3 & 255);
        eVar.writeByte(b5 & 255);
        eVar.writeInt(i3 & Integer.MAX_VALUE);
    }

    public final synchronized void n(int i3, ErrorCode errorCode, byte[] bArr) {
        try {
            if (this.f2793e) {
                throw new IOException("closed");
            }
            if (errorCode.httpCode == -1) {
                e.b("errorCode.httpCode == -1", new Object[0]);
                throw null;
            }
            m(0, bArr.length + 8, (byte) 7, (byte) 0);
            this.f2789a.writeInt(i3);
            this.f2789a.writeInt(errorCode.httpCode);
            if (bArr.length > 0) {
                this.f2789a.write(bArr);
            }
            this.f2789a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void q(int i3, ArrayList arrayList, boolean z4) {
        if (this.f2793e) {
            throw new IOException("closed");
        }
        this.f.d(arrayList);
        long j2 = this.f2791c.f9635b;
        int iMin = (int) Math.min(this.f2792d, j2);
        long j5 = iMin;
        byte b3 = j2 == j5 ? (byte) 4 : (byte) 0;
        if (z4) {
            b3 = (byte) (b3 | 1);
        }
        m(i3, iMin, (byte) 1, b3);
        this.f2789a.f(j5, this.f2791c);
        if (j2 > j5) {
            long j6 = j2 - j5;
            while (j6 > 0) {
                int iMin2 = (int) Math.min(this.f2792d, j6);
                long j7 = iMin2;
                j6 -= j7;
                m(i3, iMin2, (byte) 9, j6 == 0 ? (byte) 4 : (byte) 0);
                this.f2789a.f(j7, this.f2791c);
            }
        }
    }

    public final synchronized void t(int i3, int i6, boolean z4) {
        if (this.f2793e) {
            throw new IOException("closed");
        }
        m(0, 8, (byte) 6, z4 ? (byte) 1 : (byte) 0);
        this.f2789a.writeInt(i3);
        this.f2789a.writeInt(i6);
        this.f2789a.flush();
    }

    public final synchronized void x(int i3, ErrorCode errorCode) {
        if (this.f2793e) {
            throw new IOException("closed");
        }
        if (errorCode.httpCode == -1) {
            throw new IllegalArgumentException();
        }
        m(i3, 4, (byte) 3, (byte) 0);
        this.f2789a.writeInt(errorCode.httpCode);
        this.f2789a.flush();
    }

    public final synchronized void z(int i3, long j2) {
        if (this.f2793e) {
            throw new IOException("closed");
        }
        if (j2 == 0 || j2 > 2147483647L) {
            e.b("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j2));
            throw null;
        }
        m(i3, 4, (byte) 8, (byte) 0);
        this.f2789a.writeInt((int) j2);
        this.f2789a.flush();
    }
}
