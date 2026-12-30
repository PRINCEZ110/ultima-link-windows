package l;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f8894e = new HashMap();

    @Override // l.f
    public final c a(Object obj) {
        return (c) this.f8894e.get(obj);
    }

    @Override // l.f
    public final Object b(Object obj) {
        Object objB = super.b(obj);
        this.f8894e.remove(obj);
        return objB;
    }
}
