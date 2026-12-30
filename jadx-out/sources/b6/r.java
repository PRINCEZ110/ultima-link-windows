package b6;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.http2.ErrorCode;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Closeable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Logger f2761e = Logger.getLogger(e.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final okio.f f2762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f2763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f2765d;

    public r(okio.o oVar, boolean z4) {
        this.f2762a = oVar;
        this.f2764c = z4;
        q qVar = new q(oVar);
        this.f2763b = qVar;
        this.f2765d = new b(qVar);
    }

    public static int b(int i3, byte b3, short s4) throws IOException {
        if ((b3 & 8) != 0) {
            i3--;
        }
        if (s4 <= i3) {
            return (short) (i3 - s4);
        }
        e.c("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s4), Integer.valueOf(i3));
        throw null;
    }

    public static int x(okio.f fVar) {
        return (fVar.readByte() & 255) | ((fVar.readByte() & 255) << 16) | ((fVar.readByte() & 255) << 8);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f2762a.close();
    }

    public final boolean d(boolean z4, n nVar) throws Throwable {
        ErrorCode errorCode;
        Throwable th;
        ErrorCode errorCode2;
        v[] vVarArr;
        int i3 = 0;
        try {
            this.f2762a.I(9L);
            int iX = x(this.f2762a);
            Throwable th2 = null;
            if (iX < 0 || iX > 16384) {
                e.c("FRAME_SIZE_ERROR: %s", Integer.valueOf(iX));
                throw null;
            }
            byte b3 = (byte) (this.f2762a.readByte() & 255);
            if (z4 && b3 != 4) {
                e.c("Expected a SETTINGS frame but was %s", Byte.valueOf(b3));
                throw null;
            }
            byte b5 = (byte) (this.f2762a.readByte() & 255);
            int i6 = this.f2762a.readInt();
            int i7 = Integer.MAX_VALUE & i6;
            Logger logger = f2761e;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(e.a(true, i7, iX, b3, b5));
            }
            try {
                switch (b3) {
                    case 0:
                        n(nVar, iX, b5, i7);
                        return true;
                    case 1:
                        t(nVar, iX, b5, i7);
                        return true;
                    case 2:
                        if (iX != 5) {
                            e.c("TYPE_PRIORITY length: %d != 5", Integer.valueOf(iX));
                            throw null;
                        }
                        if (i7 == 0) {
                            e.c("TYPE_PRIORITY streamId == 0", new Object[0]);
                            throw null;
                        }
                        okio.f fVar = this.f2762a;
                        fVar.readInt();
                        fVar.readByte();
                        return true;
                    case 3:
                        if (iX != 4) {
                            e.c("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(iX));
                            throw null;
                        }
                        if (i7 == 0) {
                            e.c("TYPE_RST_STREAM streamId == 0", new Object[0]);
                            throw null;
                        }
                        int i8 = this.f2762a.readInt();
                        ErrorCode[] errorCodeArrValues = ErrorCode.values();
                        int length = errorCodeArrValues.length;
                        while (true) {
                            if (i3 < length) {
                                errorCode = errorCodeArrValues[i3];
                                if (errorCode.httpCode != i8) {
                                    i3++;
                                }
                            } else {
                                errorCode = null;
                            }
                        }
                        if (errorCode == null) {
                            e.c("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i8));
                            throw null;
                        }
                        o oVar = (o) nVar.f2726c;
                        if (i7 != 0 && (i6 & 1) == 0) {
                            oVar.q(new i(oVar, new Object[]{oVar.f2732d, Integer.valueOf(i7)}, i7, errorCode));
                            return true;
                        }
                        v vVarT = oVar.t(i7);
                        if (vVarT != null) {
                            synchronized (vVarT) {
                                if (vVarT.f2786k == null) {
                                    vVarT.f2786k = errorCode;
                                    vVarT.notifyAll();
                                }
                                break;
                            }
                            return true;
                        }
                        return true;
                    case 4:
                        okio.f fVar2 = this.f2762a;
                        if (i7 != 0) {
                            e.c("TYPE_SETTINGS streamId != 0", new Object[0]);
                            throw null;
                        }
                        if ((b5 & 1) == 0) {
                            if (iX % 6 != 0) {
                                e.c("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(iX));
                                throw null;
                            }
                            androidx.appcompat.app.i iVar = new androidx.appcompat.app.i();
                            int i9 = 0;
                            while (i9 < iX) {
                                int i10 = fVar2.readShort() & 65535;
                                int i11 = fVar2.readInt();
                                if (i10 == 2) {
                                    th = th2;
                                    if (i11 != 0 && i11 != 1) {
                                        e.c("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                                        throw th;
                                    }
                                } else if (i10 == 3) {
                                    th = th2;
                                    i10 = 4;
                                } else if (i10 == 4) {
                                    th = th2;
                                    if (i11 < 0) {
                                        e.c("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                                        throw th;
                                    }
                                    i10 = 7;
                                } else if (i10 != 5) {
                                    th = th2;
                                } else {
                                    th = th2;
                                    if (i11 < 16384 || i11 > 16777215) {
                                        e.c("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(i11));
                                        throw th;
                                    }
                                }
                                iVar.d(i10, i11);
                                i9 += 6;
                                th2 = th;
                            }
                            o oVar2 = (o) nVar.f2726c;
                            oVar2.f2735h.execute(new n(nVar, new Object[]{oVar2.f2732d}, iVar));
                            break;
                        } else if (iX != 0) {
                            e.c("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                            throw null;
                        }
                        return true;
                    case 5:
                        z(nVar, iX, b5, i7);
                        return true;
                    case 6:
                        if (iX != 8) {
                            e.c("TYPE_PING length != 8: %s", Integer.valueOf(iX));
                            throw null;
                        }
                        if (i7 != 0) {
                            e.c("TYPE_PING streamId != 0", new Object[0]);
                            throw null;
                        }
                        int i12 = this.f2762a.readInt();
                        int i13 = this.f2762a.readInt();
                        if (((b5 & 1) != 0 ? 1 : 0) != 0) {
                            synchronized (((o) nVar.f2726c)) {
                                try {
                                    if (i12 == 1) {
                                        ((o) nVar.f2726c).f2738k++;
                                    } else if (i12 == 2) {
                                        ((o) nVar.f2726c).m++;
                                    } else if (i12 == 3) {
                                        ((o) nVar.f2726c).notifyAll();
                                    }
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                                break;
                            }
                        } else {
                            o oVar3 = (o) nVar.f2726c;
                            oVar3.f2735h.execute(new m(oVar3, i12, i13));
                            break;
                        }
                        return true;
                    case 7:
                        if (iX < 8) {
                            e.c("TYPE_GOAWAY length < 8: %s", Integer.valueOf(iX));
                            throw null;
                        }
                        if (i7 != 0) {
                            e.c("TYPE_GOAWAY streamId != 0", new Object[0]);
                            throw null;
                        }
                        int i14 = this.f2762a.readInt();
                        int i15 = this.f2762a.readInt();
                        int i16 = iX - 8;
                        ErrorCode[] errorCodeArrValues2 = ErrorCode.values();
                        int length2 = errorCodeArrValues2.length;
                        int i17 = 0;
                        while (true) {
                            if (i17 < length2) {
                                errorCode2 = errorCodeArrValues2[i17];
                                if (errorCode2.httpCode != i15) {
                                    i17++;
                                }
                            } else {
                                errorCode2 = null;
                            }
                        }
                        if (errorCode2 == null) {
                            e.c("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i15));
                            throw null;
                        }
                        ByteString byteStringJ = ByteString.f9618d;
                        if (i16 > 0) {
                            byteStringJ = this.f2762a.j(i16);
                        }
                        byteStringJ.l();
                        synchronized (((o) nVar.f2726c)) {
                            vVarArr = (v[]) ((o) nVar.f2726c).f2731c.values().toArray(new v[((o) nVar.f2726c).f2731c.size()]);
                            ((o) nVar.f2726c).f2734g = true;
                            break;
                        }
                        int length3 = vVarArr.length;
                        while (i3 < length3) {
                            v vVar = vVarArr[i3];
                            if (vVar.f2779c > i14 && vVar.g()) {
                                ErrorCode errorCode3 = ErrorCode.REFUSED_STREAM;
                                synchronized (vVar) {
                                    if (vVar.f2786k == null) {
                                        vVar.f2786k = errorCode3;
                                        vVar.notifyAll();
                                    }
                                    break;
                                }
                                ((o) nVar.f2726c).t(vVar.f2779c);
                            }
                            i3++;
                        }
                        return true;
                    case 8:
                        if (iX != 4) {
                            e.c("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(iX));
                            throw null;
                        }
                        long j2 = ((long) this.f2762a.readInt()) & 2147483647L;
                        if (j2 == 0) {
                            e.c("windowSizeIncrement was 0", Long.valueOf(j2));
                            throw null;
                        }
                        if (i7 == 0) {
                            synchronized (((o) nVar.f2726c)) {
                                o oVar4 = (o) nVar.f2726c;
                                oVar4.f2742p += j2;
                                oVar4.notifyAll();
                                break;
                            }
                            return true;
                        }
                        v vVarM = ((o) nVar.f2726c).m(i7);
                        if (vVarM != null) {
                            synchronized (vVarM) {
                                vVarM.f2778b += j2;
                                if (j2 > 0) {
                                    vVarM.notifyAll();
                                }
                                break;
                            }
                            return true;
                        }
                        return true;
                    default:
                        this.f2762a.skip(iX);
                        return true;
                }
            } catch (RejectedExecutionException unused) {
            }
        } catch (EOFException unused2) {
            return false;
        }
    }

    public final void m(n nVar) throws IOException {
        if (this.f2764c) {
            if (d(true, nVar)) {
                return;
            }
            e.c("Required SETTINGS preface not received", new Object[0]);
            throw null;
        }
        ByteString byteString = e.f2701a;
        ByteString byteStringJ = this.f2762a.j(byteString.l());
        Level level = Level.FINE;
        Logger logger = f2761e;
        if (logger.isLoggable(level)) {
            String strG = byteStringJ.g();
            byte[] bArr = w5.c.f10743a;
            Locale locale = Locale.US;
            logger.fine("<< CONNECTION " + strG);
        }
        if (byteString.equals(byteStringJ)) {
            return;
        }
        e.c("Expected a connection header but was %s", byteStringJ.p());
        throw null;
    }

    public final void n(n nVar, int i3, byte b3, int i6) throws IOException {
        boolean z4;
        boolean z6;
        long j2;
        if (i6 == 0) {
            e.c("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
            throw null;
        }
        boolean z7 = (b3 & 1) != 0;
        if ((b3 & 32) != 0) {
            e.c("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
            throw null;
        }
        short s4 = (b3 & 8) != 0 ? (short) (this.f2762a.readByte() & 255) : (short) 0;
        int iB = b(i3, b3, s4);
        okio.f fVar = this.f2762a;
        o oVar = (o) nVar.f2726c;
        if (i6 == 0 || (i6 & 1) != 0) {
            v vVarM = oVar.m(i6);
            if (vVarM == null) {
                ((o) nVar.f2726c).H(i6, ErrorCode.PROTOCOL_ERROR);
                long j5 = iB;
                ((o) nVar.f2726c).z(j5);
                fVar.skip(j5);
            } else {
                t tVar = vVarM.f2782g;
                long j6 = iB;
                while (true) {
                    if (j6 <= 0) {
                        tVar.getClass();
                        break;
                    }
                    synchronized (tVar.f) {
                        z4 = tVar.f2774e;
                        z6 = tVar.f2771b.f9635b + j6 > tVar.f2772c;
                    }
                    if (z6) {
                        fVar.skip(j6);
                        tVar.f.e(ErrorCode.FLOW_CONTROL_ERROR);
                        break;
                    }
                    if (z4) {
                        fVar.skip(j6);
                        break;
                    }
                    long jY = fVar.y(j6, tVar.f2770a);
                    if (jY == -1) {
                        throw new EOFException();
                    }
                    j6 -= jY;
                    synchronized (tVar.f) {
                        try {
                            if (tVar.f2773d) {
                                okio.d dVar = tVar.f2770a;
                                j2 = dVar.f9635b;
                                dVar.b();
                            } else {
                                okio.d dVar2 = tVar.f2771b;
                                boolean z8 = dVar2.f9635b == 0;
                                while (tVar.f2770a.y(8192L, dVar2) != -1) {
                                }
                                if (z8) {
                                    tVar.f.notifyAll();
                                }
                                j2 = 0;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (j2 > 0) {
                        tVar.f.f2780d.z(j2);
                    }
                }
                if (z7) {
                    vVarM.i(w5.c.f10745c, true);
                }
            }
        } else {
            okio.d dVar3 = new okio.d();
            long j7 = iB;
            fVar.I(j7);
            fVar.y(j7, dVar3);
            if (dVar3.f9635b != j7) {
                throw new IOException(dVar3.f9635b + " != " + iB);
            }
            oVar.q(new j(oVar, new Object[]{oVar.f2732d, Integer.valueOf(i6)}, i6, dVar3, iB, z7));
        }
        this.f2762a.skip(s4);
    }

    public final ArrayList q(int i3, short s4, byte b3, int i6) throws IOException {
        q qVar = this.f2763b;
        qVar.f2760e = i3;
        qVar.f2757b = i3;
        qVar.f = s4;
        qVar.f2758c = b3;
        qVar.f2759d = i6;
        b bVar = this.f2765d;
        okio.o oVar = bVar.f2686b;
        ArrayList arrayList = bVar.f2685a;
        while (!oVar.b()) {
            byte b5 = oVar.readByte();
            int i7 = b5 & 255;
            if (i7 == 128) {
                throw new IOException("index == 0");
            }
            if ((b5 & 128) == 128) {
                int iE = bVar.e(i7, 127);
                int i8 = iE - 1;
                if (i8 >= 0) {
                    a[] aVarArr = d.f2699a;
                    if (i8 <= aVarArr.length - 1) {
                        arrayList.add(aVarArr[i8]);
                    }
                }
                int length = bVar.f + 1 + (i8 - d.f2699a.length);
                if (length >= 0) {
                    a[] aVarArr2 = bVar.f2689e;
                    if (length < aVarArr2.length) {
                        arrayList.add(aVarArr2[length]);
                    }
                }
                throw new IOException(a3.n.e(iE, "Header index too large "));
            }
            if (i7 == 64) {
                ByteString byteStringD = bVar.d();
                d.a(byteStringD);
                bVar.c(new a(byteStringD, bVar.d()));
            } else if ((b5 & 64) == 64) {
                bVar.c(new a(bVar.b(bVar.e(i7, 63) - 1), bVar.d()));
            } else if ((b5 & 32) == 32) {
                int iE2 = bVar.e(i7, 31);
                bVar.f2688d = iE2;
                if (iE2 < 0 || iE2 > bVar.f2687c) {
                    throw new IOException("Invalid dynamic table size update " + bVar.f2688d);
                }
                int i9 = bVar.f2691h;
                if (iE2 < i9) {
                    if (iE2 == 0) {
                        Arrays.fill(bVar.f2689e, (Object) null);
                        bVar.f = bVar.f2689e.length - 1;
                        bVar.f2690g = 0;
                        bVar.f2691h = 0;
                    } else {
                        bVar.a(i9 - iE2);
                    }
                }
            } else if (i7 == 16 || i7 == 0) {
                ByteString byteStringD2 = bVar.d();
                d.a(byteStringD2);
                arrayList.add(new a(byteStringD2, bVar.d()));
            } else {
                arrayList.add(new a(bVar.b(bVar.e(i7, 15) - 1), bVar.d()));
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        return arrayList2;
    }

    public final void t(n nVar, int i3, byte b3, int i6) throws IOException {
        if (i6 == 0) {
            e.c("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
            throw null;
        }
        boolean z4 = (b3 & 1) != 0;
        short s4 = (b3 & 8) != 0 ? (short) (this.f2762a.readByte() & 255) : (short) 0;
        if ((b3 & 32) != 0) {
            okio.f fVar = this.f2762a;
            fVar.readInt();
            fVar.readByte();
            i3 -= 5;
        }
        ArrayList arrayListQ = q(b(i3, b3, s4), s4, b3, i6);
        o oVar = (o) nVar.f2726c;
        if (i6 != 0 && (i6 & 1) == 0) {
            try {
                oVar.q(new i(oVar, new Object[]{oVar.f2732d, Integer.valueOf(i6)}, i6, arrayListQ, z4));
                return;
            } catch (RejectedExecutionException unused) {
                return;
            }
        }
        synchronized (oVar) {
            try {
                v vVarM = ((o) nVar.f2726c).m(i6);
                if (vVarM != null) {
                    vVarM.i(w5.c.s(arrayListQ), z4);
                    return;
                }
                o oVar2 = (o) nVar.f2726c;
                if (oVar2.f2734g) {
                    return;
                }
                if (i6 <= oVar2.f2733e) {
                    return;
                }
                if (i6 % 2 == oVar2.f % 2) {
                    return;
                }
                v vVar = new v(i6, (o) nVar.f2726c, false, z4, w5.c.s(arrayListQ));
                o oVar3 = (o) nVar.f2726c;
                oVar3.f2733e = i6;
                oVar3.f2731c.put(Integer.valueOf(i6), vVar);
                o.f2728w.execute(new n(nVar, new Object[]{((o) nVar.f2726c).f2732d, Integer.valueOf(i6)}, vVar));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void z(n nVar, int i3, byte b3, int i6) throws IOException {
        if (i6 == 0) {
            e.c("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
            throw null;
        }
        short s4 = (b3 & 8) != 0 ? (short) (this.f2762a.readByte() & 255) : (short) 0;
        int i7 = this.f2762a.readInt() & Integer.MAX_VALUE;
        ArrayList arrayListQ = q(b(i3 - 4, b3, s4), s4, b3, i6);
        o oVar = (o) nVar.f2726c;
        synchronized (oVar) {
            try {
                if (oVar.f2748v.contains(Integer.valueOf(i7))) {
                    oVar.H(i7, ErrorCode.PROTOCOL_ERROR);
                    return;
                }
                oVar.f2748v.add(Integer.valueOf(i7));
                try {
                    oVar.q(new i(oVar, new Object[]{oVar.f2732d, Integer.valueOf(i7)}, i7, arrayListQ));
                } catch (RejectedExecutionException unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
