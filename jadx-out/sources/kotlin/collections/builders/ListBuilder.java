package kotlin.collections.builders;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import l5.a;
import s5.d;

/* JADX INFO: loaded from: classes.dex */
public final class ListBuilder<E> extends a implements List<E>, RandomAccess, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ListBuilder f8891a;
    private E[] array;
    private final ListBuilder<E> backing;
    private boolean isReadOnly;
    private int length;
    private int offset;
    private final ListBuilder<E> root;

    static {
        ListBuilder listBuilder = new ListBuilder(0);
        listBuilder.isReadOnly = true;
        f8891a = listBuilder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ListBuilder(Object[] objArr, int i3, int i6, boolean z4, ListBuilder listBuilder, ListBuilder listBuilder2) {
        this.array = objArr;
        this.offset = i3;
        this.length = i6;
        this.isReadOnly = z4;
        this.backing = listBuilder;
        this.root = listBuilder2;
    }

    private final Object writeReplace() throws NotSerializableException {
        ListBuilder<E> listBuilder;
        if (this.isReadOnly || ((listBuilder = this.root) != null && listBuilder.isReadOnly)) {
            return new SerializedCollection(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    @Override // l5.a
    public final int a() {
        return this.length;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        i();
        g(this.offset + this.length, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        d.e(collection, "elements");
        i();
        int size = collection.size();
        f(this.offset + this.length, collection, size);
        return size > 0;
    }

    @Override // l5.a
    public final Object b(int i3) {
        i();
        int i6 = this.length;
        if (i3 >= 0 && i3 < i6) {
            return k(this.offset + i3);
        }
        throw new IndexOutOfBoundsException("index: " + i3 + ", size: " + i6);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        i();
        l(this.offset, this.length);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            E[] eArr = this.array;
            int i3 = this.offset;
            int i6 = this.length;
            if (i6 == list.size()) {
                for (int i7 = 0; i7 < i6; i7++) {
                    if (d.a(eArr[i3 + i7], list.get(i7))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(int i3, Collection collection, int i6) {
        ListBuilder<E> listBuilder = this.backing;
        if (listBuilder != null) {
            listBuilder.f(i3, collection, i6);
            this.array = this.backing.array;
            this.length += i6;
        } else {
            j(i3, i6);
            Iterator<E> it = collection.iterator();
            for (int i7 = 0; i7 < i6; i7++) {
                this.array[i3 + i7] = it.next();
            }
        }
    }

    public final void g(int i3, Object obj) {
        ListBuilder<E> listBuilder = this.backing;
        if (listBuilder == null) {
            j(i3, 1);
            ((E[]) this.array)[i3] = obj;
        } else {
            listBuilder.g(i3, obj);
            this.array = this.backing.array;
            this.length++;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        int i6 = this.length;
        if (i3 >= 0 && i3 < i6) {
            return this.array[this.offset + i3];
        }
        throw new IndexOutOfBoundsException("index: " + i3 + ", size: " + i6);
    }

    public final ListBuilder h() {
        if (this.backing != null) {
            throw new IllegalStateException();
        }
        i();
        this.isReadOnly = true;
        return this.length > 0 ? this : f8891a;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        E[] eArr = this.array;
        int i3 = this.offset;
        int i6 = this.length;
        int iHashCode = 1;
        for (int i7 = 0; i7 < i6; i7++) {
            E e7 = eArr[i3 + i7];
            iHashCode = (iHashCode * 31) + (e7 != null ? e7.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i() {
        ListBuilder<E> listBuilder;
        if (this.isReadOnly || ((listBuilder = this.root) != null && listBuilder.isReadOnly)) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i3 = 0; i3 < this.length; i3++) {
            if (d.a(this.array[this.offset + i3], obj)) {
                return i3;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.length == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new m5.a(this, 0);
    }

    public final void j(int i3, int i6) {
        int i7 = this.length + i6;
        if (this.backing != null) {
            throw new IllegalStateException();
        }
        if (i7 < 0) {
            throw new OutOfMemoryError();
        }
        E[] eArr = this.array;
        if (i7 > eArr.length) {
            int length = eArr.length;
            int i8 = length + (length >> 1);
            if (i8 - i7 < 0) {
                i8 = i7;
            }
            if (i8 - 2147483639 > 0) {
                i8 = i7 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            E[] eArr2 = (E[]) Arrays.copyOf(eArr, i8);
            d.d(eArr2, "copyOf(this, newSize)");
            this.array = eArr2;
        }
        E[] eArr3 = this.array;
        l5.d.a0(i3 + i6, i3, this.offset + this.length, eArr3, eArr3);
        this.length += i6;
    }

    public final Object k(int i3) {
        ListBuilder<E> listBuilder = this.backing;
        if (listBuilder != null) {
            Object objK = listBuilder.k(i3);
            this.length--;
            return objK;
        }
        E[] eArr = this.array;
        E e7 = eArr[i3];
        l5.d.a0(i3, i3 + 1, this.offset + this.length, eArr, eArr);
        E[] eArr2 = this.array;
        int i6 = (this.offset + this.length) - 1;
        d.e(eArr2, "<this>");
        eArr2[i6] = null;
        this.length--;
        return e7;
    }

    public final void l(int i3, int i6) {
        ListBuilder<E> listBuilder = this.backing;
        if (listBuilder != null) {
            listBuilder.l(i3, i6);
        } else {
            E[] eArr = this.array;
            l5.d.a0(i3, i3 + i6, this.length, eArr, eArr);
            E[] eArr2 = this.array;
            int i7 = this.length;
            m2.a.O(eArr2, i7 - i6, i7);
        }
        this.length -= i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i3 = this.length - 1; i3 >= 0; i3--) {
            if (d.a(this.array[this.offset + i3], obj)) {
                return i3;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return new m5.a(this, 0);
    }

    public final int m(int i3, int i6, Collection collection, boolean z4) {
        ListBuilder<E> listBuilder = this.backing;
        if (listBuilder != null) {
            int iM = listBuilder.m(i3, i6, collection, z4);
            this.length -= iM;
            return iM;
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 < i6) {
            int i9 = i3 + i7;
            if (collection.contains(this.array[i9]) == z4) {
                E[] eArr = this.array;
                i7++;
                eArr[i8 + i3] = eArr[i9];
                i8++;
            } else {
                i7++;
            }
        }
        int i10 = i6 - i8;
        E[] eArr2 = this.array;
        l5.d.a0(i3 + i8, i6 + i3, this.length, eArr2, eArr2);
        E[] eArr3 = this.array;
        int i11 = this.length;
        m2.a.O(eArr3, i11 - i10, i11);
        this.length -= i10;
        return i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        i();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            b(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        d.e(collection, "elements");
        i();
        return m(this.offset, this.length, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        d.e(collection, "elements");
        i();
        return m(this.offset, this.length, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        i();
        int i6 = this.length;
        if (i3 < 0 || i3 >= i6) {
            throw new IndexOutOfBoundsException("index: " + i3 + ", size: " + i6);
        }
        Object[] objArr = this.array;
        int i7 = this.offset;
        Object obj2 = objArr[i7 + i3];
        objArr[i7 + i3] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i3, int i6) {
        int i7 = this.length;
        if (i3 < 0 || i6 > i7) {
            throw new IndexOutOfBoundsException("fromIndex: " + i3 + ", toIndex: " + i6 + ", size: " + i7);
        }
        if (i3 > i6) {
            throw new IllegalArgumentException("fromIndex: " + i3 + " > toIndex: " + i6);
        }
        E[] eArr = this.array;
        int i8 = this.offset + i3;
        int i9 = i6 - i3;
        boolean z4 = this.isReadOnly;
        ListBuilder<E> listBuilder = this.root;
        return new ListBuilder(eArr, i8, i9, z4, this, listBuilder == null ? this : listBuilder);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        d.e(objArr, "destination");
        int length = objArr.length;
        int i3 = this.length;
        if (length < i3) {
            E[] eArr = this.array;
            int i6 = this.offset;
            Object[] objArrCopyOfRange = Arrays.copyOfRange(eArr, i6, i3 + i6, objArr.getClass());
            d.d(objArrCopyOfRange, "copyOfRange(array, offse…h, destination.javaClass)");
            return objArrCopyOfRange;
        }
        E[] eArr2 = this.array;
        int i7 = this.offset;
        l5.d.a0(0, i7, i3 + i7, eArr2, objArr);
        int length2 = objArr.length;
        int i8 = this.length;
        if (length2 > i8) {
            objArr[i8] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        E[] eArr = this.array;
        int i3 = this.offset;
        int i6 = this.length;
        StringBuilder sb = new StringBuilder((i6 * 3) + 2);
        sb.append("[");
        for (int i7 = 0; i7 < i6; i7++) {
            if (i7 > 0) {
                sb.append(", ");
            }
            sb.append(eArr[i3 + i7]);
        }
        sb.append("]");
        String string = sb.toString();
        d.d(string, "sb.toString()");
        return string;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i3) {
        int i6 = this.length;
        if (i3 >= 0 && i3 <= i6) {
            return new m5.a(this, i3);
        }
        throw new IndexOutOfBoundsException("index: " + i3 + ", size: " + i6);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        i();
        int i6 = this.length;
        if (i3 >= 0 && i3 <= i6) {
            g(this.offset + i3, obj);
            return;
        }
        throw new IndexOutOfBoundsException("index: " + i3 + ", size: " + i6);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i3, Collection collection) {
        d.e(collection, "elements");
        i();
        int i6 = this.length;
        if (i3 >= 0 && i3 <= i6) {
            int size = collection.size();
            f(this.offset + i3, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException("index: " + i3 + ", size: " + i6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        E[] eArr = this.array;
        int i3 = this.offset;
        int i6 = this.length + i3;
        d.e(eArr, "<this>");
        int length = eArr.length;
        if (i6 <= length) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(eArr, i3, i6);
            d.d(objArrCopyOfRange, "copyOfRange(this, fromIndex, toIndex)");
            return objArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i6 + ") is greater than size (" + length + ").");
    }

    public ListBuilder() {
        this(10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ListBuilder(int i3) {
        this(new Object[i3], 0, 0, false, null, null);
        if (i3 >= 0) {
            return;
        }
        throw new IllegalArgumentException("capacity must be non-negative.");
    }
}
