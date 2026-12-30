package u1;

import a0.u;
import com.airbnb.lottie.f0;

/* JADX INFO: loaded from: classes.dex */
public final class g extends u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f10483d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(u uVar) {
        super(16);
        this.f10483d = uVar;
    }

    @Override // a0.u
    public final Object t(e2.b bVar) {
        Float f = (Float) ((f0) this.f10483d.f39c);
        if (f == null) {
            return null;
        }
        return Float.valueOf(f.floatValue() * 2.55f);
    }
}
