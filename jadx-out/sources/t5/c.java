package t5;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {
    static {
        new c(1, 0, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        if (isEmpty() && ((c) obj).isEmpty()) {
            return true;
        }
        c cVar = (c) obj;
        return this.f10356a == cVar.f10356a && this.f10357b == cVar.f10357b;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f10356a * 31) + this.f10357b;
    }

    public final boolean isEmpty() {
        return this.f10356a > this.f10357b;
    }

    public final String toString() {
        return this.f10356a + ".." + this.f10357b;
    }
}
