package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public interface q0 {
    default n0 a(Class cls) {
        throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
    }

    default n0 d(Class cls, b1.c cVar) {
        return a(cls);
    }
}
