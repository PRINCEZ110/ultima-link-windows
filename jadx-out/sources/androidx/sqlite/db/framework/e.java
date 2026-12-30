package androidx.sqlite.db.framework;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import androidx.room.s;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class e extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f2449g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f2451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f2452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j1.a f2454e;
    public boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, String str, final c cVar, final s sVar) {
        String string;
        super(context, str, null, sVar.f2412a, new DatabaseErrorHandler() { // from class: androidx.sqlite.db.framework.d
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                s5.d.e(sVar, "$callback");
                int i3 = e.f2449g;
                s5.d.d(sQLiteDatabase, "dbObj");
                b bVarJ = no.nordicsemi.android.support.v18.scanner.b.J(cVar, sQLiteDatabase);
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + bVarJ + ".path");
                SQLiteDatabase sQLiteDatabase2 = bVarJ.f2445a;
                if (!sQLiteDatabase2.isOpen()) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        s.a(path);
                        return;
                    }
                    return;
                }
                List<Pair<String, String>> attachedDbs = null;
                try {
                    try {
                        attachedDbs = sQLiteDatabase2.getAttachedDbs();
                    } catch (SQLiteException unused) {
                    }
                    try {
                        bVarJ.close();
                    } catch (IOException unused2) {
                    }
                    if (attachedDbs != null) {
                        return;
                    }
                } finally {
                    if (attachedDbs != null) {
                        Iterator<T> it = attachedDbs.iterator();
                        while (it.hasNext()) {
                            Object obj = ((Pair) it.next()).second;
                            s5.d.d(obj, "p.second");
                            s.a((String) obj);
                        }
                    } else {
                        String path2 = sQLiteDatabase2.getPath();
                        if (path2 != null) {
                            s.a(path2);
                        }
                    }
                }
            }
        });
        s5.d.e(context, com.umeng.analytics.pro.f.X);
        s5.d.e(sVar, "callback");
        this.f2450a = context;
        this.f2451b = cVar;
        this.f2452c = sVar;
        if (str == null) {
            string = UUID.randomUUID().toString();
            s5.d.d(string, "randomUUID().toString()");
        } else {
            string = str;
        }
        this.f2454e = new j1.a(context.getCacheDir(), string);
    }

    public final i1.a b(boolean z4) {
        j1.a aVar = this.f2454e;
        try {
            aVar.a((this.f || getDatabaseName() == null) ? false : true);
            this.f2453d = false;
            SQLiteDatabase sQLiteDatabaseM = m(z4);
            if (!this.f2453d) {
                return no.nordicsemi.android.support.v18.scanner.b.J(this.f2451b, sQLiteDatabaseM);
            }
            close();
            return b(z4);
        } finally {
            aVar.b();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        j1.a aVar = this.f2454e;
        try {
            HashMap map = j1.a.f8842d;
            aVar.getClass();
            aVar.a(false);
            super.close();
            this.f2451b.f2446a = null;
            this.f = false;
        } finally {
            aVar.b();
        }
    }

    public final SQLiteDatabase d(boolean z4) {
        if (z4) {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            s5.d.d(writableDatabase, "{\n                super.…eDatabase()\n            }");
            return writableDatabase;
        }
        SQLiteDatabase readableDatabase = getReadableDatabase();
        s5.d.d(readableDatabase, "{\n                super.…eDatabase()\n            }");
        return readableDatabase;
    }

    public final SQLiteDatabase m(boolean z4) throws Throwable {
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z6 = this.f;
        Context context = this.f2450a;
        if (databaseName != null && !z6 && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            return d(z4);
        } catch (Throwable unused) {
            super.close();
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                return d(z4);
            } catch (Throwable th) {
                super.close();
                if (!(th instanceof FrameworkSQLiteOpenHelper$OpenHelper$CallbackException)) {
                    if (th instanceof SQLiteException) {
                        throw th;
                    }
                    throw th;
                }
                FrameworkSQLiteOpenHelper$OpenHelper$CallbackException frameworkSQLiteOpenHelper$OpenHelper$CallbackException = th;
                Throwable cause = frameworkSQLiteOpenHelper$OpenHelper$CallbackException.getCause();
                int iOrdinal = frameworkSQLiteOpenHelper$OpenHelper$CallbackException.a().ordinal();
                if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3 || !(cause instanceof SQLiteException)) {
                    throw cause;
                }
                context.deleteDatabase(databaseName);
                try {
                    return d(z4);
                } catch (FrameworkSQLiteOpenHelper$OpenHelper$CallbackException e7) {
                    throw e7.getCause();
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        s5.d.e(sQLiteDatabase, "db");
        boolean z4 = this.f2453d;
        s sVar = this.f2452c;
        if (!z4 && sVar.f2412a != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            no.nordicsemi.android.support.v18.scanner.b.J(this.f2451b, sQLiteDatabase);
            sVar.getClass();
        } catch (Throwable th) {
            throw new FrameworkSQLiteOpenHelper$OpenHelper$CallbackException(FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.f2437a, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        s5.d.e(sQLiteDatabase, "sqLiteDatabase");
        try {
            this.f2452c.b(no.nordicsemi.android.support.v18.scanner.b.J(this.f2451b, sQLiteDatabase));
        } catch (Throwable th) {
            throw new FrameworkSQLiteOpenHelper$OpenHelper$CallbackException(FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.f2438b, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i3, int i6) {
        s5.d.e(sQLiteDatabase, "db");
        this.f2453d = true;
        try {
            this.f2452c.d(no.nordicsemi.android.support.v18.scanner.b.J(this.f2451b, sQLiteDatabase), i3, i6);
        } catch (Throwable th) {
            throw new FrameworkSQLiteOpenHelper$OpenHelper$CallbackException(FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.f2440d, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        s5.d.e(sQLiteDatabase, "db");
        if (!this.f2453d) {
            try {
                this.f2452c.c(no.nordicsemi.android.support.v18.scanner.b.J(this.f2451b, sQLiteDatabase));
            } catch (Throwable th) {
                throw new FrameworkSQLiteOpenHelper$OpenHelper$CallbackException(FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.f2441e, th);
            }
        }
        this.f = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i6) {
        s5.d.e(sQLiteDatabase, "sqLiteDatabase");
        this.f2453d = true;
        try {
            this.f2452c.d(no.nordicsemi.android.support.v18.scanner.b.J(this.f2451b, sQLiteDatabase), i3, i6);
        } catch (Throwable th) {
            throw new FrameworkSQLiteOpenHelper$OpenHelper$CallbackException(FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.f2439c, th);
        }
    }
}
