package com.google.android.gms.internal.location;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class i extends j implements ListIterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final zzex f3576d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(zzex zzexVar, int i3) {
        super(0);
        int size = zzexVar.size();
        if (i3 < 0 || i3 > size) {
            throw new IndexOutOfBoundsException(o3.e.Z(i3, size, "index"));
        }
        this.f3574b = size;
        this.f3575c = i3;
        this.f3576d = zzexVar;
    }

    public final Object a(int i3) {
        return this.f3576d.get(i3);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f3575c < this.f3574b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f3575c > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f3575c;
        this.f3575c = i3 + 1;
        return a(i3);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f3575c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f3575c - 1;
        this.f3575c = i3;
        return a(i3);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f3575c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
