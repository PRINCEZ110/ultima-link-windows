package androidx.room;

import android.database.sqlite.SQLiteException;
import android.util.Log;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import kotlin.collections.builders.SetBuilder;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String[] f2382o = {"UPDATE", "DELETE", "INSERT"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f2383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f2384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f2385c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f2387e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f2388g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile i1.e f2389h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g f2390i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a0.u f2391j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a3.l f2394n;
    public final AtomicBoolean f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final l.f f2392k = new l.f();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f2393l = new Object();
    public final Object m = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f2386d = new LinkedHashMap();

    public k(p pVar, HashMap map, HashMap map2, String... strArr) {
        String lowerCase;
        this.f2383a = pVar;
        this.f2384b = map;
        this.f2385c = map2;
        this.f2390i = new g(strArr.length);
        this.f2391j = new a0.u(pVar);
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i3 = 0; i3 < length; i3++) {
            String str = strArr[i3];
            Locale locale = Locale.US;
            s5.d.d(locale, "US");
            String lowerCase2 = str.toLowerCase(locale);
            s5.d.d(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            this.f2386d.put(lowerCase2, Integer.valueOf(i3));
            String str2 = (String) this.f2384b.get(strArr[i3]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                s5.d.d(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i3] = lowerCase2;
        }
        this.f2387e = strArr2;
        for (Map.Entry entry : this.f2384b.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            s5.d.d(locale2, "US");
            String lowerCase3 = str3.toLowerCase(locale2);
            s5.d.d(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
            if (this.f2386d.containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                s5.d.d(lowerCase4, "this as java.lang.String).toLowerCase(locale)");
                LinkedHashMap linkedHashMap = this.f2386d;
                s5.d.e(linkedHashMap, "<this>");
                Object obj = linkedHashMap.get(lowerCase3);
                if (obj == null && !linkedHashMap.containsKey(lowerCase3)) {
                    throw new NoSuchElementException("Key " + ((Object) lowerCase3) + " is missing in the map.");
                }
                linkedHashMap.put(lowerCase4, obj);
            }
        }
        this.f2394n = new a3.l(10, this);
    }

    public final boolean a() {
        if (!this.f2383a.isOpenInternal()) {
            return false;
        }
        if (!this.f2388g) {
            ((androidx.sqlite.db.framework.f) this.f2383a.getOpenHelper()).b();
        }
        if (this.f2388g) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    public final String[] b(String[] strArr) {
        SetBuilder setBuilder = new SetBuilder();
        for (String str : strArr) {
            Locale locale = Locale.US;
            s5.d.d(locale, "US");
            String lowerCase = str.toLowerCase(locale);
            s5.d.d(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            HashMap map = this.f2385c;
            if (map.containsKey(lowerCase)) {
                String lowerCase2 = str.toLowerCase(locale);
                s5.d.d(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                Object obj = map.get(lowerCase2);
                s5.d.b(obj);
                setBuilder.addAll((Collection) obj);
            } else {
                setBuilder.add(str);
            }
        }
        Object[] array = setBuilder.b().toArray(new String[0]);
        s5.d.c(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        return (String[]) array;
    }

    public final void c(i1.a aVar, int i3) {
        aVar.l("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i3 + ", 0)");
        String str = this.f2387e[i3];
        for (int i6 = 0; i6 < 3; i6++) {
            String str2 = f2382o[i6];
            String str3 = "CREATE TEMP TRIGGER IF NOT EXISTS " + u3.f.D(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i3 + " AND invalidated = 0; END";
            s5.d.d(str3, "StringBuilder().apply(builderAction).toString()");
            aVar.l(str3);
        }
    }

    public final void d(i1.a aVar) {
        s5.d.e(aVar, "database");
        if (aVar.w()) {
            return;
        }
        try {
            Lock closeLock$room_runtime_release = this.f2383a.getCloseLock$room_runtime_release();
            closeLock$room_runtime_release.lock();
            try {
                synchronized (this.f2393l) {
                    try {
                        int[] iArrB = this.f2390i.b();
                        if (iArrB != null) {
                            if (aVar.B()) {
                                aVar.F();
                            } else {
                                aVar.h();
                            }
                            try {
                                int length = iArrB.length;
                                int i3 = 0;
                                int i6 = 0;
                                while (i3 < length) {
                                    int i7 = iArrB[i3];
                                    int i8 = i6 + 1;
                                    if (i7 == 1) {
                                        c(aVar, i6);
                                    } else if (i7 == 2) {
                                        String str = this.f2387e[i6];
                                        String[] strArr = f2382o;
                                        for (int i9 = 0; i9 < 3; i9++) {
                                            String str2 = "DROP TRIGGER IF EXISTS " + u3.f.D(str, strArr[i9]);
                                            s5.d.d(str2, "StringBuilder().apply(builderAction).toString()");
                                            aVar.l(str2);
                                        }
                                    }
                                    i3++;
                                    i6 = i8;
                                }
                                aVar.E();
                                aVar.g();
                            } catch (Throwable th) {
                                aVar.g();
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                closeLock$room_runtime_release.unlock();
            } catch (Throwable th3) {
                closeLock$room_runtime_release.unlock();
                throw th3;
            }
        } catch (SQLiteException e7) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e7);
        } catch (IllegalStateException e8) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e8);
        }
    }
}
