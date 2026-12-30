package okio;

/* JADX INFO: loaded from: classes.dex */
public final class l implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f9649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f9650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p f9651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9653e;
    public long f;

    public l(f fVar) {
        this.f9649a = fVar;
        d dVarI = fVar.i();
        this.f9650b = dVarI;
        p pVar = dVarI.f9634a;
        this.f9651c = pVar;
        this.f9652d = pVar != null ? pVar.f9662b : -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f9653e = true;
    }

    @Override // okio.s
    public final u e() {
        return this.f9649a.e();
    }

    @Override // okio.s
    public final long y(long j2, d dVar) {
        p pVar;
        p pVar2;
        if (this.f9653e) {
            throw new IllegalStateException("closed");
        }
        p pVar3 = this.f9651c;
        d dVar2 = this.f9650b;
        if (pVar3 != null && (pVar3 != (pVar2 = dVar2.f9634a) || this.f9652d != pVar2.f9662b)) {
            throw new IllegalStateException("Peek source is invalid because upstream source was used");
        }
        if (!this.f9649a.request(this.f + 1)) {
            return -1L;
        }
        if (this.f9651c == null && (pVar = dVar2.f9634a) != null) {
            this.f9651c = pVar;
            this.f9652d = pVar.f9662b;
        }
        long jMin = Math.min(8192L, dVar2.f9635b - this.f);
        this.f9650b.d(dVar, this.f, jMin);
        this.f += jMin;
        return jMin;
    }
}
