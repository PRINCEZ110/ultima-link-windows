package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class o0 implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o0 f1943a = new o0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o0 f1944b = new o0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static o0 f1945c;

    @Override // androidx.lifecycle.q0
    public n0 a(Class cls) throws InvocationTargetException {
        try {
            Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            s5.d.d(objNewInstance, "{\n                modelC…wInstance()\n            }");
            return (n0) objNewInstance;
        } catch (IllegalAccessException e7) {
            throw new RuntimeException("Cannot create an instance of " + cls, e7);
        } catch (InstantiationException e8) {
            throw new RuntimeException("Cannot create an instance of " + cls, e8);
        } catch (NoSuchMethodException e9) {
            throw new RuntimeException("Cannot create an instance of " + cls, e9);
        }
    }
}
