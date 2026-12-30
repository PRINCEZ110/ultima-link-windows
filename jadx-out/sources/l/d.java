package l;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f8902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8903b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f8904c;

    public d(f fVar) {
        this.f8904c = fVar;
    }

    @Override // l.e
    public final void a(c cVar) {
        c cVar2 = this.f8902a;
        if (cVar == cVar2) {
            c cVar3 = cVar2.f8901d;
            this.f8902a = cVar3;
            this.f8903b = cVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f8903b) {
            return this.f8904c.f8905a != null;
        }
        c cVar = this.f8902a;
        return (cVar == null || cVar.f8900c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f8903b) {
            this.f8903b = false;
            this.f8902a = this.f8904c.f8905a;
        } else {
            c cVar = this.f8902a;
            this.f8902a = cVar != null ? cVar.f8900c : null;
        }
        return this.f8902a;
    }
}
