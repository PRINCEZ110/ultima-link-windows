package androidx.fragment.app;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class t extends androidx.activity.result.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f1845a;

    public t(AtomicReference atomicReference) {
        this.f1845a = atomicReference;
    }

    @Override // androidx.activity.result.b
    public final void a(Object obj) {
        androidx.activity.result.b bVar = (androidx.activity.result.b) this.f1845a.get();
        if (bVar == null) {
            throw new IllegalStateException("Operation cannot be started before fragment is in created state");
        }
        bVar.a(obj);
    }
}
