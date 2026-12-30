package p;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Object[] f9785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f9786e;
    public static Object[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f9787g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f9788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f9789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9790c;

    public k() {
        this.f9788a = d.f9758a;
        this.f9789b = d.f9760c;
        this.f9790c = 0;
    }

    public static void c(int[] iArr, Object[] objArr, int i3) {
        if (iArr.length == 8) {
            synchronized (k.class) {
                try {
                    if (f9787g < 10) {
                        objArr[0] = f;
                        objArr[1] = iArr;
                        for (int i6 = (i3 << 1) - 1; i6 >= 2; i6--) {
                            objArr[i6] = null;
                        }
                        f = objArr;
                        f9787g++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (k.class) {
                try {
                    if (f9786e < 10) {
                        objArr[0] = f9785d;
                        objArr[1] = iArr;
                        for (int i7 = (i3 << 1) - 1; i7 >= 2; i7--) {
                            objArr[i7] = null;
                        }
                        f9785d = objArr;
                        f9786e++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void a(int i3) {
        if (i3 == 8) {
            synchronized (k.class) {
                try {
                    Object[] objArr = f;
                    if (objArr != null) {
                        this.f9789b = objArr;
                        f = (Object[]) objArr[0];
                        this.f9788a = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f9787g--;
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (i3 == 4) {
            synchronized (k.class) {
                try {
                    Object[] objArr2 = f9785d;
                    if (objArr2 != null) {
                        this.f9789b = objArr2;
                        f9785d = (Object[]) objArr2[0];
                        this.f9788a = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f9786e--;
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f9788a = new int[i3];
        this.f9789b = new Object[i3 << 1];
    }

    public final void b(int i3) {
        int i6 = this.f9790c;
        int[] iArr = this.f9788a;
        if (iArr.length < i3) {
            Object[] objArr = this.f9789b;
            a(i3);
            if (this.f9790c > 0) {
                System.arraycopy(iArr, 0, this.f9788a, 0, i6);
                System.arraycopy(objArr, 0, this.f9789b, 0, i6 << 1);
            }
            c(iArr, objArr, i6);
        }
        if (this.f9790c != i6) {
            throw new ConcurrentModificationException();
        }
    }

    public final void clear() {
        int i3 = this.f9790c;
        if (i3 > 0) {
            int[] iArr = this.f9788a;
            Object[] objArr = this.f9789b;
            this.f9788a = d.f9758a;
            this.f9789b = d.f9760c;
            this.f9790c = 0;
            c(iArr, objArr, i3);
        }
        if (this.f9790c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean containsKey(Object obj) {
        return e(obj) >= 0;
    }

    public final boolean containsValue(Object obj) {
        return g(obj) >= 0;
    }

    public final int d(int i3, Object obj) {
        int i6 = this.f9790c;
        if (i6 == 0) {
            return -1;
        }
        try {
            int iA = d.a(this.f9788a, i6, i3);
            if (iA < 0 || obj.equals(this.f9789b[iA << 1])) {
                return iA;
            }
            int i7 = iA + 1;
            while (i7 < i6 && this.f9788a[i7] == i3) {
                if (obj.equals(this.f9789b[i7 << 1])) {
                    return i7;
                }
                i7++;
            }
            for (int i8 = iA - 1; i8 >= 0 && this.f9788a[i8] == i3; i8--) {
                if (obj.equals(this.f9789b[i8 << 1])) {
                    return i8;
                }
            }
            return ~i7;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final int e(Object obj) {
        return obj == null ? f() : d(obj.hashCode(), obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.f9790c != kVar.f9790c) {
                return false;
            }
            for (int i3 = 0; i3 < this.f9790c; i3++) {
                try {
                    Object objH = h(i3);
                    Object objJ = j(i3);
                    Object orDefault = kVar.getOrDefault(objH, null);
                    if (objJ == null) {
                        if (orDefault != null || !kVar.containsKey(objH)) {
                            return false;
                        }
                    } else if (!objJ.equals(orDefault)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.f9790c != map.size()) {
                return false;
            }
            for (int i6 = 0; i6 < this.f9790c; i6++) {
                try {
                    Object objH2 = h(i6);
                    Object objJ2 = j(i6);
                    Object obj2 = map.get(objH2);
                    if (objJ2 == null) {
                        if (obj2 != null || !map.containsKey(objH2)) {
                            return false;
                        }
                    } else if (!objJ2.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f() {
        int i3 = this.f9790c;
        if (i3 == 0) {
            return -1;
        }
        try {
            int iA = d.a(this.f9788a, i3, 0);
            if (iA < 0 || this.f9789b[iA << 1] == null) {
                return iA;
            }
            int i6 = iA + 1;
            while (i6 < i3 && this.f9788a[i6] == 0) {
                if (this.f9789b[i6 << 1] == null) {
                    return i6;
                }
                i6++;
            }
            for (int i7 = iA - 1; i7 >= 0 && this.f9788a[i7] == 0; i7--) {
                if (this.f9789b[i7 << 1] == null) {
                    return i7;
                }
            }
            return ~i6;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final int g(Object obj) {
        int i3 = this.f9790c * 2;
        Object[] objArr = this.f9789b;
        if (obj == null) {
            for (int i6 = 1; i6 < i3; i6 += 2) {
                if (objArr[i6] == null) {
                    return i6 >> 1;
                }
            }
            return -1;
        }
        for (int i7 = 1; i7 < i3; i7 += 2) {
            if (obj.equals(objArr[i7])) {
                return i7 >> 1;
            }
        }
        return -1;
    }

    public final Object get(Object obj) {
        return getOrDefault(obj, null);
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iE = e(obj);
        return iE >= 0 ? this.f9789b[(iE << 1) + 1] : obj2;
    }

    public final Object h(int i3) {
        return this.f9789b[i3 << 1];
    }

    public final int hashCode() {
        int[] iArr = this.f9788a;
        Object[] objArr = this.f9789b;
        int i3 = this.f9790c;
        int i6 = 1;
        int i7 = 0;
        int iHashCode = 0;
        while (i7 < i3) {
            Object obj = objArr[i6];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i7];
            i7++;
            i6 += 2;
        }
        return iHashCode;
    }

    public final Object i(int i3) {
        Object[] objArr = this.f9789b;
        int i6 = i3 << 1;
        Object obj = objArr[i6 + 1];
        int i7 = this.f9790c;
        int i8 = 0;
        if (i7 <= 1) {
            c(this.f9788a, objArr, i7);
            this.f9788a = d.f9758a;
            this.f9789b = d.f9760c;
        } else {
            int i9 = i7 - 1;
            int[] iArr = this.f9788a;
            if (iArr.length <= 8 || i7 >= iArr.length / 3) {
                if (i3 < i9) {
                    int i10 = i3 + 1;
                    int i11 = i9 - i3;
                    System.arraycopy(iArr, i10, iArr, i3, i11);
                    Object[] objArr2 = this.f9789b;
                    System.arraycopy(objArr2, i10 << 1, objArr2, i6, i11 << 1);
                }
                Object[] objArr3 = this.f9789b;
                int i12 = i9 << 1;
                objArr3[i12] = null;
                objArr3[i12 + 1] = null;
            } else {
                a(i7 > 8 ? i7 + (i7 >> 1) : 8);
                if (i7 != this.f9790c) {
                    throw new ConcurrentModificationException();
                }
                if (i3 > 0) {
                    System.arraycopy(iArr, 0, this.f9788a, 0, i3);
                    System.arraycopy(objArr, 0, this.f9789b, 0, i6);
                }
                if (i3 < i9) {
                    int i13 = i3 + 1;
                    int i14 = i9 - i3;
                    System.arraycopy(iArr, i13, this.f9788a, i3, i14);
                    System.arraycopy(objArr, i13 << 1, this.f9789b, i6, i14 << 1);
                }
            }
            i8 = i9;
        }
        if (i7 != this.f9790c) {
            throw new ConcurrentModificationException();
        }
        this.f9790c = i8;
        return obj;
    }

    public final boolean isEmpty() {
        return this.f9790c <= 0;
    }

    public final Object j(int i3) {
        return this.f9789b[(i3 << 1) + 1];
    }

    public final Object put(Object obj, Object obj2) {
        int i3;
        int iD;
        int i6 = this.f9790c;
        if (obj == null) {
            iD = f();
            i3 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i3 = iHashCode;
            iD = d(iHashCode, obj);
        }
        if (iD >= 0) {
            int i7 = (iD << 1) + 1;
            Object[] objArr = this.f9789b;
            Object obj3 = objArr[i7];
            objArr[i7] = obj2;
            return obj3;
        }
        int i8 = ~iD;
        int[] iArr = this.f9788a;
        if (i6 >= iArr.length) {
            int i9 = 8;
            if (i6 >= 8) {
                i9 = (i6 >> 1) + i6;
            } else if (i6 < 4) {
                i9 = 4;
            }
            Object[] objArr2 = this.f9789b;
            a(i9);
            if (i6 != this.f9790c) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f9788a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f9789b, 0, objArr2.length);
            }
            c(iArr, objArr2, i6);
        }
        if (i8 < i6) {
            int[] iArr3 = this.f9788a;
            int i10 = i8 + 1;
            System.arraycopy(iArr3, i8, iArr3, i10, i6 - i8);
            Object[] objArr3 = this.f9789b;
            System.arraycopy(objArr3, i8 << 1, objArr3, i10 << 1, (this.f9790c - i8) << 1);
        }
        int i11 = this.f9790c;
        if (i6 == i11) {
            int[] iArr4 = this.f9788a;
            if (i8 < iArr4.length) {
                iArr4[i8] = i3;
                Object[] objArr4 = this.f9789b;
                int i12 = i8 << 1;
                objArr4[i12] = obj;
                objArr4[i12 + 1] = obj2;
                this.f9790c = i11 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object orDefault = getOrDefault(obj, null);
        return orDefault == null ? put(obj, obj2) : orDefault;
    }

    public final Object remove(Object obj) {
        int iE = e(obj);
        if (iE >= 0) {
            return i(iE);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iE = e(obj);
        if (iE < 0) {
            return null;
        }
        int i3 = (iE << 1) + 1;
        Object[] objArr = this.f9789b;
        Object obj3 = objArr[i3];
        objArr[i3] = obj2;
        return obj3;
    }

    public final int size() {
        return this.f9790c;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f9790c * 28);
        sb.append('{');
        for (int i3 = 0; i3 < this.f9790c; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object objH = h(i3);
            if (objH != this) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objJ = j(i3);
            if (objJ != this) {
                sb.append(objJ);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final boolean remove(Object obj, Object obj2) {
        int iE = e(obj);
        if (iE < 0) {
            return false;
        }
        Object objJ = j(iE);
        if (obj2 != objJ && (obj2 == null || !obj2.equals(objJ))) {
            return false;
        }
        i(iE);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iE = e(obj);
        if (iE < 0) {
            return false;
        }
        Object objJ = j(iE);
        if (objJ != obj2 && (obj2 == null || !obj2.equals(objJ))) {
            return false;
        }
        int i3 = (iE << 1) + 1;
        Object[] objArr = this.f9789b;
        Object obj4 = objArr[i3];
        objArr[i3] = obj3;
        return true;
    }

    public k(int i3) {
        if (i3 == 0) {
            this.f9788a = d.f9758a;
            this.f9789b = d.f9760c;
        } else {
            a(i3);
        }
        this.f9790c = 0;
    }
}
