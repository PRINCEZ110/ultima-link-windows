package p;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a extends j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f9746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f9747e;

    public /* synthetic */ a(int i3, Object obj) {
        this.f9746d = i3;
        this.f9747e = obj;
    }

    @Override // p.j
    public final void b() {
        switch (this.f9746d) {
            case 0:
                ((b) this.f9747e).clear();
                break;
            default:
                ((c) this.f9747e).clear();
                break;
        }
    }

    @Override // p.j
    public final Object c(int i3, int i6) {
        switch (this.f9746d) {
            case 0:
                return ((b) this.f9747e).f9789b[(i3 << 1) + i6];
            default:
                return ((c) this.f9747e).f9755b[i3];
        }
    }

    @Override // p.j
    public final Map d() {
        switch (this.f9746d) {
            case 0:
                return (b) this.f9747e;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }

    @Override // p.j
    public final int e() {
        switch (this.f9746d) {
            case 0:
                return ((b) this.f9747e).f9790c;
            default:
                return ((c) this.f9747e).f9756c;
        }
    }

    @Override // p.j
    public final int f(Object obj) {
        switch (this.f9746d) {
            case 0:
                return ((b) this.f9747e).e(obj);
            default:
                c cVar = (c) this.f9747e;
                return obj == null ? cVar.d() : cVar.c(obj.hashCode(), obj);
        }
    }

    @Override // p.j
    public final int g(Object obj) {
        switch (this.f9746d) {
            case 0:
                return ((b) this.f9747e).g(obj);
            default:
                c cVar = (c) this.f9747e;
                return obj == null ? cVar.d() : cVar.c(obj.hashCode(), obj);
        }
    }

    @Override // p.j
    public final void h(Object obj, Object obj2) {
        switch (this.f9746d) {
            case 0:
                ((b) this.f9747e).put(obj, obj2);
                break;
            default:
                ((c) this.f9747e).add(obj);
                break;
        }
    }

    @Override // p.j
    public final void i(int i3) {
        switch (this.f9746d) {
            case 0:
                ((b) this.f9747e).i(i3);
                break;
            default:
                ((c) this.f9747e).e(i3);
                break;
        }
    }

    @Override // p.j
    public final Object j(int i3, Object obj) {
        switch (this.f9746d) {
            case 0:
                int i6 = (i3 << 1) + 1;
                Object[] objArr = ((b) this.f9747e).f9789b;
                Object obj2 = objArr[i6];
                objArr[i6] = obj;
                return obj2;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }
}
