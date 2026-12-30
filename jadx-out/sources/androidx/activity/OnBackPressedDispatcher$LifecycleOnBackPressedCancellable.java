package androidx.activity;

import androidx.fragment.app.k0;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.p;
import androidx.lifecycle.r;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
class OnBackPressedDispatcher$LifecycleOnBackPressedCancellable implements p, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.m f219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k0 f220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f222d;

    public OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(m mVar, androidx.lifecycle.m mVar2, k0 k0Var) {
        this.f222d = mVar;
        this.f219a = mVar2;
        this.f220b = k0Var;
        mVar2.a(this);
    }

    @Override // androidx.lifecycle.p
    public final void b(r rVar, Lifecycle$Event lifecycle$Event) {
        if (lifecycle$Event != Lifecycle$Event.ON_START) {
            if (lifecycle$Event != Lifecycle$Event.ON_STOP) {
                if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    cancel();
                    return;
                }
                return;
            } else {
                l lVar = this.f221c;
                if (lVar != null) {
                    lVar.cancel();
                    return;
                }
                return;
            }
        }
        m mVar = this.f222d;
        ArrayDeque arrayDeque = mVar.f241b;
        k0 k0Var = this.f220b;
        arrayDeque.add(k0Var);
        l lVar2 = new l(mVar, k0Var);
        k0Var.f1780b.add(lVar2);
        if (no.nordicsemi.android.support.v18.scanner.b.L()) {
            mVar.c();
            k0Var.f1781c = mVar.f242c;
        }
        this.f221c = lVar2;
    }

    @Override // androidx.activity.a
    public final void cancel() {
        this.f219a.b(this);
        this.f220b.f1780b.remove(this);
        l lVar = this.f221c;
        if (lVar != null) {
            lVar.cancel();
            this.f221c = null;
        }
    }
}
