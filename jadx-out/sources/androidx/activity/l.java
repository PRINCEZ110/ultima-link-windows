package androidx.activity;

import androidx.fragment.app.k0;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class l implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k0 f238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f239b;

    public l(m mVar, k0 k0Var) {
        this.f239b = mVar;
        this.f238a = k0Var;
    }

    @Override // androidx.activity.a
    public final void cancel() {
        m mVar = this.f239b;
        ArrayDeque arrayDeque = mVar.f241b;
        k0 k0Var = this.f238a;
        arrayDeque.remove(k0Var);
        k0Var.f1780b.remove(this);
        if (no.nordicsemi.android.support.v18.scanner.b.L()) {
            k0Var.f1781c = null;
            mVar.c();
        }
    }
}
