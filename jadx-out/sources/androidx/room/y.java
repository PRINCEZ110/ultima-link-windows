package androidx.room;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {
    private final p database;
    private final AtomicBoolean lock;
    private final k5.a stmt$delegate;

    public y(p pVar) {
        s5.d.e(pVar, "database");
        this.database = pVar;
        this.lock = new AtomicBoolean(false);
        this.stmt$delegate = kotlin.a.a(new r5.a() { // from class: androidx.room.SharedSQLiteStatement$stmt$2
            {
                super(0);
            }

            @Override // r5.a
            public final Object a() {
                y yVar = this.this$0;
                return yVar.database.compileStatement(yVar.createQuery());
            }
        });
    }

    public i1.e acquire() {
        assertNotMainThread();
        if (this.lock.compareAndSet(false, true)) {
            return (i1.e) this.stmt$delegate.getValue();
        }
        return this.database.compileStatement(createQuery());
    }

    public void assertNotMainThread() {
        this.database.assertNotMainThread();
    }

    public abstract String createQuery();

    public void release(i1.e eVar) {
        s5.d.e(eVar, "statement");
        if (eVar == ((i1.e) this.stmt$delegate.getValue())) {
            this.lock.set(false);
        }
    }
}
