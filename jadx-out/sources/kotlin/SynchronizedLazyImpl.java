package kotlin;

import java.io.Serializable;
import k5.b;
import s5.d;

/* JADX INFO: loaded from: classes.dex */
final class SynchronizedLazyImpl<T> implements k5.a, Serializable {
    private r5.a initializer;
    private volatile Object _value = b.f8887a;
    private final Object lock = this;

    public SynchronizedLazyImpl(r5.a aVar) {
        this.initializer = aVar;
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }

    @Override // k5.a
    public final boolean a() {
        return this._value != b.f8887a;
    }

    @Override // k5.a
    public final Object getValue() {
        Object objA;
        Object obj = this._value;
        b bVar = b.f8887a;
        if (obj != bVar) {
            return obj;
        }
        synchronized (this.lock) {
            objA = this._value;
            if (objA == bVar) {
                r5.a aVar = this.initializer;
                d.b(aVar);
                objA = aVar.a();
                this._value = objA;
                this.initializer = null;
            }
        }
        return objA;
    }

    public final String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
