package p;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f9782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f9783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f9784c;

    public j(int i3) {
        this.f9783b = new float[i3 * 2];
        this.f9784c = new int[i3];
    }

    public static boolean k(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            return set.size() == set2.size() && set.containsAll(set2);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static boolean o(Map map, Collection collection) {
        int size = map.size();
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
            }
        }
        return size != map.size();
    }

    public abstract void a();

    public abstract void b();

    public abstract Object c(int i3, int i6);

    public abstract Map d();

    public abstract int e();

    public abstract int f(Object obj);

    public abstract int g(Object obj);

    public abstract void h(Object obj, Object obj2);

    public abstract void i(int i3);

    public abstract Object j(int i3, Object obj);

    public abstract void l();

    public abstract void m(u4.c cVar);

    public abstract void n();

    public abstract void p();

    public Object[] q(int i3, Object[] objArr) {
        int iE = e();
        if (objArr.length < iE) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), iE);
        }
        for (int i6 = 0; i6 < iE; i6++) {
            objArr[i6] = c(i6, i3);
        }
        if (objArr.length > iE) {
            objArr[iE] = null;
        }
        return objArr;
    }

    public abstract void r();
}
