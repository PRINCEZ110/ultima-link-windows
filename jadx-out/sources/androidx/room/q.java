package androidx.room;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {
    public final int version;

    public q(int i3) {
        this.version = i3;
    }

    public abstract void createAllTables(i1.a aVar);

    public abstract void dropAllTables(i1.a aVar);

    public abstract void onCreate(i1.a aVar);

    public abstract void onOpen(i1.a aVar);

    public abstract void onPostMigrate(i1.a aVar);

    public abstract void onPreMigrate(i1.a aVar);

    public abstract r onValidateSchema(i1.a aVar);

    public void validateMigration(i1.a aVar) {
        s5.d.e(aVar, "db");
        throw new UnsupportedOperationException("validateMigration is deprecated");
    }
}
