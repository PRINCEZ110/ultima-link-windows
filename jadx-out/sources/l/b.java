package l;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f8895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f8896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8897c;

    public b(c cVar, c cVar2, int i3) {
        this.f8897c = i3;
        this.f8895a = cVar2;
        this.f8896b = cVar;
    }

    @Override // l.e
    public final void a(c cVar) {
        c cVar2;
        c cVarB = null;
        if (this.f8895a == cVar && cVar == this.f8896b) {
            this.f8896b = null;
            this.f8895a = null;
        }
        c cVar3 = this.f8895a;
        if (cVar3 == cVar) {
            switch (this.f8897c) {
                case 0:
                    cVar2 = cVar3.f8901d;
                    break;
                default:
                    cVar2 = cVar3.f8900c;
                    break;
            }
            this.f8895a = cVar2;
        }
        c cVar4 = this.f8896b;
        if (cVar4 == cVar) {
            c cVar5 = this.f8895a;
            if (cVar4 != cVar5 && cVar5 != null) {
                cVarB = b(cVar4);
            }
            this.f8896b = cVarB;
        }
    }

    public final c b(c cVar) {
        switch (this.f8897c) {
            case 0:
                return cVar.f8900c;
            default:
                return cVar.f8901d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8896b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c cVar = this.f8896b;
        c cVar2 = this.f8895a;
        this.f8896b = (cVar == cVar2 || cVar2 == null) ? null : b(cVar);
        return cVar;
    }
}
