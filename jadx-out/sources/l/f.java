package l;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class f implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f8905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f8906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakHashMap f8907c = new WeakHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8908d = 0;

    public c a(Object obj) {
        c cVar = this.f8905a;
        while (cVar != null && !cVar.f8898a.equals(obj)) {
            cVar = cVar.f8900c;
        }
        return cVar;
    }

    public Object b(Object obj) {
        c cVarA = a(obj);
        if (cVarA == null) {
            return null;
        }
        this.f8908d--;
        WeakHashMap weakHashMap = this.f8907c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((e) it.next()).a(cVarA);
            }
        }
        c cVar = cVarA.f8901d;
        if (cVar != null) {
            cVar.f8900c = cVarA.f8900c;
        } else {
            this.f8905a = cVarA.f8900c;
        }
        c cVar2 = cVarA.f8900c;
        if (cVar2 != null) {
            cVar2.f8901d = cVar;
        } else {
            this.f8906b = cVar;
        }
        cVarA.f8900c = null;
        cVarA.f8901d = null;
        return cVarA.f8899b;
    }

    public final boolean equals(Object obj) {
        b bVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f8908d != fVar.f8908d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = fVar.iterator();
        while (true) {
            bVar = (b) it;
            if (!bVar.hasNext()) {
                break;
            }
            b bVar2 = (b) it2;
            if (!bVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) bVar.next();
            Object next = bVar2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (bVar.hasNext() || ((b) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) bVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        b bVar = new b(this.f8905a, this.f8906b, 0);
        this.f8907c.put(bVar, Boolean.FALSE);
        return bVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) bVar.next()).toString());
            if (bVar.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
