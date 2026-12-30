package a3;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s3.b f109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f110b;

    public f(s3.b bVar, String str) {
        this.f109a = bVar;
        this.f110b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f109a == fVar.f109a && this.f110b.equals(fVar.f110b);
    }

    public final int hashCode() {
        return this.f110b.hashCode() + (System.identityHashCode(this.f109a) * 31);
    }
}
