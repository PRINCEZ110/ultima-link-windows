package p;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Collection, Set {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f9749e = new int[0];
    public static final Object[] f = new Object[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Object[] f9750g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f9751h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Object[] f9752i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f9753j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f9754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f9755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f9757d;

    public c(int i3) {
        if (i3 == 0) {
            this.f9754a = f9749e;
            this.f9755b = f;
        } else {
            a(i3);
        }
        this.f9756c = 0;
    }

    public static void b(int[] iArr, Object[] objArr, int i3) {
        if (iArr.length == 8) {
            synchronized (c.class) {
                try {
                    if (f9753j < 10) {
                        objArr[0] = f9752i;
                        objArr[1] = iArr;
                        for (int i6 = i3 - 1; i6 >= 2; i6--) {
                            objArr[i6] = null;
                        }
                        f9752i = objArr;
                        f9753j++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (c.class) {
                try {
                    if (f9751h < 10) {
                        objArr[0] = f9750g;
                        objArr[1] = iArr;
                        for (int i7 = i3 - 1; i7 >= 2; i7--) {
                            objArr[i7] = null;
                        }
                        f9750g = objArr;
                        f9751h++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void a(int i3) {
        if (i3 == 8) {
            synchronized (c.class) {
                try {
                    Object[] objArr = f9752i;
                    if (objArr != null) {
                        this.f9755b = objArr;
                        f9752i = (Object[]) objArr[0];
                        this.f9754a = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f9753j--;
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (i3 == 4) {
            synchronized (c.class) {
                try {
                    Object[] objArr2 = f9750g;
                    if (objArr2 != null) {
                        this.f9755b = objArr2;
                        f9750g = (Object[]) objArr2[0];
                        this.f9754a = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f9751h--;
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f9754a = new int[i3];
        this.f9755b = new Object[i3];
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i3;
        int iC;
        if (obj == null) {
            iC = d();
            i3 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i3 = iHashCode;
            iC = c(iHashCode, obj);
        }
        if (iC >= 0) {
            return false;
        }
        int i6 = ~iC;
        int i7 = this.f9756c;
        int[] iArr = this.f9754a;
        if (i7 >= iArr.length) {
            int i8 = 8;
            if (i7 >= 8) {
                i8 = (i7 >> 1) + i7;
            } else if (i7 < 4) {
                i8 = 4;
            }
            Object[] objArr = this.f9755b;
            a(i8);
            int[] iArr2 = this.f9754a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f9755b, 0, objArr.length);
            }
            b(iArr, objArr, this.f9756c);
        }
        int i9 = this.f9756c;
        if (i6 < i9) {
            int[] iArr3 = this.f9754a;
            int i10 = i6 + 1;
            System.arraycopy(iArr3, i6, iArr3, i10, i9 - i6);
            Object[] objArr2 = this.f9755b;
            System.arraycopy(objArr2, i6, objArr2, i10, this.f9756c - i6);
        }
        this.f9754a[i6] = i3;
        this.f9755b[i6] = obj;
        this.f9756c++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        int size = collection.size() + this.f9756c;
        int[] iArr = this.f9754a;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f9755b;
            a(size);
            int i3 = this.f9756c;
            if (i3 > 0) {
                System.arraycopy(iArr, 0, this.f9754a, 0, i3);
                System.arraycopy(objArr, 0, this.f9755b, 0, this.f9756c);
            }
            b(iArr, objArr, this.f9756c);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public final int c(int i3, Object obj) {
        int i6 = this.f9756c;
        if (i6 == 0) {
            return -1;
        }
        int iA = d.a(this.f9754a, i6, i3);
        if (iA < 0 || obj.equals(this.f9755b[iA])) {
            return iA;
        }
        int i7 = iA + 1;
        while (i7 < i6 && this.f9754a[i7] == i3) {
            if (obj.equals(this.f9755b[i7])) {
                return i7;
            }
            i7++;
        }
        for (int i8 = iA - 1; i8 >= 0 && this.f9754a[i8] == i3; i8--) {
            if (obj.equals(this.f9755b[i8])) {
                return i8;
            }
        }
        return ~i7;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i3 = this.f9756c;
        if (i3 != 0) {
            b(this.f9754a, this.f9755b, i3);
            this.f9754a = f9749e;
            this.f9755b = f;
            this.f9756c = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? d() : c(obj.hashCode(), obj)) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int d() {
        int i3 = this.f9756c;
        if (i3 == 0) {
            return -1;
        }
        int iA = d.a(this.f9754a, i3, 0);
        if (iA < 0 || this.f9755b[iA] == null) {
            return iA;
        }
        int i6 = iA + 1;
        while (i6 < i3 && this.f9754a[i6] == 0) {
            if (this.f9755b[i6] == null) {
                return i6;
            }
            i6++;
        }
        for (int i7 = iA - 1; i7 >= 0 && this.f9754a[i7] == 0; i7--) {
            if (this.f9755b[i7] == null) {
                return i7;
            }
        }
        return ~i6;
    }

    public final void e(int i3) {
        Object[] objArr = this.f9755b;
        Object obj = objArr[i3];
        int i6 = this.f9756c;
        if (i6 <= 1) {
            b(this.f9754a, objArr, i6);
            this.f9754a = f9749e;
            this.f9755b = f;
            this.f9756c = 0;
            return;
        }
        int[] iArr = this.f9754a;
        if (iArr.length <= 8 || i6 >= iArr.length / 3) {
            int i7 = i6 - 1;
            this.f9756c = i7;
            if (i3 < i7) {
                int i8 = i3 + 1;
                System.arraycopy(iArr, i8, iArr, i3, i7 - i3);
                Object[] objArr2 = this.f9755b;
                System.arraycopy(objArr2, i8, objArr2, i3, this.f9756c - i3);
            }
            this.f9755b[this.f9756c] = null;
            return;
        }
        a(i6 > 8 ? i6 + (i6 >> 1) : 8);
        this.f9756c--;
        if (i3 > 0) {
            System.arraycopy(iArr, 0, this.f9754a, 0, i3);
            System.arraycopy(objArr, 0, this.f9755b, 0, i3);
        }
        int i9 = this.f9756c;
        if (i3 < i9) {
            int i10 = i3 + 1;
            System.arraycopy(iArr, i10, this.f9754a, i3, i9 - i3);
            System.arraycopy(objArr, i10, this.f9755b, i3, this.f9756c - i3);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.f9756c != set.size()) {
                return false;
            }
            for (int i3 = 0; i3 < this.f9756c; i3++) {
                try {
                    if (!set.contains(this.f9755b[i3])) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f9754a;
        int i3 = this.f9756c;
        int i6 = 0;
        for (int i7 = 0; i7 < i3; i7++) {
            i6 += iArr[i7];
        }
        return i6;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f9756c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        if (this.f9757d == null) {
            this.f9757d = new a(1, this);
        }
        a aVar = this.f9757d;
        if (((h) aVar.f9783b) == null) {
            aVar.f9783b = new h(aVar, 1);
        }
        return ((h) aVar.f9783b).iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iD = obj == null ? d() : c(obj.hashCode(), obj);
        if (iD < 0) {
            return false;
        }
        e(iD);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        boolean z4 = false;
        for (int i3 = this.f9756c - 1; i3 >= 0; i3--) {
            if (!collection.contains(this.f9755b[i3])) {
                e(i3);
                z4 = true;
            }
        }
        return z4;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f9756c;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        int i3 = this.f9756c;
        Object[] objArr = new Object[i3];
        System.arraycopy(this.f9755b, 0, objArr, 0, i3);
        return objArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f9756c * 14);
        sb.append('{');
        for (int i3 = 0; i3 < this.f9756c; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = this.f9755b[i3];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        if (objArr.length < this.f9756c) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f9756c);
        }
        System.arraycopy(this.f9755b, 0, objArr, 0, this.f9756c);
        int length = objArr.length;
        int i3 = this.f9756c;
        if (length > i3) {
            objArr[i3] = null;
        }
        return objArr;
    }
}
