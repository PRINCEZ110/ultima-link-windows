package s5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f10140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10141b;

    public a(Object[] objArr) {
        this.f10140a = objArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10141b < this.f10140a.length;
    }

    @Override // java.util.Iterator
    public final Object next() {
        try {
            Object[] objArr = this.f10140a;
            int i3 = this.f10141b;
            this.f10141b = i3 + 1;
            return objArr[i3];
        } catch (ArrayIndexOutOfBoundsException e7) {
            this.f10141b--;
            throw new NoSuchElementException(e7.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
