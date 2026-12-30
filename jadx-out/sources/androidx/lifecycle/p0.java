package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class p0 extends o0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static p0 f1946e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Application f1947d;

    public p0(Application application) {
        this.f1947d = application;
    }

    @Override // androidx.lifecycle.o0, androidx.lifecycle.q0
    public final n0 a(Class cls) {
        Application application = this.f1947d;
        if (application != null) {
            return b(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    public final n0 b(Class cls, Application application) {
        if (!a.class.isAssignableFrom(cls)) {
            return super.a(cls);
        }
        try {
            n0 n0Var = (n0) cls.getConstructor(Application.class).newInstance(application);
            s5.d.d(n0Var, "{\n                try {\n…          }\n            }");
            return n0Var;
        } catch (IllegalAccessException e7) {
            throw new RuntimeException("Cannot create an instance of " + cls, e7);
        } catch (InstantiationException e8) {
            throw new RuntimeException("Cannot create an instance of " + cls, e8);
        } catch (NoSuchMethodException e9) {
            throw new RuntimeException("Cannot create an instance of " + cls, e9);
        } catch (InvocationTargetException e10) {
            throw new RuntimeException("Cannot create an instance of " + cls, e10);
        }
    }

    @Override // androidx.lifecycle.q0
    public final n0 d(Class cls, b1.c cVar) {
        if (this.f1947d != null) {
            return a(cls);
        }
        Application application = (Application) cVar.f2581a.get(o0.f1943a);
        if (application != null) {
            return b(cls, application);
        }
        if (a.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }
        return super.a(cls);
    }
}
