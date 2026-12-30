package androidx.fragment.app;

import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n1 f1761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0.d f1762b;

    public i(n1 n1Var, j0.d dVar) {
        this.f1761a = n1Var;
        this.f1762b = dVar;
    }

    public final void a() {
        n1 n1Var = this.f1761a;
        HashSet hashSet = n1Var.f1804e;
        if (hashSet.remove(this.f1762b) && hashSet.isEmpty()) {
            n1Var.b();
        }
    }

    public final boolean b() {
        n1 n1Var = this.f1761a;
        SpecialEffectsController$Operation$State specialEffectsController$Operation$StateC = SpecialEffectsController$Operation$State.c(n1Var.f1802c.mView);
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State = n1Var.f1800a;
        if (specialEffectsController$Operation$StateC == specialEffectsController$Operation$State) {
            return true;
        }
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State2 = SpecialEffectsController$Operation$State.f1685b;
        return (specialEffectsController$Operation$StateC == specialEffectsController$Operation$State2 || specialEffectsController$Operation$State == specialEffectsController$Operation$State2) ? false : true;
    }
}
