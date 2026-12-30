package p;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Iterator, Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9778a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f9781d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9780c = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9779b = -1;

    public i(j jVar) {
        this.f9781d = jVar;
        this.f9778a = jVar.e() - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f9780c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i3 = this.f9779b;
        j jVar = this.f9781d;
        Object objC = jVar.c(i3, 0);
        if (key != objC && (key == null || !key.equals(objC))) {
            return false;
        }
        Object value = entry.getValue();
        Object objC2 = jVar.c(this.f9779b, 1);
        return value == objC2 || (value != null && value.equals(objC2));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (!this.f9780c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.f9781d.c(this.f9779b, 0);
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (!this.f9780c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.f9781d.c(this.f9779b, 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9779b < this.f9778a;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f9780c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i3 = this.f9779b;
        j jVar = this.f9781d;
        Object objC = jVar.c(i3, 0);
        Object objC2 = jVar.c(this.f9779b, 1);
        return (objC == null ? 0 : objC.hashCode()) ^ (objC2 != null ? objC2.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f9779b++;
        this.f9780c = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f9780c) {
            throw new IllegalStateException();
        }
        this.f9781d.i(this.f9779b);
        this.f9779b--;
        this.f9778a--;
        this.f9780c = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f9780c) {
            return this.f9781d.j(this.f9779b, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
