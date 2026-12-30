package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class i implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f9642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Inflater f9643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9645d;

    public i(o oVar, Inflater inflater) {
        this.f9642a = oVar;
        this.f9643b = inflater;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f9645d) {
            return;
        }
        this.f9643b.end();
        this.f9645d = true;
        this.f9642a.close();
    }

    @Override // okio.s
    public final u e() {
        return this.f9642a.f9659b.e();
    }

    @Override // okio.s
    public final long y(long j2, d dVar) throws IOException {
        boolean z4;
        if (this.f9645d) {
            throw new IllegalStateException("closed");
        }
        do {
            Inflater inflater = this.f9643b;
            boolean zNeedsInput = inflater.needsInput();
            o oVar = this.f9642a;
            z4 = false;
            if (zNeedsInput) {
                int i3 = this.f9644c;
                if (i3 != 0) {
                    int remaining = i3 - inflater.getRemaining();
                    this.f9644c -= remaining;
                    oVar.skip(remaining);
                }
                if (inflater.getRemaining() != 0) {
                    throw new IllegalStateException("?");
                }
                if (oVar.b()) {
                    z4 = true;
                } else {
                    p pVar = oVar.f9658a.f9634a;
                    int i6 = pVar.f9663c;
                    int i7 = pVar.f9662b;
                    int i8 = i6 - i7;
                    this.f9644c = i8;
                    inflater.setInput(pVar.f9661a, i7, i8);
                }
            }
            try {
                p pVarK = dVar.K(1);
                int iInflate = inflater.inflate(pVarK.f9661a, pVarK.f9663c, (int) Math.min(8192L, 8192 - pVarK.f9663c));
                if (iInflate > 0) {
                    pVarK.f9663c += iInflate;
                    long j5 = iInflate;
                    dVar.f9635b += j5;
                    return j5;
                }
                if (!inflater.finished() && !inflater.needsDictionary()) {
                }
                int i9 = this.f9644c;
                if (i9 != 0) {
                    int remaining2 = i9 - inflater.getRemaining();
                    this.f9644c -= remaining2;
                    oVar.skip(remaining2);
                }
                if (pVarK.f9662b != pVarK.f9663c) {
                    return -1L;
                }
                dVar.f9634a = pVarK.a();
                q.a(pVarK);
                return -1L;
            } catch (DataFormatException e7) {
                throw new IOException(e7);
            }
        } while (!z4);
        throw new EOFException("source exhausted prematurely");
    }
}
