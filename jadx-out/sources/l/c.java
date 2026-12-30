package l;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f8900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f8901d;

    public c(Object obj, Object obj2) {
        this.f8898a = obj;
        this.f8899b = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f8898a.equals(cVar.f8898a) && this.f8899b.equals(cVar.f8899b);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f8898a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f8899b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f8898a.hashCode() ^ this.f8899b.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f8898a + "=" + this.f8899b;
    }
}
