package t5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10362d;

    public b(int i3, int i6, int i7) {
        this.f10359a = i7;
        this.f10360b = i6;
        boolean z4 = false;
        if (i7 <= 0 ? i3 >= i6 : i3 <= i6) {
            z4 = true;
        }
        this.f10361c = z4;
        this.f10362d = z4 ? i3 : i6;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10361c;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(nextInt());
    }

    public final int nextInt() {
        int i3 = this.f10362d;
        if (i3 != this.f10360b) {
            this.f10362d = this.f10359a + i3;
            return i3;
        }
        if (!this.f10361c) {
            throw new NoSuchElementException();
        }
        this.f10361c = false;
        return i3;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
