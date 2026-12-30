package kotlin;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class InitializedLazyImpl<T> implements k5.a, Serializable {
    private final T value;

    /* JADX WARN: Multi-variable type inference failed */
    public InitializedLazyImpl(Object obj) {
        this.value = obj;
    }

    @Override // k5.a
    public final boolean a() {
        throw null;
    }

    @Override // k5.a
    public final Object getValue() {
        return this.value;
    }

    public final String toString() {
        return String.valueOf(this.value);
    }
}
