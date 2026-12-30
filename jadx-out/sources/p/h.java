package p;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Set {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f9777b;

    public /* synthetic */ h(j jVar, int i3) {
        this.f9776a = i3;
        this.f9777b = jVar;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f9776a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.f9776a) {
            case 0:
                j jVar = this.f9777b;
                int iE = jVar.e();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    jVar.h(entry.getKey(), entry.getValue());
                }
                return iE != jVar.e();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        switch (this.f9776a) {
            case 0:
                this.f9777b.b();
                break;
            default:
                this.f9777b.b();
                break;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f9776a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                j jVar = this.f9777b;
                int iF = jVar.f(key);
                if (iF < 0) {
                    return false;
                }
                Object objC = jVar.c(iF, 1);
                Object value = entry.getValue();
                return objC == value || (objC != null && objC.equals(value));
            default:
                return this.f9777b.f(obj) >= 0;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.f9776a) {
            case 0:
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!contains(it.next())) {
                        return false;
                    }
                }
                return true;
            default:
                Map mapD = this.f9777b.d();
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!mapD.containsKey(it2.next())) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        switch (this.f9776a) {
            case 0:
                break;
        }
        return j.k(this, obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        switch (this.f9776a) {
            case 0:
                j jVar = this.f9777b;
                int iHashCode = 0;
                for (int iE = jVar.e() - 1; iE >= 0; iE--) {
                    Object objC = jVar.c(iE, 0);
                    Object objC2 = jVar.c(iE, 1);
                    iHashCode += (objC == null ? 0 : objC.hashCode()) ^ (objC2 == null ? 0 : objC2.hashCode());
                }
                return iHashCode;
            default:
                j jVar2 = this.f9777b;
                int iHashCode2 = 0;
                for (int iE2 = jVar2.e() - 1; iE2 >= 0; iE2--) {
                    Object objC3 = jVar2.c(iE2, 0);
                    iHashCode2 += objC3 == null ? 0 : objC3.hashCode();
                }
                return iHashCode2;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        switch (this.f9776a) {
            case 0:
                return this.f9777b.e() == 0;
            default:
                return this.f9777b.e() == 0;
        }
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f9776a) {
            case 0:
                return new i(this.f9777b);
            default:
                return new g(this.f9777b, 0);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.f9776a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                j jVar = this.f9777b;
                int iF = jVar.f(obj);
                if (iF < 0) {
                    return false;
                }
                jVar.i(iF);
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.f9776a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                Map mapD = this.f9777b.d();
                int size = mapD.size();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    mapD.remove(it.next());
                }
                return size != mapD.size();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.f9776a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                return j.o(this.f9777b.d(), collection);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        switch (this.f9776a) {
            case 0:
                break;
        }
        return this.f9777b.e();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.f9776a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                return this.f9777b.q(0, objArr);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        switch (this.f9776a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                j jVar = this.f9777b;
                int iE = jVar.e();
                Object[] objArr = new Object[iE];
                for (int i3 = 0; i3 < iE; i3++) {
                    objArr[i3] = jVar.c(i3, 0);
                }
                return objArr;
        }
    }
}
