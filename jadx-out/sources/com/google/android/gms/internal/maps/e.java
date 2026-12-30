package com.google.android.gms.internal.maps;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class e extends com.google.android.gms.internal.location.j implements ListIterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final zzbi f3627d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(zzbi zzbiVar, int i3) {
        super(1);
        int size = zzbiVar.size();
        if (i3 < 0 || i3 > size) {
            throw new IndexOutOfBoundsException(m2.a.W(i3, size, "index"));
        }
        this.f3625b = size;
        this.f3626c = i3;
        this.f3627d = zzbiVar;
    }

    public final Object a(int i3) {
        return this.f3627d.get(i3);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f3626c < this.f3625b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f3626c > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f3626c;
        this.f3626c = i3 + 1;
        return a(i3);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f3626c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f3626c - 1;
        this.f3626c = i3;
        return a(i3);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f3626c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
