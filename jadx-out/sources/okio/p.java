package okio;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f9661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9665e;
    public p f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p f9666g;

    public p() {
        this.f9661a = new byte[8192];
        this.f9665e = true;
        this.f9664d = false;
    }

    public final p a() {
        p pVar = this.f;
        p pVar2 = pVar != this ? pVar : null;
        p pVar3 = this.f9666g;
        pVar3.f = pVar;
        this.f.f9666g = pVar3;
        this.f = null;
        this.f9666g = null;
        return pVar2;
    }

    public final void b(p pVar) {
        pVar.f9666g = this;
        pVar.f = this.f;
        this.f.f9666g = pVar;
        this.f = pVar;
    }

    public final p c() {
        this.f9664d = true;
        return new p(this.f9661a, this.f9662b, this.f9663c);
    }

    public final void d(p pVar, int i3) {
        boolean z4 = pVar.f9665e;
        byte[] bArr = pVar.f9661a;
        if (!z4) {
            throw new IllegalArgumentException();
        }
        int i6 = pVar.f9663c;
        int i7 = i6 + i3;
        if (i7 > 8192) {
            if (pVar.f9664d) {
                throw new IllegalArgumentException();
            }
            int i8 = pVar.f9662b;
            if (i7 - i8 > 8192) {
                throw new IllegalArgumentException();
            }
            System.arraycopy(bArr, i8, bArr, 0, i6 - i8);
            pVar.f9663c -= pVar.f9662b;
            pVar.f9662b = 0;
        }
        System.arraycopy(this.f9661a, this.f9662b, bArr, pVar.f9663c, i3);
        pVar.f9663c += i3;
        this.f9662b += i3;
    }

    public p(byte[] bArr, int i3, int i6) {
        this.f9661a = bArr;
        this.f9662b = i3;
        this.f9663c = i6;
        this.f9664d = true;
        this.f9665e = false;
    }
}
