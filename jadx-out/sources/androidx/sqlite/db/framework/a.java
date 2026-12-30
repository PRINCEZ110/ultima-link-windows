package androidx.sqlite.db.framework;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import r5.r;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements SQLiteDatabase.CursorFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2443b;

    public /* synthetic */ a(int i3, Object obj) {
        this.f2442a = i3;
        this.f2443b = obj;
    }

    @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
    public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        switch (this.f2442a) {
            case 0:
                i1.d dVar = ((FrameworkSQLiteDatabase$query$cursorFactory$1) ((r) this.f2443b)).$query;
                s5.d.b(sQLiteQuery);
                dVar.d(new g(sQLiteQuery));
                break;
            default:
                i1.d dVar2 = (i1.d) this.f2443b;
                s5.d.b(sQLiteQuery);
                dVar2.d(new g(sQLiteQuery));
                break;
        }
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }
}
