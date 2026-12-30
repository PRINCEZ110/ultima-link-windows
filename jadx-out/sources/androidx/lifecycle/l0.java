package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class l0 implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f1935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p0 f1936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f1937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f1938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h1.d f1939e;

    public l0(Application application, h1.f fVar, Bundle bundle) {
        p0 p0Var;
        this.f1939e = fVar.getSavedStateRegistry();
        this.f1938d = fVar.getLifecycle();
        this.f1937c = bundle;
        this.f1935a = application;
        if (application != null) {
            if (p0.f1946e == null) {
                p0.f1946e = new p0(application);
            }
            p0Var = p0.f1946e;
            s5.d.b(p0Var);
        } else {
            p0Var = new p0(null);
        }
        this.f1936b = p0Var;
    }

    @Override // androidx.lifecycle.q0
    public final n0 a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return b(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public final n0 b(Class cls, String str) {
        m mVar = this.f1938d;
        if (mVar == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = a.class.isAssignableFrom(cls);
        Application application = this.f1935a;
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? m0.a(m0.f1941b, cls) : m0.a(m0.f1940a, cls);
        if (constructorA == null) {
            if (application != null) {
                return this.f1936b.a(cls);
            }
            if (o0.f1945c == null) {
                o0.f1945c = new o0();
            }
            o0 o0Var = o0.f1945c;
            s5.d.b(o0Var);
            return o0Var.a(cls);
        }
        h1.d dVar = this.f1939e;
        s5.d.b(dVar);
        Bundle bundleA = dVar.a(str);
        Class[] clsArr = h0.f;
        h0 h0VarB = i0.b(bundleA, this.f1937c);
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, h0VarB);
        savedStateHandleController.c(mVar, dVar);
        Lifecycle$State lifecycle$State = ((t) mVar).f1953c;
        if (lifecycle$State == Lifecycle$State.f1890b || lifecycle$State.compareTo(Lifecycle$State.f1892d) >= 0) {
            dVar.d();
        } else {
            mVar.a(new LegacySavedStateHandleController$tryToAddRecreator$1(mVar, dVar));
        }
        n0 n0VarB = (!zIsAssignableFrom || application == null) ? m0.b(cls, constructorA, h0VarB) : m0.b(cls, constructorA, application, h0VarB);
        n0VarB.setTagIfAbsent("androidx.lifecycle.savedstate.vm.tag", savedStateHandleController);
        return n0VarB;
    }

    @Override // androidx.lifecycle.q0
    public final n0 d(Class cls, b1.c cVar) {
        o0 o0Var = o0.f1944b;
        LinkedHashMap linkedHashMap = cVar.f2581a;
        String str = (String) linkedHashMap.get(o0Var);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (linkedHashMap.get(i0.f1926a) == null || linkedHashMap.get(i0.f1927b) == null) {
            if (this.f1938d != null) {
                return b(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) linkedHashMap.get(o0.f1943a);
        boolean zIsAssignableFrom = a.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? m0.a(m0.f1941b, cls) : m0.a(m0.f1940a, cls);
        if (constructorA == null) {
            return this.f1936b.d(cls, cVar);
        }
        return (!zIsAssignableFrom || application == null) ? m0.b(cls, constructorA, i0.c(cVar)) : m0.b(cls, constructorA, application, i0.c(cVar));
    }
}
