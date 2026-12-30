package p;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9774d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f9775e;

    public g(j jVar, int i3) {
        this.f9775e = jVar;
        this.f9771a = i3;
        this.f9772b = jVar.e();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9773c < this.f9772b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objC = this.f9775e.c(this.f9773c, this.f9771a);
        this.f9773c++;
        this.f9774d = true;
        return objC;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f9774d) {
            throw new IllegalStateException();
        }
        int i3 = this.f9773c - 1;
        this.f9773c = i3;
        this.f9772b--;
        this.f9774d = false;
        this.f9775e.i(i3);
    }
}
