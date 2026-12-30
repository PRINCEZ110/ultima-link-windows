package androidx.sqlite.db.framework;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class FrameworkSQLiteOpenHelper$OpenHelper$CallbackName {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FrameworkSQLiteOpenHelper$OpenHelper$CallbackName f2437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final FrameworkSQLiteOpenHelper$OpenHelper$CallbackName f2438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FrameworkSQLiteOpenHelper$OpenHelper$CallbackName f2439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final FrameworkSQLiteOpenHelper$OpenHelper$CallbackName f2440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final FrameworkSQLiteOpenHelper$OpenHelper$CallbackName f2441e;
    public static final /* synthetic */ FrameworkSQLiteOpenHelper$OpenHelper$CallbackName[] f;

    static {
        FrameworkSQLiteOpenHelper$OpenHelper$CallbackName frameworkSQLiteOpenHelper$OpenHelper$CallbackName = new FrameworkSQLiteOpenHelper$OpenHelper$CallbackName("ON_CONFIGURE", 0);
        f2437a = frameworkSQLiteOpenHelper$OpenHelper$CallbackName;
        FrameworkSQLiteOpenHelper$OpenHelper$CallbackName frameworkSQLiteOpenHelper$OpenHelper$CallbackName2 = new FrameworkSQLiteOpenHelper$OpenHelper$CallbackName("ON_CREATE", 1);
        f2438b = frameworkSQLiteOpenHelper$OpenHelper$CallbackName2;
        FrameworkSQLiteOpenHelper$OpenHelper$CallbackName frameworkSQLiteOpenHelper$OpenHelper$CallbackName3 = new FrameworkSQLiteOpenHelper$OpenHelper$CallbackName("ON_UPGRADE", 2);
        f2439c = frameworkSQLiteOpenHelper$OpenHelper$CallbackName3;
        FrameworkSQLiteOpenHelper$OpenHelper$CallbackName frameworkSQLiteOpenHelper$OpenHelper$CallbackName4 = new FrameworkSQLiteOpenHelper$OpenHelper$CallbackName("ON_DOWNGRADE", 3);
        f2440d = frameworkSQLiteOpenHelper$OpenHelper$CallbackName4;
        FrameworkSQLiteOpenHelper$OpenHelper$CallbackName frameworkSQLiteOpenHelper$OpenHelper$CallbackName5 = new FrameworkSQLiteOpenHelper$OpenHelper$CallbackName("ON_OPEN", 4);
        f2441e = frameworkSQLiteOpenHelper$OpenHelper$CallbackName5;
        f = new FrameworkSQLiteOpenHelper$OpenHelper$CallbackName[]{frameworkSQLiteOpenHelper$OpenHelper$CallbackName, frameworkSQLiteOpenHelper$OpenHelper$CallbackName2, frameworkSQLiteOpenHelper$OpenHelper$CallbackName3, frameworkSQLiteOpenHelper$OpenHelper$CallbackName4, frameworkSQLiteOpenHelper$OpenHelper$CallbackName5};
    }

    public static FrameworkSQLiteOpenHelper$OpenHelper$CallbackName valueOf(String str) {
        return (FrameworkSQLiteOpenHelper$OpenHelper$CallbackName) Enum.valueOf(FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.class, str);
    }

    public static FrameworkSQLiteOpenHelper$OpenHelper$CallbackName[] values() {
        return (FrameworkSQLiteOpenHelper$OpenHelper$CallbackName[]) f.clone();
    }
}
