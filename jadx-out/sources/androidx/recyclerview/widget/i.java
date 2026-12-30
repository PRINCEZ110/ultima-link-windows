package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f2179a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f2180b;

    public final void a(int i3) {
        if (i3 < 64) {
            this.f2179a &= ~(1 << i3);
            return;
        }
        i iVar = this.f2180b;
        if (iVar != null) {
            iVar.a(i3 - 64);
        }
    }

    public final int b(int i3) {
        i iVar = this.f2180b;
        if (iVar == null) {
            return i3 >= 64 ? Long.bitCount(this.f2179a) : Long.bitCount(this.f2179a & ((1 << i3) - 1));
        }
        if (i3 < 64) {
            return Long.bitCount(this.f2179a & ((1 << i3) - 1));
        }
        return Long.bitCount(this.f2179a) + iVar.b(i3 - 64);
    }

    public final void c() {
        if (this.f2180b == null) {
            this.f2180b = new i();
        }
    }

    public final boolean d(int i3) {
        if (i3 < 64) {
            return (this.f2179a & (1 << i3)) != 0;
        }
        c();
        return this.f2180b.d(i3 - 64);
    }

    public final void e(int i3, boolean z4) {
        if (i3 >= 64) {
            c();
            this.f2180b.e(i3 - 64, z4);
            return;
        }
        long j2 = this.f2179a;
        boolean z6 = (Long.MIN_VALUE & j2) != 0;
        long j5 = (1 << i3) - 1;
        this.f2179a = ((j2 & (~j5)) << 1) | (j2 & j5);
        if (z4) {
            h(i3);
        } else {
            a(i3);
        }
        if (z6 || this.f2180b != null) {
            c();
            this.f2180b.e(0, z6);
        }
    }

    public final boolean f(int i3) {
        if (i3 >= 64) {
            c();
            return this.f2180b.f(i3 - 64);
        }
        long j2 = 1 << i3;
        long j5 = this.f2179a;
        boolean z4 = (j5 & j2) != 0;
        long j6 = j5 & (~j2);
        this.f2179a = j6;
        long j7 = j2 - 1;
        this.f2179a = (j6 & j7) | Long.rotateRight((~j7) & j6, 1);
        i iVar = this.f2180b;
        if (iVar != null) {
            if (iVar.d(0)) {
                h(63);
            }
            this.f2180b.f(0);
        }
        return z4;
    }

    public final void g() {
        this.f2179a = 0L;
        i iVar = this.f2180b;
        if (iVar != null) {
            iVar.g();
        }
    }

    public final void h(int i3) {
        if (i3 < 64) {
            this.f2179a |= 1 << i3;
        } else {
            c();
            this.f2180b.h(i3 - 64);
        }
    }

    public final String toString() {
        if (this.f2180b == null) {
            return Long.toBinaryString(this.f2179a);
        }
        return this.f2180b.toString() + "xx" + Long.toBinaryString(this.f2179a);
    }
}
