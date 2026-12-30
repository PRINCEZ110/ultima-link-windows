package u1;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e2.a f10473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f10474b = -1.0f;

    public d(List list) {
        this.f10473a = (e2.a) list.get(0);
    }

    @Override // u1.b
    public final float c() {
        return this.f10473a.a();
    }

    @Override // u1.b
    public final boolean e(float f) {
        if (this.f10474b == f) {
            return true;
        }
        this.f10474b = f;
        return false;
    }

    @Override // u1.b
    public final float f() {
        return this.f10473a.b();
    }

    @Override // u1.b
    public final e2.a g() {
        return this.f10473a;
    }

    @Override // u1.b
    public final boolean h(float f) {
        return !this.f10473a.c();
    }

    @Override // u1.b
    public final boolean isEmpty() {
        return false;
    }
}
