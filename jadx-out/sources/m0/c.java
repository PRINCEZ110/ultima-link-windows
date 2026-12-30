package m0;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8951b;

    public c(Object obj, Object obj2) {
        this.f8950a = obj;
        this.f8951b = obj2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return b.a(cVar.f8950a, this.f8950a) && b.a(cVar.f8951b, this.f8951b);
    }

    public final int hashCode() {
        Object obj = this.f8950a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f8951b;
        return (obj2 != null ? obj2.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        return "Pair{" + this.f8950a + " " + this.f8951b + "}";
    }
}
