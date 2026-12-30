package com.umeng.analytics.pro;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
class h extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f7412b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f7413a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final h f7414a = new h(h.f7412b, j.b(h.f7412b), g.f7352b, null, 2);

        private a() {
        }
    }

    public static h a(Context context) {
        if (f7412b == null) {
            f7412b = context.getApplicationContext();
        }
        return a.f7414a;
    }

    private void c(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f7413a = "create table if not exists __sd(id INTEGER primary key autoincrement, __ii TEXT unique, __a TEXT, __b TEXT, __c TEXT, __d TEXT, __e TEXT, __f TEXT, __g TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __sd(id INTEGER primary key autoincrement, __ii TEXT unique, __a TEXT, __b TEXT, __c TEXT, __d TEXT, __e TEXT, __f TEXT, __g TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    private void d(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f7413a = "create table if not exists __is(id INTEGER primary key autoincrement, __ii TEXT unique, __e TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __is(id INTEGER primary key autoincrement, __ii TEXT unique, __e TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    private void e(SQLiteDatabase sQLiteDatabase) {
        if (!j.a(sQLiteDatabase, g.d.f7389a, "__av")) {
            j.a(sQLiteDatabase, g.d.f7389a, "__sp", "TEXT");
            j.a(sQLiteDatabase, g.d.f7389a, "__pp", "TEXT");
            j.a(sQLiteDatabase, g.d.f7389a, "__av", "TEXT");
            j.a(sQLiteDatabase, g.d.f7389a, "__vc", "TEXT");
        }
        if (!j.a(sQLiteDatabase, g.b.f7367a, "__av")) {
            j.a(sQLiteDatabase, g.b.f7367a, "__av", "TEXT");
            j.a(sQLiteDatabase, g.b.f7367a, "__vc", "TEXT");
        }
        if (j.a(sQLiteDatabase, g.a.f7356a, "__av")) {
            return;
        }
        j.a(sQLiteDatabase, g.a.f7356a, "__av", "TEXT");
        j.a(sQLiteDatabase, g.a.f7356a, "__vc", "TEXT");
    }

    private void f(SQLiteDatabase sQLiteDatabase) {
        a(sQLiteDatabase, g.d.f7389a);
        a(sQLiteDatabase, g.b.f7367a);
        a(sQLiteDatabase, g.a.f7356a);
        a();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            try {
                try {
                    sQLiteDatabase.beginTransaction();
                    c(sQLiteDatabase);
                    d(sQLiteDatabase);
                    b(sQLiteDatabase);
                    a(sQLiteDatabase);
                    sQLiteDatabase.setTransactionSuccessful();
                    sQLiteDatabase.endTransaction();
                } catch (Throwable unused) {
                }
            } catch (Throwable th) {
                if (sQLiteDatabase != null) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Throwable unused2) {
                    }
                }
                throw th;
            }
        } catch (SQLiteDatabaseCorruptException unused3) {
            j.a(f7412b);
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.endTransaction();
        } catch (Throwable unused4) {
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.endTransaction();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i6) {
        if (i6 <= i3 || i3 != 1) {
            return;
        }
        try {
            try {
                e(sQLiteDatabase);
            } catch (Exception unused) {
                f(sQLiteDatabase);
            }
        } catch (Exception unused2) {
            e(sQLiteDatabase);
        }
    }

    private h(Context context, String str, String str2, SQLiteDatabase.CursorFactory cursorFactory, int i3) {
        this(new e(context, str), str2, cursorFactory, i3);
    }

    private void b(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f7413a = "create table if not exists __et(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __et(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    private h(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i3) {
        super(context, TextUtils.isEmpty(str) ? g.f7352b : str, cursorFactory, i3);
        this.f7413a = null;
        a();
    }

    public void a() {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (!j.a(g.d.f7389a, writableDatabase)) {
                c(writableDatabase);
            }
            if (!j.a(g.c.f7378a, writableDatabase)) {
                d(writableDatabase);
            }
            if (!j.a(g.b.f7367a, writableDatabase)) {
                b(writableDatabase);
            }
            if (j.a(g.a.f7356a, writableDatabase)) {
                return;
            }
            a(writableDatabase);
        } catch (Exception unused) {
        }
    }

    private void a(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f7413a = "create table if not exists __er(id INTEGER primary key autoincrement, __i TEXT, __a TEXT, __t INTEGER, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __er(id INTEGER primary key autoincrement, __i TEXT, __a TEXT, __t INTEGER, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    private void a(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        } catch (SQLException unused) {
        }
    }
}
