package kotlin.collections.builders;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import m2.a;
import m5.b;
import m5.d;
import m5.e;
import m5.f;
import t5.c;

/* JADX INFO: loaded from: classes.dex */
public final class MapBuilder<K, V> implements Map<K, V>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MapBuilder f8892a;
    private d entriesView;
    private int[] hashArray;
    private int hashShift;
    private boolean isReadOnly;
    private K[] keysArray;
    private e keysView;
    private int length;
    private int maxProbeDistance;
    private int[] presenceArray;
    private int size;
    private V[] valuesArray;
    private f valuesView;

    static {
        MapBuilder mapBuilder = new MapBuilder(0);
        mapBuilder.isReadOnly = true;
        f8892a = mapBuilder;
    }

    public MapBuilder() {
        this(8);
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.isReadOnly) {
            return new SerializedMap(this);
        }
        throw new NotSerializableException("The map cannot be serialized while it is being built.");
    }

    @Override // java.util.Map
    public final void clear() {
        int i3;
        h();
        int i6 = new c(0, this.length - 1, 1).f10357b;
        boolean z4 = i6 >= 0;
        int i7 = z4 ? 0 : i6;
        while (z4) {
            if (i7 != i6) {
                i3 = i7 + 1;
            } else {
                if (!z4) {
                    throw new NoSuchElementException();
                }
                i3 = i7;
                z4 = false;
            }
            int[] iArr = this.presenceArray;
            int i8 = iArr[i7];
            if (i8 >= 0) {
                this.hashArray[i8] = 0;
                iArr[i7] = -1;
            }
            i7 = i3;
        }
        a.O(this.keysArray, 0, this.length);
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            a.O(vArr, 0, this.length);
        }
        this.size = 0;
        this.length = 0;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return l(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return m(obj) >= 0;
    }

    public final int e(Object obj) {
        h();
        while (true) {
            int iN = n(obj);
            int i3 = this.maxProbeDistance * 2;
            int length = this.hashArray.length / 2;
            if (i3 > length) {
                i3 = length;
            }
            int i6 = 0;
            while (true) {
                int[] iArr = this.hashArray;
                int i7 = iArr[iN];
                if (i7 <= 0) {
                    int i8 = this.length;
                    Object[] objArr = (K[]) this.keysArray;
                    if (i8 >= objArr.length) {
                        k(1);
                        break;
                    }
                    int i9 = i8 + 1;
                    this.length = i9;
                    objArr[i8] = obj;
                    this.presenceArray[i8] = iN;
                    iArr[iN] = i9;
                    this.size++;
                    if (i6 > this.maxProbeDistance) {
                        this.maxProbeDistance = i6;
                    }
                    return i8;
                }
                if (s5.d.a(this.keysArray[i7 - 1], obj)) {
                    return -i7;
                }
                i6++;
                if (i6 > i3) {
                    p(this.hashArray.length * 2);
                    break;
                }
                iN = iN == 0 ? this.hashArray.length - 1 : iN - 1;
            }
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        d dVar = this.entriesView;
        if (dVar != null) {
            return dVar;
        }
        d dVar2 = new d(this);
        this.entriesView = dVar2;
        return dVar2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.size == map.size() && i(map.entrySet());
    }

    public final Object[] f() {
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            return vArr;
        }
        int length = this.keysArray.length;
        if (length < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        V[] vArr2 = (V[]) new Object[length];
        this.valuesArray = vArr2;
        return vArr2;
    }

    public final MapBuilder g() {
        h();
        this.isReadOnly = true;
        if (this.size > 0) {
            return this;
        }
        MapBuilder mapBuilder = f8892a;
        s5.d.c(mapBuilder, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return mapBuilder;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iL = l(obj);
        if (iL < 0) {
            return null;
        }
        V[] vArr = this.valuesArray;
        s5.d.b(vArr);
        return vArr[iL];
    }

    public final void h() {
        if (this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        b bVar = new b(this, 0);
        int i3 = 0;
        while (bVar.hasNext()) {
            int i6 = bVar.f9058b;
            MapBuilder mapBuilder = bVar.f9057a;
            if (i6 >= mapBuilder.length) {
                throw new NoSuchElementException();
            }
            int i7 = bVar.f9058b;
            bVar.f9058b = i7 + 1;
            bVar.f9059c = i7;
            Object obj = mapBuilder.keysArray[bVar.f9059c];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = mapBuilder.valuesArray;
            s5.d.b(objArr);
            Object obj2 = objArr[bVar.f9059c];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            bVar.a();
            i3 += iHashCode ^ iHashCode2;
        }
        return i3;
    }

    public final boolean i(Collection collection) {
        s5.d.e(collection, "m");
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!j((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.size == 0;
    }

    public final boolean j(Map.Entry entry) {
        s5.d.e(entry, "entry");
        int iL = l(entry.getKey());
        if (iL < 0) {
            return false;
        }
        V[] vArr = this.valuesArray;
        s5.d.b(vArr);
        return s5.d.a(vArr[iL], entry.getValue());
    }

    public final void k(int i3) {
        V[] vArr;
        K[] kArr = this.keysArray;
        int length = kArr.length;
        int i6 = this.length;
        int i7 = length - i6;
        int i8 = i6 - this.size;
        if (i7 < i3 && i7 + i8 >= i3 && i8 >= kArr.length / 4) {
            p(this.hashArray.length);
            return;
        }
        int i9 = i6 + i3;
        if (i9 < 0) {
            throw new OutOfMemoryError();
        }
        if (i9 > kArr.length) {
            int length2 = (kArr.length * 3) / 2;
            if (i9 <= length2) {
                i9 = length2;
            }
            K[] kArr2 = (K[]) Arrays.copyOf(kArr, i9);
            s5.d.d(kArr2, "copyOf(this, newSize)");
            this.keysArray = kArr2;
            V[] vArr2 = this.valuesArray;
            if (vArr2 != null) {
                vArr = (V[]) Arrays.copyOf(vArr2, i9);
                s5.d.d(vArr, "copyOf(this, newSize)");
            } else {
                vArr = null;
            }
            this.valuesArray = vArr;
            int[] iArrCopyOf = Arrays.copyOf(this.presenceArray, i9);
            s5.d.d(iArrCopyOf, "copyOf(this, newSize)");
            this.presenceArray = iArrCopyOf;
            if (i9 < 1) {
                i9 = 1;
            }
            int iHighestOneBit = Integer.highestOneBit(i9 * 3);
            if (iHighestOneBit > this.hashArray.length) {
                p(iHighestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final Set keySet() {
        e eVar = this.keysView;
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e(this);
        this.keysView = eVar2;
        return eVar2;
    }

    public final int l(Object obj) {
        int iN = n(obj);
        int i3 = this.maxProbeDistance;
        while (true) {
            int i6 = this.hashArray[iN];
            if (i6 == 0) {
                return -1;
            }
            if (i6 > 0) {
                int i7 = i6 - 1;
                if (s5.d.a(this.keysArray[i7], obj)) {
                    return i7;
                }
            }
            i3--;
            if (i3 < 0) {
                return -1;
            }
            iN = iN == 0 ? this.hashArray.length - 1 : iN - 1;
        }
    }

    public final int m(Object obj) {
        int i3 = this.length;
        while (true) {
            i3--;
            if (i3 < 0) {
                return -1;
            }
            if (this.presenceArray[i3] >= 0) {
                V[] vArr = this.valuesArray;
                s5.d.b(vArr);
                if (s5.d.a(vArr[i3], obj)) {
                    return i3;
                }
            }
        }
    }

    public final int n(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.hashShift;
    }

    public final boolean o() {
        return this.isReadOnly;
    }

    public final void p(int i3) {
        int[] iArr;
        int i6;
        int i7 = 0;
        if (this.length > this.size) {
            V[] vArr = this.valuesArray;
            int i8 = 0;
            int i9 = 0;
            while (true) {
                i6 = this.length;
                if (i8 >= i6) {
                    break;
                }
                if (this.presenceArray[i8] >= 0) {
                    K[] kArr = this.keysArray;
                    kArr[i9] = kArr[i8];
                    if (vArr != null) {
                        vArr[i9] = vArr[i8];
                    }
                    i9++;
                }
                i8++;
            }
            a.O(this.keysArray, i9, i6);
            if (vArr != null) {
                a.O(vArr, i9, this.length);
            }
            this.length = i9;
        }
        int[] iArr2 = this.hashArray;
        if (i3 != iArr2.length) {
            this.hashArray = new int[i3];
            this.hashShift = Integer.numberOfLeadingZeros(i3) + 1;
        } else {
            int length = iArr2.length;
            s5.d.e(iArr2, "<this>");
            Arrays.fill(iArr2, 0, length, 0);
        }
        while (i7 < this.length) {
            int i10 = i7 + 1;
            int iN = n(this.keysArray[i7]);
            int i11 = this.maxProbeDistance;
            while (true) {
                iArr = this.hashArray;
                if (iArr[iN] == 0) {
                    break;
                }
                i11--;
                if (i11 < 0) {
                    throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                }
                iN = iN == 0 ? iArr.length - 1 : iN - 1;
            }
            iArr[iN] = i10;
            this.presenceArray[i7] = iN;
            i7 = i10;
        }
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        h();
        int iE = e(obj);
        Object[] objArrF = f();
        if (iE >= 0) {
            objArrF[iE] = obj2;
            return null;
        }
        int i3 = (-iE) - 1;
        Object obj3 = objArrF[i3];
        objArrF[i3] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        s5.d.e(map, "from");
        h();
        Set<Map.Entry<K, V>> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        k(setEntrySet.size());
        for (Map.Entry<K, V> entry : setEntrySet) {
            int iE = e(entry.getKey());
            Object[] objArrF = f();
            if (iE >= 0) {
                objArrF[iE] = entry.getValue();
            } else {
                int i3 = (-iE) - 1;
                if (!s5.d.a(entry.getValue(), objArrF[i3])) {
                    objArrF[i3] = entry.getValue();
                }
            }
        }
    }

    public final boolean q(Map.Entry entry) {
        s5.d.e(entry, "entry");
        h();
        int iL = l(entry.getKey());
        if (iL < 0) {
            return false;
        }
        V[] vArr = this.valuesArray;
        s5.d.b(vArr);
        if (!s5.d.a(vArr[iL], entry.getValue())) {
            return false;
        }
        r(iL);
        return true;
    }

    public final void r(int i3) {
        K[] kArr = this.keysArray;
        s5.d.e(kArr, "<this>");
        kArr[i3] = null;
        int length = this.presenceArray[i3];
        int i6 = this.maxProbeDistance * 2;
        int length2 = this.hashArray.length / 2;
        if (i6 > length2) {
            i6 = length2;
        }
        int i7 = i6;
        int i8 = 0;
        int i9 = length;
        do {
            length = length == 0 ? this.hashArray.length - 1 : length - 1;
            i8++;
            if (i8 > this.maxProbeDistance) {
                this.hashArray[i9] = 0;
            } else {
                int[] iArr = this.hashArray;
                int i10 = iArr[length];
                if (i10 == 0) {
                    iArr[i9] = 0;
                } else {
                    if (i10 < 0) {
                        iArr[i9] = -1;
                    } else {
                        int i11 = i10 - 1;
                        int iN = n(this.keysArray[i11]) - length;
                        int[] iArr2 = this.hashArray;
                        if ((iN & (iArr2.length - 1)) >= i8) {
                            iArr2[i9] = i10;
                            this.presenceArray[i11] = i9;
                        }
                        i7--;
                    }
                    i9 = length;
                    i8 = 0;
                    i7--;
                }
            }
            this.presenceArray[i3] = -1;
            this.size--;
        } while (i7 >= 0);
        this.hashArray[i9] = -1;
        this.presenceArray[i3] = -1;
        this.size--;
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        h();
        int iL = l(obj);
        if (iL < 0) {
            iL = -1;
        } else {
            r(iL);
        }
        if (iL < 0) {
            return null;
        }
        V[] vArr = this.valuesArray;
        s5.d.b(vArr);
        V v6 = vArr[iL];
        vArr[iL] = null;
        return v6;
    }

    @Override // java.util.Map
    public final int size() {
        return this.size;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.size * 3) + 2);
        sb.append("{");
        int i3 = 0;
        b bVar = new b(this, 0);
        while (bVar.hasNext()) {
            if (i3 > 0) {
                sb.append(", ");
            }
            int i6 = bVar.f9058b;
            MapBuilder mapBuilder = bVar.f9057a;
            if (i6 >= mapBuilder.length) {
                throw new NoSuchElementException();
            }
            int i7 = bVar.f9058b;
            bVar.f9058b = i7 + 1;
            bVar.f9059c = i7;
            Object obj = mapBuilder.keysArray[bVar.f9059c];
            if (s5.d.a(obj, mapBuilder)) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = mapBuilder.valuesArray;
            s5.d.b(objArr);
            Object obj2 = objArr[bVar.f9059c];
            if (s5.d.a(obj2, mapBuilder)) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            bVar.a();
            i3++;
        }
        sb.append("}");
        String string = sb.toString();
        s5.d.d(string, "sb.toString()");
        return string;
    }

    @Override // java.util.Map
    public final Collection values() {
        f fVar = this.valuesView;
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f(this);
        this.valuesView = fVar2;
        return fVar2;
    }

    public MapBuilder(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        K[] kArr = (K[]) new Object[i3];
        int[] iArr = new int[i3];
        int iHighestOneBit = Integer.highestOneBit((i3 < 1 ? 1 : i3) * 3);
        this.keysArray = kArr;
        this.valuesArray = null;
        this.presenceArray = iArr;
        this.hashArray = new int[iHighestOneBit];
        this.maxProbeDistance = 2;
        this.length = 0;
        this.hashShift = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }
}
