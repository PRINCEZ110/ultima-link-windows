package com.tencent.bugly.proguard;

import android.annotation.TargetApi;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f6792a = 12;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f6793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<com.tencent.bugly.a> f6794c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context, List<com.tencent.bugly.a> list) {
        super(context, "bugly_db_", (SQLiteDatabase.CursorFactory) null, f6792a);
        com.tencent.bugly.crashreport.common.info.a.a(context).getClass();
        this.f6793b = context;
        this.f6794c = list;
    }

    private synchronized boolean a(SQLiteDatabase sQLiteDatabase) {
        try {
            String[] strArr = {"t_crd", "t_lr", "t_ui", "t_pf"};
            for (int i3 = 0; i3 < 4; i3++) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + strArr[i3]);
            }
        } catch (Throwable th) {
            if (!w.b(th)) {
                th.printStackTrace();
            }
            return false;
        }
        return true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final synchronized SQLiteDatabase getReadableDatabase() {
        SQLiteDatabase readableDatabase;
        readableDatabase = null;
        int i3 = 0;
        while (readableDatabase == null && i3 < 5) {
            i3++;
            try {
                readableDatabase = super.getReadableDatabase();
            } catch (Throwable unused) {
                w.d("try db count %d", Integer.valueOf(i3));
                if (i3 == 5) {
                    w.e("get db fail!", new Object[0]);
                }
                try {
                    Thread.sleep(200L);
                } catch (InterruptedException e7) {
                    e7.printStackTrace();
                }
            }
        }
        return readableDatabase;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final synchronized SQLiteDatabase getWritableDatabase() {
        SQLiteDatabase writableDatabase;
        writableDatabase = null;
        int i3 = 0;
        while (writableDatabase == null && i3 < 5) {
            i3++;
            try {
                writableDatabase = super.getWritableDatabase();
            } catch (Throwable unused) {
                w.d("try db %d", Integer.valueOf(i3));
                if (i3 == 5) {
                    w.e("get db fail!", new Object[0]);
                }
                try {
                    Thread.sleep(200L);
                } catch (InterruptedException e7) {
                    e7.printStackTrace();
                }
            }
        }
        if (writableDatabase == null) {
            w.d("db error delay error record 1min", new Object[0]);
        }
        return writableDatabase;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final synchronized void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            try {
                StringBuilder sb = new StringBuilder();
                sb.setLength(0);
                sb.append(" CREATE TABLE IF NOT EXISTS t_ui");
                sb.append(" ( _id");
                sb.append(" INTEGER PRIMARY KEY");
                sb.append(" , _tm");
                sb.append(" int");
                sb.append(" , _ut");
                sb.append(" int");
                sb.append(" , _tp");
                sb.append(" int");
                sb.append(" , _dt");
                sb.append(" blob");
                sb.append(" , _pc");
                sb.append(" text");
                sb.append(" ) ");
                w.c("create %s", sb.toString());
                sQLiteDatabase.execSQL(sb.toString());
                sb.setLength(0);
                sb.append(" CREATE TABLE IF NOT EXISTS t_lr");
                sb.append(" ( _id");
                sb.append(" INTEGER PRIMARY KEY");
                sb.append(" , _tp");
                sb.append(" int");
                sb.append(" , _tm");
                sb.append(" int");
                sb.append(" , _pc");
                sb.append(" text");
                sb.append(" , _th");
                sb.append(" text");
                sb.append(" , _dt");
                sb.append(" blob");
                sb.append(" ) ");
                w.c("create %s", sb.toString());
                sQLiteDatabase.execSQL(sb.toString());
                sb.setLength(0);
                sb.append(" CREATE TABLE IF NOT EXISTS t_pf");
                sb.append(" ( _id");
                sb.append(" integer");
                sb.append(" , _tp");
                sb.append(" text");
                sb.append(" , _tm");
                sb.append(" int");
                sb.append(" , _dt");
                sb.append(" blob");
                sb.append(",primary key(_id");
                sb.append(",_tp");
                sb.append(" )) ");
                w.c("create %s", sb.toString());
                sQLiteDatabase.execSQL(sb.toString());
                sb.setLength(0);
                sb.append(" CREATE TABLE IF NOT EXISTS t_crd");
                sb.append(" ( _id");
                sb.append(" integer");
                sb.append(" , _pc");
                sb.append(" text");
                sb.append(" , _tm");
                sb.append(" int");
                sb.append(" , _fl");
                sb.append(" int");
                sb.append(" , _sv");
                sb.append(" text");
                sb.append(" , _av");
                sb.append(" text");
                sb.append(" , _uid");
                sb.append(" integer");
                sb.append(",primary key(_id");
                sb.append(",_pc");
                sb.append(",_uid");
                sb.append(" )) ");
                w.c("create %s", sb.toString());
                sQLiteDatabase.execSQL(sb.toString());
                sb.setLength(0);
                sb.append(" CREATE TABLE IF NOT EXISTS t_cr");
                sb.append(" ( _id");
                sb.append(" INTEGER PRIMARY KEY");
                sb.append(" , _tm");
                sb.append(" int");
                sb.append(" , _s1");
                sb.append(" text");
                sb.append(" , _up");
                sb.append(" int");
                sb.append(" , _me");
                sb.append(" int");
                sb.append(" , _uc");
                sb.append(" int");
                sb.append(" , _dt");
                sb.append(" blob");
                sb.append(" ) ");
                w.c("create %s", sb);
                sQLiteDatabase.execSQL(sb.toString());
                sb.setLength(0);
                sb.append(" CREATE TABLE IF NOT EXISTS dl_1002");
                sb.append(" (_id");
                sb.append(" integer primary key autoincrement, _dUrl");
                sb.append(" varchar(100), _sFile");
                sb.append(" varchar(100), _sLen");
                sb.append(" INTEGER, _tLen");
                sb.append(" INTEGER, _MD5");
                sb.append(" varchar(100), _DLTIME");
                sb.append(" INTEGER)");
                w.c("create %s", sb);
                sQLiteDatabase.execSQL(sb.toString());
                sb.setLength(0);
                sb.append("CREATE TABLE IF NOT EXISTS ge_1002");
                sb.append(" (_id");
                sb.append(" integer primary key autoincrement, _time");
                sb.append(" INTEGER, _datas");
                sb.append(" blob)");
                w.c("create %s", sb);
                sQLiteDatabase.execSQL(sb.toString());
                sb.setLength(0);
                sb.append(" CREATE TABLE IF NOT EXISTS st_1002");
                sb.append(" ( _id");
                sb.append(" integer");
                sb.append(" , _tp");
                sb.append(" text");
                sb.append(" , _tm");
                sb.append(" int");
                sb.append(" , _dt");
                sb.append(" blob");
                sb.append(",primary key(_id");
                sb.append(",_tp");
                sb.append(" )) ");
                w.c("create %s", sb.toString());
                sQLiteDatabase.execSQL(sb.toString());
            } catch (Throwable th) {
                if (!w.b(th)) {
                    th.printStackTrace();
                }
            }
            List<com.tencent.bugly.a> list = this.f6794c;
            if (list == null) {
                return;
            }
            Iterator<com.tencent.bugly.a> it = list.iterator();
            while (it.hasNext()) {
                try {
                    it.next().onDbCreate(sQLiteDatabase);
                } catch (Throwable th2) {
                    if (!w.b(th2)) {
                        th2.printStackTrace();
                    }
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    @TargetApi(11)
    public final synchronized void onDowngrade(SQLiteDatabase sQLiteDatabase, int i3, int i6) {
        try {
            if (com.tencent.bugly.crashreport.common.info.b.c() >= 11) {
                w.d("drowngrade %d to %d drop tables!}", Integer.valueOf(i3), Integer.valueOf(i6));
                List<com.tencent.bugly.a> list = this.f6794c;
                if (list != null) {
                    Iterator<com.tencent.bugly.a> it = list.iterator();
                    while (it.hasNext()) {
                        try {
                            it.next().onDbDowngrade(sQLiteDatabase, i3, i6);
                        } catch (Throwable th) {
                            if (!w.b(th)) {
                                th.printStackTrace();
                            }
                        }
                    }
                }
                if (a(sQLiteDatabase)) {
                    onCreate(sQLiteDatabase);
                    return;
                }
                w.d("drop fail delete db", new Object[0]);
                File databasePath = this.f6793b.getDatabasePath("bugly_db");
                if (databasePath != null && databasePath.canWrite()) {
                    databasePath.delete();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final synchronized void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i6) {
        try {
            w.d("upgrade %d to %d , drop tables!", Integer.valueOf(i3), Integer.valueOf(i6));
            List<com.tencent.bugly.a> list = this.f6794c;
            if (list != null) {
                Iterator<com.tencent.bugly.a> it = list.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().onDbUpgrade(sQLiteDatabase, i3, i6);
                    } catch (Throwable th) {
                        if (!w.b(th)) {
                            th.printStackTrace();
                        }
                    }
                }
            }
            if (a(sQLiteDatabase)) {
                onCreate(sQLiteDatabase);
                return;
            }
            w.d("drop fail delete db", new Object[0]);
            File databasePath = this.f6793b.getDatabasePath("bugly_db");
            if (databasePath != null && databasePath.canWrite()) {
                databasePath.delete();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
