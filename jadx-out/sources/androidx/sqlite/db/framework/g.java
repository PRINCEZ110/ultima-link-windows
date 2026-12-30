package androidx.sqlite.db.framework;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: loaded from: classes.dex */
public class g implements i1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteProgram f2460a;

    public g(SQLiteProgram sQLiteProgram) {
        s5.d.e(sQLiteProgram, "delegate");
        this.f2460a = sQLiteProgram;
    }

    @Override // i1.c
    public final void D(int i3, long j2) {
        this.f2460a.bindLong(i3, j2);
    }

    @Override // i1.c
    public final void G(int i3, byte[] bArr) {
        s5.d.e(bArr, "value");
        this.f2460a.bindBlob(i3, bArr);
    }

    @Override // i1.c
    public final void c(int i3, String str) {
        s5.d.e(str, "value");
        this.f2460a.bindString(i3, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f2460a.close();
    }

    @Override // i1.c
    public final void o(double d3, int i3) {
        this.f2460a.bindDouble(i3, d3);
    }

    @Override // i1.c
    public final void s(int i3) {
        this.f2460a.bindNull(i3);
    }
}
