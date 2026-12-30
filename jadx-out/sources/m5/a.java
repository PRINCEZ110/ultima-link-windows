package m5;

import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.collections.builders.ListBuilder;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListBuilder f9054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9056c = -1;

    public a(ListBuilder listBuilder, int i3) {
        this.f9054a = listBuilder;
        this.f9055b = i3;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i3 = this.f9055b;
        this.f9055b = i3 + 1;
        this.f9054a.add(i3, obj);
        this.f9056c = -1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f9055b < this.f9054a.length;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f9055b > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i3 = this.f9055b;
        ListBuilder listBuilder = this.f9054a;
        if (i3 >= listBuilder.length) {
            throw new NoSuchElementException();
        }
        int i6 = this.f9055b;
        this.f9055b = i6 + 1;
        this.f9056c = i6;
        return listBuilder.array[listBuilder.offset + this.f9056c];
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f9055b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i3 = this.f9055b;
        if (i3 <= 0) {
            throw new NoSuchElementException();
        }
        int i6 = i3 - 1;
        this.f9055b = i6;
        this.f9056c = i6;
        ListBuilder listBuilder = this.f9054a;
        return listBuilder.array[listBuilder.offset + this.f9056c];
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f9055b - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i3 = this.f9056c;
        if (i3 == -1) {
            throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
        }
        this.f9054a.b(i3);
        this.f9055b = this.f9056c;
        this.f9056c = -1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        int i3 = this.f9056c;
        if (i3 == -1) {
            throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
        }
        this.f9054a.set(i3, obj);
    }
}
