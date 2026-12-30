package u1;

import a0.u;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class r extends e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f10520i;

    public r(u uVar, Object obj) {
        super(Collections.EMPTY_LIST);
        k(uVar);
        this.f10520i = obj;
    }

    @Override // u1.e
    public final float c() {
        return 1.0f;
    }

    @Override // u1.e
    public final Object f() {
        u uVar = this.f10479e;
        Object obj = this.f10520i;
        float f = this.f10478d;
        return uVar.u(0.0f, 0.0f, obj, obj, f, f, f);
    }

    @Override // u1.e
    public final Object g(e2.a aVar, float f) {
        return f();
    }

    @Override // u1.e
    public final void i() {
        if (this.f10479e != null) {
            super.i();
        }
    }

    @Override // u1.e
    public final void j(float f) {
        this.f10478d = f;
    }
}
