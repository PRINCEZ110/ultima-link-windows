package androidx.room;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.builders.ListBuilder;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends y {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(p pVar) {
        super(pVar);
        s5.d.e(pVar, "database");
    }

    public abstract void bind(i1.e eVar, Object obj);

    public final void insert(Object obj) {
        i1.e eVarAcquire = acquire();
        try {
            bind(eVarAcquire, obj);
            eVarAcquire.L();
        } finally {
            release(eVarAcquire);
        }
    }

    public final long insertAndReturnId(Object obj) {
        i1.e eVarAcquire = acquire();
        try {
            bind(eVarAcquire, obj);
            return eVarAcquire.L();
        } finally {
            release(eVarAcquire);
        }
    }

    public final long[] insertAndReturnIdsArray(Collection<Object> collection) {
        s5.d.e(collection, "entities");
        i1.e eVarAcquire = acquire();
        try {
            long[] jArr = new long[collection.size()];
            int i3 = 0;
            for (Object obj : collection) {
                int i6 = i3 + 1;
                if (i3 < 0) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                bind(eVarAcquire, obj);
                jArr[i3] = eVarAcquire.L();
                i3 = i6;
            }
            release(eVarAcquire);
            return jArr;
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(Collection<Object> collection) {
        s5.d.e(collection, "entities");
        i1.e eVarAcquire = acquire();
        Iterator<Object> it = collection.iterator();
        try {
            int size = collection.size();
            Long[] lArr = new Long[size];
            for (int i3 = 0; i3 < size; i3++) {
                bind(eVarAcquire, it.next());
                lArr[i3] = Long.valueOf(eVarAcquire.L());
            }
            release(eVarAcquire);
            return lArr;
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }

    public final List<Long> insertAndReturnIdsList(Object[] objArr) {
        s5.d.e(objArr, "entities");
        i1.e eVarAcquire = acquire();
        try {
            ListBuilder listBuilder = new ListBuilder();
            for (Object obj : objArr) {
                bind(eVarAcquire, obj);
                listBuilder.add(Long.valueOf(eVarAcquire.L()));
            }
            return listBuilder.h();
        } finally {
            release(eVarAcquire);
        }
    }

    public final void insert(Object[] objArr) {
        s5.d.e(objArr, "entities");
        i1.e eVarAcquire = acquire();
        try {
            for (Object obj : objArr) {
                bind(eVarAcquire, obj);
                eVarAcquire.L();
            }
            release(eVarAcquire);
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }

    public final long[] insertAndReturnIdsArray(Object[] objArr) {
        s5.d.e(objArr, "entities");
        i1.e eVarAcquire = acquire();
        try {
            long[] jArr = new long[objArr.length];
            int length = objArr.length;
            int i3 = 0;
            int i6 = 0;
            while (i3 < length) {
                int i7 = i6 + 1;
                bind(eVarAcquire, objArr[i3]);
                jArr[i6] = eVarAcquire.L();
                i3++;
                i6 = i7;
            }
            release(eVarAcquire);
            return jArr;
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(Object[] objArr) {
        s5.d.e(objArr, "entities");
        i1.e eVarAcquire = acquire();
        try {
            int length = objArr.length;
            Long[] lArr = new Long[length];
            int i3 = 0;
            int i6 = 0;
            while (i3 < length) {
                int i7 = i6 + 1;
                try {
                    bind(eVarAcquire, objArr[i6]);
                    lArr[i3] = Long.valueOf(eVarAcquire.L());
                    i3++;
                    i6 = i7;
                } catch (ArrayIndexOutOfBoundsException e7) {
                    throw new NoSuchElementException(e7.getMessage());
                }
            }
            release(eVarAcquire);
            return lArr;
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }

    public final List<Long> insertAndReturnIdsList(Collection<Object> collection) {
        s5.d.e(collection, "entities");
        i1.e eVarAcquire = acquire();
        try {
            ListBuilder listBuilder = new ListBuilder();
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                bind(eVarAcquire, it.next());
                listBuilder.add(Long.valueOf(eVarAcquire.L()));
            }
            return listBuilder.h();
        } finally {
            release(eVarAcquire);
        }
    }

    public final void insert(Iterable<Object> iterable) {
        s5.d.e(iterable, "entities");
        i1.e eVarAcquire = acquire();
        try {
            Iterator<Object> it = iterable.iterator();
            while (it.hasNext()) {
                bind(eVarAcquire, it.next());
                eVarAcquire.L();
            }
            release(eVarAcquire);
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }
}
