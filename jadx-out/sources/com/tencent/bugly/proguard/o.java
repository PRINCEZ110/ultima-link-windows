package com.tencent.bugly.proguard;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.umeng.analytics.pro.bg;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static o f6773a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static p f6774b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f6775c = false;

    private o(Context context, List<com.tencent.bugly.a> list) {
        f6774b = new p(context, list);
    }

    private boolean b(q qVar) {
        ContentValues contentValuesD;
        if (qVar == null) {
            return false;
        }
        try {
            SQLiteDatabase writableDatabase = f6774b.getWritableDatabase();
            if (writableDatabase != null && (contentValuesD = d(qVar)) != null) {
                long jReplace = writableDatabase.replace("t_pf", bg.f7146d, contentValuesD);
                if (jReplace >= 0) {
                    w.c("insert %s success!", "t_pf");
                    qVar.f6795a = jReplace;
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            if (!w.a(th)) {
                th.printStackTrace();
            }
            return false;
        }
    }

    private static ContentValues c(q qVar) {
        if (qVar == null) {
            return null;
        }
        try {
            ContentValues contentValues = new ContentValues();
            long j2 = qVar.f6795a;
            if (j2 > 0) {
                contentValues.put(bg.f7146d, Long.valueOf(j2));
            }
            contentValues.put(bg.f7147e, Integer.valueOf(qVar.f6796b));
            contentValues.put("_pc", qVar.f6797c);
            contentValues.put("_th", qVar.f6798d);
            contentValues.put("_tm", Long.valueOf(qVar.f6799e));
            byte[] bArr = qVar.f6800g;
            if (bArr != null) {
                contentValues.put("_dt", bArr);
            }
            return contentValues;
        } catch (Throwable th) {
            if (!w.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    private static ContentValues d(q qVar) {
        String str;
        if (qVar != null && (str = qVar.f) != null && str.trim().length() > 0) {
            try {
                ContentValues contentValues = new ContentValues();
                long j2 = qVar.f6795a;
                if (j2 > 0) {
                    contentValues.put(bg.f7146d, Long.valueOf(j2));
                }
                contentValues.put(bg.f7147e, qVar.f);
                contentValues.put("_tm", Long.valueOf(qVar.f6799e));
                byte[] bArr = qVar.f6800g;
                if (bArr != null) {
                    contentValues.put("_dt", bArr);
                }
                return contentValues;
            } catch (Throwable th) {
                if (!w.a(th)) {
                    th.printStackTrace();
                }
            }
        }
        return null;
    }

    public static synchronized o a(Context context, List<com.tencent.bugly.a> list) {
        try {
            if (f6773a == null) {
                f6773a = new o(context, list);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f6773a;
    }

    public class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f6776a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private n f6777b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f6778c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ContentValues f6779d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f6780e;
        private String[] f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f6781g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String[] f6782h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f6783i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f6784j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f6785k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private String f6786l;
        private String m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private String[] f6787n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f6788o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private String f6789p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private byte[] f6790q;

        public a(int i3, n nVar) {
            this.f6776a = i3;
            this.f6777b = nVar;
        }

        public final void a(boolean z4, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
            this.f6780e = z4;
            this.f6778c = str;
            this.f = strArr;
            this.f6781g = str2;
            this.f6782h = strArr2;
            this.f6783i = str3;
            this.f6784j = str4;
            this.f6785k = str5;
            this.f6786l = str6;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            switch (this.f6776a) {
                case 1:
                    o.this.a(this.f6778c, this.f6779d, this.f6777b);
                    break;
                case 2:
                    o.this.a(this.f6778c, this.m, this.f6787n, this.f6777b);
                    break;
                case 3:
                    o.this.a(this.f6780e, this.f6778c, this.f, this.f6781g, this.f6782h, this.f6783i, this.f6784j, this.f6785k, this.f6786l, this.f6777b);
                    break;
                case 4:
                    o.this.a(this.f6788o, this.f6789p, this.f6790q, this.f6777b);
                    break;
                case 5:
                    o.this.a(this.f6788o, this.f6777b);
                    break;
                case 6:
                    o.a(this.f6788o, this.f6789p, this.f6777b);
                    break;
            }
        }

        public final void a(int i3, String str, byte[] bArr) {
            this.f6788o = i3;
            this.f6789p = str;
            this.f6790q = bArr;
        }
    }

    public static synchronized o a() {
        return f6773a;
    }

    public static void b(int i3) {
        String str;
        SQLiteDatabase writableDatabase = f6774b.getWritableDatabase();
        if (writableDatabase != null) {
            if (i3 >= 0) {
                try {
                    str = "_tp = " + i3;
                } catch (Throwable th) {
                    if (w.a(th)) {
                        return;
                    }
                    th.printStackTrace();
                    return;
                }
            } else {
                str = null;
            }
            w.c("deleted %s data %d", "t_lr", Integer.valueOf(writableDatabase.delete("t_lr", str, null)));
        }
    }

    public final long a(String str, ContentValues contentValues, n nVar, boolean z4) {
        return a(str, contentValues, (n) null);
    }

    public final Cursor a(String str, String[] strArr, String str2, String[] strArr2, n nVar, boolean z4) {
        return a(false, str, strArr, str2, null, null, null, null, null, null);
    }

    private List<q> c(int i3) {
        Throwable th;
        Cursor cursorQuery;
        try {
            SQLiteDatabase writableDatabase = f6774b.getWritableDatabase();
            if (writableDatabase != null) {
                String str = "_id = " + i3;
                cursorQuery = writableDatabase.query("t_pf", null, str, null, null, null, null);
                if (cursorQuery == null) {
                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                    return null;
                }
                try {
                    StringBuilder sb = new StringBuilder();
                    ArrayList arrayList = new ArrayList();
                    while (cursorQuery.moveToNext()) {
                        q qVarB = b(cursorQuery);
                        if (qVarB != null) {
                            arrayList.add(qVarB);
                        } else {
                            try {
                                String string = cursorQuery.getString(cursorQuery.getColumnIndex(bg.f7147e));
                                sb.append(" or _tp");
                                sb.append(" = ");
                                sb.append(string);
                            } catch (Throwable unused) {
                                w.d("unknown id!", new Object[0]);
                            }
                        }
                    }
                    if (sb.length() > 0) {
                        sb.append(" and _id");
                        sb.append(" = ");
                        sb.append(i3);
                        w.d("deleted %s illegle data %d", "t_pf", Integer.valueOf(writableDatabase.delete("t_pf", str.substring(4), null)));
                    }
                    if (!cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                    return arrayList;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        if (!w.a(th)) {
                            th.printStackTrace();
                        }
                        return null;
                    } finally {
                        if (cursorQuery != null && !cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            cursorQuery = null;
        }
        return null;
    }

    public final int a(String str, String str2, String[] strArr, n nVar, boolean z4) {
        return a(str, str2, (String[]) null, (n) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized long a(String str, ContentValues contentValues, n nVar) {
        long j2;
        j2 = 0;
        try {
            SQLiteDatabase writableDatabase = f6774b.getWritableDatabase();
            if (writableDatabase != null && contentValues != null) {
                long jReplace = writableDatabase.replace(str, bg.f7146d, contentValues);
                if (jReplace >= 0) {
                    w.c("[db] insert %s success", str);
                } else {
                    w.d("[db] replace %s error", str);
                }
                j2 = jReplace;
            }
        } catch (Throwable th) {
            try {
                if (!w.a(th)) {
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return j2;
    }

    private static q b(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            q qVar = new q();
            qVar.f6795a = cursor.getLong(cursor.getColumnIndex(bg.f7146d));
            qVar.f6799e = cursor.getLong(cursor.getColumnIndex("_tm"));
            qVar.f = cursor.getString(cursor.getColumnIndex(bg.f7147e));
            qVar.f6800g = cursor.getBlob(cursor.getColumnIndex("_dt"));
            return qVar;
        } catch (Throwable th) {
            if (!w.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized Cursor a(boolean z4, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6, n nVar) {
        Cursor cursorQuery;
        cursorQuery = null;
        try {
            SQLiteDatabase writableDatabase = f6774b.getWritableDatabase();
            if (writableDatabase != null) {
                cursorQuery = writableDatabase.query(z4, str, strArr, str2, strArr2, str3, str4, str5, str6);
            }
        } catch (Throwable th) {
            if (!w.a(th)) {
                th.printStackTrace();
            }
        }
        return cursorQuery;
    }

    public final int b() {
        com.tencent.bugly.crashreport.common.info.a.a().getClass();
        return a("t_crd", "_fl = 0 or _sv <> '2.2.0'", (String[]) null, (n) null);
    }

    private static ContentValues b(l lVar) {
        if (lVar == null) {
            return null;
        }
        try {
            ContentValues contentValues = new ContentValues();
            if (lVar.f6765a > 0 && !TextUtils.isEmpty(lVar.f6766b)) {
                contentValues.put(bg.f7146d, Long.valueOf(lVar.f6765a));
                contentValues.put("_pc", lVar.f6766b);
                contentValues.put("_tm", Long.valueOf(lVar.f6767c));
                contentValues.put("_fl", Integer.valueOf(lVar.f6768d));
                contentValues.put("_av", lVar.f);
                contentValues.put("_sv", lVar.f6769e);
                contentValues.put("_uid", Long.valueOf(lVar.f6770g));
                return contentValues;
            }
            return null;
        } catch (Throwable th) {
            if (!w.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized int a(String str, String str2, String[] strArr, n nVar) {
        int iDelete;
        iDelete = 0;
        try {
            SQLiteDatabase writableDatabase = f6774b.getWritableDatabase();
            if (writableDatabase != null) {
                iDelete = writableDatabase.delete(str, str2, strArr);
            }
        } catch (Throwable th) {
            try {
                if (!w.a(th)) {
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iDelete;
    }

    public final boolean a(int i3, String str, byte[] bArr, n nVar, boolean z4) {
        if (!z4) {
            a aVar = new a(4, null);
            aVar.a(i3, str, bArr);
            v.a().b(aVar);
            return true;
        }
        return a(i3, str, bArr, (n) null);
    }

    public final Map<String, byte[]> a(int i3, n nVar, boolean z4) {
        return a(i3, (n) null);
    }

    public final boolean a(int i3, String str, n nVar, boolean z4) {
        return a(555, str, (n) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(int i3, String str, byte[] bArr, n nVar) {
        try {
            q qVar = new q();
            qVar.f6795a = i3;
            qVar.f = str;
            qVar.f6799e = System.currentTimeMillis();
            qVar.f6800g = bArr;
            return b(qVar);
        } catch (Throwable th) {
            if (w.a(th)) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    private static l c(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            l lVar = new l();
            lVar.f6765a = cursor.getLong(cursor.getColumnIndex(bg.f7146d));
            lVar.f6766b = cursor.getString(cursor.getColumnIndex("_pc"));
            lVar.f6769e = cursor.getString(cursor.getColumnIndex("_sv"));
            lVar.f = cursor.getString(cursor.getColumnIndex("_av"));
            lVar.f6767c = cursor.getLong(cursor.getColumnIndex("_tm"));
            lVar.f6768d = cursor.getInt(cursor.getColumnIndex("_fl"));
            lVar.f6770g = cursor.getLong(cursor.getColumnIndex("_uid"));
            return lVar;
        } catch (Throwable th) {
            if (!w.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, byte[]> a(int i3, n nVar) {
        HashMap map = null;
        try {
            List<q> listC = c(i3);
            HashMap map2 = new HashMap();
            try {
                for (q qVar : listC) {
                    byte[] bArr = qVar.f6800g;
                    if (bArr != null) {
                        map2.put(qVar.f, bArr);
                    }
                }
                return map2;
            } catch (Throwable th) {
                th = th;
                map = map2;
                if (!w.a(th)) {
                    th.printStackTrace();
                }
                return map;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean a(q qVar) {
        ContentValues contentValuesC;
        if (qVar == null) {
            return false;
        }
        try {
            SQLiteDatabase writableDatabase = f6774b.getWritableDatabase();
            if (writableDatabase != null && (contentValuesC = c(qVar)) != null) {
                long jReplace = writableDatabase.replace("t_lr", bg.f7146d, contentValuesC);
                if (jReplace >= 0) {
                    w.c("insert %s success!", "t_lr");
                    qVar.f6795a = jReplace;
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            if (!w.a(th)) {
                th.printStackTrace();
            }
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ab A[Catch: all -> 0x00af, TRY_LEAVE, TryCatch #3 {all -> 0x00af, blocks: (B:35:0x00a5, B:37:0x00ab), top: B:57:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b4 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ba A[DONT_GENERATE] */
    public final List<q> a(int i3) {
        String str;
        Throwable th;
        Cursor cursor;
        SQLiteDatabase writableDatabase = f6774b.getWritableDatabase();
        if (writableDatabase != null) {
            if (i3 >= 0) {
                try {
                    str = "_tp = " + i3;
                } catch (Throwable th2) {
                    th = th2;
                    cursor = null;
                    try {
                        if (!w.a(th)) {
                            th.printStackTrace();
                        }
                        return null;
                    } finally {
                        if (cursor != null && !cursor.isClosed()) {
                            cursor.close();
                        }
                    }
                }
            } else {
                str = null;
            }
            Cursor cursorQuery = writableDatabase.query("t_lr", null, str, null, null, null, null);
            if (cursorQuery == null) {
                if (cursorQuery != null && !cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
                return null;
            }
            try {
                StringBuilder sb = new StringBuilder();
                ArrayList arrayList = new ArrayList();
                while (cursorQuery.moveToNext()) {
                    q qVarA = a(cursorQuery);
                    if (qVarA != null) {
                        arrayList.add(qVarA);
                    } else {
                        try {
                            long j2 = cursorQuery.getLong(cursorQuery.getColumnIndex(bg.f7146d));
                            sb.append(" or _id");
                            sb.append(" = ");
                            sb.append(j2);
                        } catch (Throwable unused) {
                            w.d("unknown id!", new Object[0]);
                        }
                    }
                }
                String string = sb.toString();
                if (string.length() > 0) {
                    w.d("deleted %s illegle data %d", "t_lr", Integer.valueOf(writableDatabase.delete("t_lr", string.substring(4), null)));
                }
                if (!cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
                return arrayList;
            } catch (Throwable th3) {
                cursor = cursorQuery;
                th = th3;
                if (!w.a(th)) {
                    th.printStackTrace();
                }
                return null;
            }
        }
        return null;
    }

    public static void a(List<q> list) {
        SQLiteDatabase writableDatabase;
        if (list == null || list.size() == 0 || (writableDatabase = f6774b.getWritableDatabase()) == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (q qVar : list) {
            sb.append(" or _id = ");
            sb.append(qVar.f6795a);
        }
        String string = sb.toString();
        if (string.length() > 0) {
            string = string.substring(4);
        }
        sb.setLength(0);
        try {
            w.c("deleted %s data %d", "t_lr", Integer.valueOf(writableDatabase.delete("t_lr", string, null)));
        } catch (Throwable th) {
            if (w.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    private static q a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            q qVar = new q();
            qVar.f6795a = cursor.getLong(cursor.getColumnIndex(bg.f7146d));
            qVar.f6796b = cursor.getInt(cursor.getColumnIndex(bg.f7147e));
            qVar.f6797c = cursor.getString(cursor.getColumnIndex("_pc"));
            qVar.f6798d = cursor.getString(cursor.getColumnIndex("_th"));
            qVar.f6799e = cursor.getLong(cursor.getColumnIndex("_tm"));
            qVar.f6800g = cursor.getBlob(cursor.getColumnIndex("_dt"));
            return qVar;
        } catch (Throwable th) {
            if (!w.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    public static boolean a(int i3, String str, n nVar) {
        String str2;
        try {
            SQLiteDatabase writableDatabase = f6774b.getWritableDatabase();
            if (writableDatabase == null) {
                return false;
            }
            if (str != null && str.trim().length() > 0) {
                str2 = "_id = " + i3 + " and _tp = \"" + str + "\"";
            } else {
                str2 = "_id = " + i3;
            }
            int iDelete = writableDatabase.delete("t_pf", str2, null);
            w.c("deleted %s data %d", "t_pf", Integer.valueOf(iDelete));
            return iDelete > 0;
        } catch (Throwable th) {
            if (!w.a(th)) {
                th.printStackTrace();
            }
            return false;
        }
    }

    public final boolean a(l lVar) {
        ContentValues contentValuesB;
        if (lVar == null) {
            return false;
        }
        try {
            SQLiteDatabase writableDatabase = f6774b.getWritableDatabase();
            if (writableDatabase != null && (contentValuesB = b(lVar)) != null) {
                long jReplace = writableDatabase.replace("t_crd", bg.f7146d, contentValuesB);
                if (jReplace >= 0) {
                    w.c("insert %s success!", "t_crd");
                    lVar.f6765a = jReplace;
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            if (!w.a(th)) {
                th.printStackTrace();
            }
            return false;
        }
    }

    public final List<l> a(int i3, String str, long j2, String str2) {
        Cursor cursorQuery;
        String str3;
        SQLiteDatabase writableDatabase = f6774b.getWritableDatabase();
        if (writableDatabase != null) {
            try {
                StringBuilder sb = new StringBuilder("_id = ");
                sb.append(i3);
                sb.append(" and _pc = '");
                sb.append(str);
                sb.append("' and _fl > 0 and _sv = '");
                sb.append(str2);
                sb.append("' ");
                if (j2 != 0) {
                    str3 = " and _tm > " + j2;
                } else {
                    str3 = "";
                }
                sb.append(str3);
                cursorQuery = writableDatabase.query("t_crd", null, sb.toString(), null, null, null, "_tm ASC");
                if (cursorQuery == null) {
                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                    return null;
                }
                try {
                    ArrayList arrayList = new ArrayList();
                    while (cursorQuery.moveToNext()) {
                        l lVarC = c(cursorQuery);
                        if (lVarC != null) {
                            arrayList.add(lVarC);
                        }
                    }
                    if (!cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                    return arrayList;
                } catch (Throwable th) {
                    th = th;
                    try {
                        if (!w.a(th)) {
                            th.printStackTrace();
                        }
                        return null;
                    } finally {
                        if (cursorQuery != null && !cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                cursorQuery = null;
            }
        }
        return null;
    }

    public final l a(int i3, String str) {
        Throwable th;
        Cursor cursorQuery;
        SQLiteDatabase writableDatabase = f6774b.getWritableDatabase();
        if (writableDatabase != null) {
            try {
                cursorQuery = writableDatabase.query("t_crd", null, "_id = " + i3 + " and _pc = '" + str + "' and _fl > 0", null, null, null, "_tm DESC");
                if (cursorQuery == null) {
                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                    return null;
                }
                try {
                    l lVarC = cursorQuery.moveToFirst() ? c(cursorQuery) : null;
                    if (!cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                    return lVarC;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        if (!w.a(th)) {
                            th.printStackTrace();
                        }
                        return null;
                    } finally {
                        if (cursorQuery != null && !cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                cursorQuery = null;
            }
        }
        return null;
    }

    public final int a(int i3, String str, long j2) {
        String str2;
        StringBuilder sb = new StringBuilder("_id = ");
        sb.append(i3);
        sb.append(" and _pc = '");
        sb.append(str);
        sb.append("' ");
        if (j2 == 0) {
            str2 = "";
        } else {
            str2 = " and _tm < " + j2;
        }
        sb.append(str2);
        return a("t_crd", sb.toString(), (String[]) null, (n) null);
    }
}
