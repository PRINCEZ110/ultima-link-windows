package androidx.sqlite.db.framework;

import a0.u;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.CancellationSignal;

/* JADX INFO: loaded from: classes.dex */
public final class b implements i1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f2444b = new String[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteDatabase f2445a;

    public b(SQLiteDatabase sQLiteDatabase) {
        this.f2445a = sQLiteDatabase;
    }

    @Override // i1.a
    public final boolean B() {
        SQLiteDatabase sQLiteDatabase = this.f2445a;
        s5.d.e(sQLiteDatabase, "sQLiteDatabase");
        return sQLiteDatabase.isWriteAheadLoggingEnabled();
    }

    @Override // i1.a
    public final void E() {
        this.f2445a.setTransactionSuccessful();
    }

    @Override // i1.a
    public final void F() {
        this.f2445a.beginTransactionNonExclusive();
    }

    @Override // i1.a
    public final Cursor M(String str) {
        s5.d.e(str, "query");
        return k(new u(str));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f2445a.close();
    }

    @Override // i1.a
    public final void g() {
        this.f2445a.endTransaction();
    }

    @Override // i1.a
    public final void h() {
        this.f2445a.beginTransaction();
    }

    @Override // i1.a
    public final boolean isOpen() {
        return this.f2445a.isOpen();
    }

    @Override // i1.a
    public final Cursor k(i1.d dVar) {
        Cursor cursorRawQueryWithFactory = this.f2445a.rawQueryWithFactory(new a(0, new FrameworkSQLiteDatabase$query$cursorFactory$1(dVar)), dVar.m(), f2444b, null);
        s5.d.d(cursorRawQueryWithFactory, "delegate.rawQueryWithFac…EMPTY_STRING_ARRAY, null)");
        return cursorRawQueryWithFactory;
    }

    @Override // i1.a
    public final void l(String str) {
        s5.d.e(str, "sql");
        this.f2445a.execSQL(str);
    }

    @Override // i1.a
    public final i1.e r(String str) {
        SQLiteStatement sQLiteStatementCompileStatement = this.f2445a.compileStatement(str);
        s5.d.d(sQLiteStatementCompileStatement, "delegate.compileStatement(sql)");
        return new h(sQLiteStatementCompileStatement);
    }

    @Override // i1.a
    public final Cursor v(i1.d dVar, CancellationSignal cancellationSignal) {
        String strM = dVar.m();
        a aVar = new a(1, dVar);
        s5.d.e(strM, "sql");
        Cursor cursorRawQueryWithFactory = this.f2445a.rawQueryWithFactory(aVar, strM, f2444b, null, cancellationSignal);
        s5.d.d(cursorRawQueryWithFactory, "sQLiteDatabase.rawQueryW…ationSignal\n            )");
        return cursorRawQueryWithFactory;
    }

    @Override // i1.a
    public final boolean w() {
        return this.f2445a.inTransaction();
    }
}
