package p;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f9766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9770e;

    public f(int i3) {
        if (i3 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f9768c = i3;
        this.f9766a = new LinkedHashMap(0, 0.75f, true);
    }

    public final Object a(Object obj) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                Object obj2 = this.f9766a.get(obj);
                if (obj2 != null) {
                    this.f9769d++;
                    return obj2;
                }
                this.f9770e++;
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object b(Object obj, Object obj2) {
        Object objPut;
        if (obj == null || obj2 == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.f9767b++;
                objPut = this.f9766a.put(obj, obj2);
                if (objPut != null) {
                    this.f9767b--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int i3 = this.f9768c;
        while (true) {
            synchronized (this) {
                try {
                    if (this.f9767b < 0 || (this.f9766a.isEmpty() && this.f9767b != 0)) {
                        break;
                    }
                    if (this.f9767b > i3 && !this.f9766a.isEmpty()) {
                        Map.Entry entry = (Map.Entry) this.f9766a.entrySet().iterator().next();
                        Object key = entry.getKey();
                        entry.getValue();
                        this.f9766a.remove(key);
                        this.f9767b--;
                    }
                    return objPut;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
    }

    public final synchronized String toString() {
        int i3;
        int i6;
        int i7;
        try {
            i3 = this.f9769d;
            i6 = this.f9770e;
            int i8 = i3 + i6;
            i7 = i8 != 0 ? (i3 * 100) / i8 : 0;
            Locale locale = Locale.US;
        } catch (Throwable th) {
            throw th;
        }
        return "LruCache[maxSize=" + this.f9768c + ",hits=" + i3 + ",misses=" + i6 + ",hitRate=" + i7 + "%]";
    }
}
