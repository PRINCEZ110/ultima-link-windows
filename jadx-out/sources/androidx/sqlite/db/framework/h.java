package androidx.sqlite.db.framework;

import android.database.sqlite.SQLiteStatement;

/* JADX INFO: loaded from: classes.dex */
public final class h extends g implements i1.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SQLiteStatement f2461b;

    public h(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f2461b = sQLiteStatement;
    }

    @Override // i1.e
    public final long L() {
        return this.f2461b.executeInsert();
    }

    @Override // i1.e
    public final int p() {
        return this.f2461b.executeUpdateDelete();
    }
}
