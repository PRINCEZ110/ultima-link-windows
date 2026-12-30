package androidx.room;

import android.app.Activity;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes.dex */
public final class s implements g5.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Serializable f2415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f2416e;

    public s(c cVar, q qVar, String str, String str2) {
        s5.d.e(cVar, "configuration");
        this.f2412a = qVar.version;
        this.f2413b = cVar;
        this.f2414c = qVar;
        this.f2415d = str;
        this.f2416e = str2;
    }

    public static void a(String str) {
        if (str.equalsIgnoreCase(":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i3 = 0;
        boolean z4 = false;
        while (i3 <= length) {
            char cCharAt = str.charAt(!z4 ? i3 : length);
            boolean z6 = cCharAt < ' ' || cCharAt == ' ';
            if (z4) {
                if (!z6) {
                    break;
                } else {
                    length--;
                }
            } else if (z6) {
                i3++;
            } else {
                z4 = true;
            }
        }
        if (str.subSequence(i3, length + 1).toString().length() == 0) {
            return;
        }
        Log.w("SupportSQLite", "deleting the database file: ".concat(str));
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception e7) {
            Log.w("SupportSQLite", "delete failed: ", e7);
        }
    }

    public void b(i1.a aVar) throws IOException {
        q qVar = (q) this.f2414c;
        androidx.sqlite.db.framework.b bVar = (androidx.sqlite.db.framework.b) aVar;
        Cursor cursorM = bVar.M("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z4 = false;
            if (cursorM.moveToFirst() && cursorM.getInt(0) == 0) {
                z4 = true;
            }
            cursorM.close();
            qVar.createAllTables(aVar);
            if (!z4) {
                r rVarOnValidateSchema = qVar.onValidateSchema(aVar);
                if (!rVarOnValidateSchema.f2410a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + rVarOnValidateSchema.f2411b);
                }
            }
            e(bVar);
            qVar.onCreate(aVar);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                m2.a.g(cursorM, th);
                throw th2;
            }
        }
    }

    public void c(i1.a aVar) throws IOException {
        q qVar = (q) this.f2414c;
        String str = (String) this.f2415d;
        androidx.sqlite.db.framework.b bVar = (androidx.sqlite.db.framework.b) aVar;
        Cursor cursorM = bVar.M("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z4 = cursorM.moveToFirst() && cursorM.getInt(0) != 0;
            cursorM.close();
            if (z4) {
                Cursor cursorK = bVar.k(new a0.u("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
                try {
                    String string = cursorK.moveToFirst() ? cursorK.getString(0) : null;
                    cursorK.close();
                    if (!str.equals(string) && !((String) this.f2416e).equals(string)) {
                        throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + str + ", found: " + string);
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        m2.a.g(cursorK, th);
                        throw th2;
                    }
                }
            } else {
                r rVarOnValidateSchema = qVar.onValidateSchema(aVar);
                if (!rVarOnValidateSchema.f2410a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + rVarOnValidateSchema.f2411b);
                }
                qVar.onPostMigrate(aVar);
                e(bVar);
            }
            qVar.onOpen(aVar);
            this.f2413b = null;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                m2.a.g(cursorM, th3);
                throw th4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    /* JADX WARN: Code duplicated, block: B:19:0x003a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[LOOP:0: B:12:0x0022->B:68:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0059 A[SYNTHETIC] */
    public void d(androidx.sqlite.db.framework.b bVar, int i3, int i6) {
        Set set;
        Iterable iterable;
        TreeMap treeMap;
        Set setKeySet;
        Iterator it;
        boolean z4;
        Integer num;
        int i7;
        int iIntValue;
        int iIntValue2;
        q qVar = (q) this.f2414c;
        c cVar = (c) this.f2413b;
        if (cVar != null) {
            a2.b bVar2 = cVar.f2361d;
            bVar2.getClass();
            if (i3 == i6) {
                iterable = EmptyList.f8888a;
            } else {
                boolean z6 = i6 > i3;
                ArrayList arrayList = new ArrayList();
                int iIntValue3 = i3;
                while (true) {
                    if (z6) {
                        if (iIntValue3 < i6) {
                            treeMap = (TreeMap) ((LinkedHashMap) bVar2.f65b).get(Integer.valueOf(iIntValue3));
                            if (treeMap != null) {
                                if (z6) {
                                    setKeySet = treeMap.descendingKeySet();
                                } else {
                                    setKeySet = treeMap.keySet();
                                }
                                it = setKeySet.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        z4 = false;
                                        break;
                                    }
                                    num = (Integer) it.next();
                                    if (!z6) {
                                        s5.d.d(num, "targetVersion");
                                        iIntValue2 = num.intValue();
                                        if (i6 <= iIntValue2 && iIntValue2 < iIntValue3) {
                                            Object obj = treeMap.get(num);
                                            s5.d.b(obj);
                                            arrayList.add(obj);
                                            iIntValue3 = num.intValue();
                                            z4 = true;
                                            break;
                                            break;
                                        }
                                    } else {
                                        i7 = iIntValue3 + 1;
                                        s5.d.d(num, "targetVersion");
                                        iIntValue = num.intValue();
                                        if (i7 <= iIntValue && iIntValue <= i6) {
                                            Object obj2 = treeMap.get(num);
                                            s5.d.b(obj2);
                                            arrayList.add(obj2);
                                            iIntValue3 = num.intValue();
                                            z4 = true;
                                            break;
                                        }
                                    }
                                }
                                if (!z4) {
                                }
                            }
                            iterable = null;
                        } else {
                            iterable = arrayList;
                        }
                    } else if (iIntValue3 > i6) {
                        treeMap = (TreeMap) ((LinkedHashMap) bVar2.f65b).get(Integer.valueOf(iIntValue3));
                        if (treeMap != null) {
                            if (z6) {
                                setKeySet = treeMap.descendingKeySet();
                            } else {
                                setKeySet = treeMap.keySet();
                            }
                            it = setKeySet.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    z4 = false;
                                    break;
                                    break;
                                }
                                num = (Integer) it.next();
                                if (!z6) {
                                    i7 = iIntValue3 + 1;
                                    s5.d.d(num, "targetVersion");
                                    iIntValue = num.intValue();
                                    if (i7 <= iIntValue) {
                                        continue;
                                    }
                                } else {
                                    s5.d.d(num, "targetVersion");
                                    iIntValue2 = num.intValue();
                                    if (i6 <= iIntValue2) {
                                        continue;
                                    }
                                }
                            }
                            if (!z4) {
                            }
                        }
                        iterable = null;
                    } else {
                        iterable = arrayList;
                    }
                }
            }
            if (iterable != null) {
                qVar.onPreMigrate(bVar);
                Iterator it2 = iterable.iterator();
                if (it2.hasNext()) {
                    throw a3.n.d(it2);
                }
                r rVarOnValidateSchema = qVar.onValidateSchema(bVar);
                if (rVarOnValidateSchema.f2410a) {
                    qVar.onPostMigrate(bVar);
                    e(bVar);
                    return;
                } else {
                    throw new IllegalStateException("Migration didn't properly handle: " + rVarOnValidateSchema.f2411b);
                }
            }
        }
        c cVar2 = (c) this.f2413b;
        if (cVar2 != null && (!cVar2.f2366j || ((set = cVar2.f2367k) != null && set.contains(Integer.valueOf(i3))))) {
            qVar.dropAllTables(bVar);
            qVar.createAllTables(bVar);
            return;
        }
        throw new IllegalStateException("A migration from " + i3 + " to " + i6 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
    }

    public void e(androidx.sqlite.db.framework.b bVar) {
        bVar.l("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        bVar.l("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + ((String) this.f2415d) + "')");
    }

    @Override // g5.g
    public void onDenied(List list, boolean z4) {
        ArrayList arrayList = (ArrayList) this.f2415d;
        g5.t tVar = (g5.t) this.f2416e;
        if (tVar.isAdded()) {
            int[] iArr = new int[arrayList.size()];
            Arrays.fill(iArr, -1);
            tVar.onRequestPermissionsResult(this.f2412a, (String[]) arrayList.toArray(new String[0]), iArr);
        }
    }

    @Override // g5.g
    public void onGranted(List list, boolean z4) {
        if (z4 && ((g5.t) this.f2416e).isAdded()) {
            long j2 = g5.h.i() ? 150L : 0L;
            final Activity activity = (Activity) this.f2413b;
            final ArrayList arrayList = (ArrayList) this.f2414c;
            final ArrayList arrayList2 = (ArrayList) this.f2415d;
            final int i3 = this.f2412a;
            g5.u.f8531a.postDelayed(new Runnable() { // from class: g5.r
                @Override // java.lang.Runnable
                public final void run() {
                    y4.f fVar = new y4.f(17);
                    androidx.room.s sVar = this.f8516a;
                    ArrayList arrayList3 = arrayList2;
                    int i6 = i3;
                    ArrayList arrayList4 = arrayList;
                    t.a(activity, arrayList4, fVar, new s(sVar, arrayList3, i6, arrayList4));
                }
            }, j2);
        }
    }

    public s(g5.t tVar, Activity activity, ArrayList arrayList, ArrayList arrayList2, int i3) {
        this.f2416e = tVar;
        this.f2413b = activity;
        this.f2414c = arrayList;
        this.f2415d = arrayList2;
        this.f2412a = i3;
    }
}
