package u1;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f10469a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e2.a f10471c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f10472d = -1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e2.a f10470b = a(0.0f);

    public c(List list) {
        this.f10469a = list;
    }

    public final e2.a a(float f) {
        List list = this.f10469a;
        e2.a aVar = (e2.a) list.get(list.size() - 1);
        if (f >= aVar.b()) {
            return aVar;
        }
        for (int size = list.size() - 2; size >= 1; size--) {
            e2.a aVar2 = (e2.a) list.get(size);
            if (this.f10470b != aVar2 && f >= aVar2.b() && f < aVar2.a()) {
                return aVar2;
            }
        }
        return (e2.a) list.get(0);
    }

    @Override // u1.b
    public final float c() {
        List list = this.f10469a;
        return ((e2.a) list.get(list.size() - 1)).a();
    }

    @Override // u1.b
    public final boolean e(float f) {
        e2.a aVar = this.f10471c;
        e2.a aVar2 = this.f10470b;
        if (aVar == aVar2 && this.f10472d == f) {
            return true;
        }
        this.f10471c = aVar2;
        this.f10472d = f;
        return false;
    }

    @Override // u1.b
    public final float f() {
        return ((e2.a) this.f10469a.get(0)).b();
    }

    @Override // u1.b
    public final e2.a g() {
        return this.f10470b;
    }

    @Override // u1.b
    public final boolean h(float f) {
        e2.a aVar = this.f10470b;
        if (f >= aVar.b() && f < aVar.a()) {
            return !this.f10470b.c();
        }
        this.f10470b = a(f);
        return true;
    }

    @Override // u1.b
    public final boolean isEmpty() {
        return false;
    }
}
