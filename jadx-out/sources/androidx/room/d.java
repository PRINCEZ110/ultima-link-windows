package androidx.room;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends y {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(p pVar) {
        super(pVar);
        s5.d.e(pVar, "database");
    }

    public abstract void bind(i1.e eVar, Object obj);

    public final int handle(Object obj) {
        i1.e eVarAcquire = acquire();
        try {
            bind(eVarAcquire, obj);
            return eVarAcquire.p();
        } finally {
            release(eVarAcquire);
        }
    }

    public final int handleMultiple(Iterable<Object> iterable) {
        s5.d.e(iterable, "entities");
        i1.e eVarAcquire = acquire();
        try {
            Iterator<Object> it = iterable.iterator();
            int iP = 0;
            while (it.hasNext()) {
                bind(eVarAcquire, it.next());
                iP += eVarAcquire.p();
            }
            release(eVarAcquire);
            return iP;
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }

    public final int handleMultiple(Object[] objArr) {
        s5.d.e(objArr, "entities");
        i1.e eVarAcquire = acquire();
        try {
            int iP = 0;
            for (Object obj : objArr) {
                bind(eVarAcquire, obj);
                iP += eVarAcquire.p();
            }
            release(eVarAcquire);
            return iP;
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }
}
