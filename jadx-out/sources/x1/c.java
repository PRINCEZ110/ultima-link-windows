package x1;

import java.util.List;
import u1.i;
import u1.o;

/* JADX INFO: loaded from: classes.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f10756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f10757b;

    public c(b bVar, b bVar2) {
        this.f10756a = bVar;
        this.f10757b = bVar2;
    }

    @Override // x1.e
    public final u1.e a() {
        return new o((i) this.f10756a.a(), (i) this.f10757b.a());
    }

    @Override // x1.e
    public final List b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // x1.e
    public final boolean c() {
        return this.f10756a.c() && this.f10757b.c();
    }
}
