package u1;

import a0.u;

/* JADX INFO: loaded from: classes.dex */
public final class i extends k {
    @Override // u1.e
    public final Object g(e2.a aVar, float f) {
        return Float.valueOf(m(aVar, f));
    }

    public final float l() {
        return m(b(), d());
    }

    public final float m(e2.a aVar, float f) {
        float f3;
        Object obj = aVar.f8399b;
        Object obj2 = aVar.f8399b;
        if (obj == null || aVar.f8400c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        u uVar = this.f10479e;
        if (uVar != null) {
            f3 = f;
            Float f7 = (Float) uVar.u(aVar.f8403g, aVar.f8404h.floatValue(), (Float) obj2, (Float) aVar.f8400c, f3, e(), this.f10478d);
            if (f7 != null) {
                return f7.floatValue();
            }
        } else {
            f3 = f;
        }
        if (aVar.f8405i == -3987645.8f) {
            aVar.f8405i = ((Float) obj2).floatValue();
        }
        float f8 = aVar.f8405i;
        if (aVar.f8406j == -3987645.8f) {
            aVar.f8406j = ((Float) aVar.f8400c).floatValue();
        }
        return d2.f.d(f8, aVar.f8406j, f3);
    }
}
