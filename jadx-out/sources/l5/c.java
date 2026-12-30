package l5;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Collection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8948b;

    public /* synthetic */ c(int i3, Object obj) {
        this.f8947a = i3;
        this.f8948b = obj;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f8947a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.f8947a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Collection
    public final void clear() {
        switch (this.f8947a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                ((p.j) this.f8948b).b();
                return;
        }
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        int i3;
        switch (this.f8947a) {
            case 0:
                Object[] objArr = (Object[]) this.f8948b;
                s5.d.e(objArr, "<this>");
                if (obj == null) {
                    int length = objArr.length;
                    i3 = 0;
                    while (i3 < length) {
                        if (objArr[i3] != null) {
                            i3++;
                        }
                    }
                    i3 = -1;
                } else {
                    int length2 = objArr.length;
                    for (int i6 = 0; i6 < length2; i6++) {
                        if (obj.equals(objArr[i6])) {
                            i3 = i6;
                        }
                    }
                    i3 = -1;
                }
                return i3 >= 0;
            default:
                return ((p.j) this.f8948b).g(obj) >= 0;
        }
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.f8947a) {
            case 0:
                s5.d.e(collection, "elements");
                if (collection.isEmpty()) {
                    return true;
                }
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!contains(it.next())) {
                        return false;
                    }
                }
                return true;
            default:
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!contains(it2.next())) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        switch (this.f8947a) {
            case 0:
                return ((Object[]) this.f8948b).length == 0;
            default:
                return ((p.j) this.f8948b).e() == 0;
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f8947a) {
            case 0:
                return new s5.a((Object[]) this.f8948b);
            default:
                return new p.g((p.j) this.f8948b, 1);
        }
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.f8947a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                p.j jVar = (p.j) this.f8948b;
                int iG = jVar.g(obj);
                if (iG < 0) {
                    return false;
                }
                jVar.i(iG);
                return true;
        }
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.f8947a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                p.j jVar = (p.j) this.f8948b;
                int iE = jVar.e();
                int i3 = 0;
                boolean z4 = false;
                while (i3 < iE) {
                    if (collection.contains(jVar.c(i3, 1))) {
                        jVar.i(i3);
                        i3--;
                        iE--;
                        z4 = true;
                    }
                    i3++;
                }
                return z4;
        }
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.f8947a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                p.j jVar = (p.j) this.f8948b;
                int iE = jVar.e();
                int i3 = 0;
                boolean z4 = false;
                while (i3 < iE) {
                    if (!collection.contains(jVar.c(i3, 1))) {
                        jVar.i(i3);
                        i3--;
                        iE--;
                        z4 = true;
                    }
                    i3++;
                }
                return z4;
        }
    }

    @Override // java.util.Collection
    public final int size() {
        switch (this.f8947a) {
            case 0:
                return ((Object[]) this.f8948b).length;
            default:
                return ((p.j) this.f8948b).e();
        }
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        switch (this.f8947a) {
            case 0:
                Object[] objArr = (Object[]) this.f8948b;
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length, Object[].class);
                s5.d.d(objArrCopyOf, "copyOf(this, this.size, Array<Any?>::class.java)");
                return objArrCopyOf;
            default:
                p.j jVar = (p.j) this.f8948b;
                int iE = jVar.e();
                Object[] objArr2 = new Object[iE];
                for (int i3 = 0; i3 < iE; i3++) {
                    objArr2[i3] = jVar.c(i3, 1);
                }
                return objArr2;
        }
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.f8947a) {
            case 0:
                s5.d.e(objArr, "array");
                return s5.d.i(this, objArr);
            default:
                return ((p.j) this.f8948b).q(1, objArr);
        }
    }
}
