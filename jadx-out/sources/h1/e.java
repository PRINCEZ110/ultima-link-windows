package h1;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.m;
import androidx.lifecycle.t;
import androidx.savedstate.Recreator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f8541b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8542c;

    public e(f fVar) {
        this.f8540a = fVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.lifecycle.r, h1.f, java.lang.Object] */
    public final void a() {
        ?? r3 = this.f8540a;
        m lifecycle = r3.getLifecycle();
        if (((t) lifecycle).f1953c != Lifecycle$State.f1890b) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.a(new Recreator(r3));
        d dVar = this.f8541b;
        dVar.getClass();
        if (dVar.f8536b) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        lifecycle.a(new a(0, dVar));
        dVar.f8536b = true;
        this.f8542c = true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.r, java.lang.Object] */
    public final void b(Bundle bundle) {
        if (!this.f8542c) {
            a();
        }
        t tVar = (t) this.f8540a.getLifecycle();
        if (tVar.f1953c.compareTo(Lifecycle$State.f1892d) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + tVar.f1953c).toString());
        }
        d dVar = this.f8541b;
        if (!dVar.f8536b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (dVar.f8538d) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        dVar.f8537c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        dVar.f8538d = true;
    }

    public final void c(Bundle bundle) {
        s5.d.e(bundle, "outBundle");
        d dVar = this.f8541b;
        dVar.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = dVar.f8537c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        l.f fVar = dVar.f8535a;
        fVar.getClass();
        l.d dVar2 = new l.d(fVar);
        fVar.f8907c.put(dVar2, Boolean.FALSE);
        while (dVar2.hasNext()) {
            Map.Entry entry = (Map.Entry) dVar2.next();
            bundle2.putBundle((String) entry.getKey(), ((c) entry.getValue()).saveState());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
