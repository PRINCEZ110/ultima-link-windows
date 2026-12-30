package okhttp3;

/* JADX INFO: loaded from: classes.dex */
public final class y extends no.nordicsemi.android.support.v18.scanner.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s f9603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f9604h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ byte[] f9605i;

    public y(s sVar, int i3, byte[] bArr) {
        this.f9603g = sVar;
        this.f9604h = i3;
        this.f9605i = bArr;
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    public final long j() {
        return this.f9604h;
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    public final s k() {
        return this.f9603g;
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    public final void t0(okio.m mVar) {
        if (mVar.f9656c) {
            throw new IllegalStateException("closed");
        }
        mVar.f9654a.P(this.f9604h, this.f9605i);
        mVar.b();
    }
}
