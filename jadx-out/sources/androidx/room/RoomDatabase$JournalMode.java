package androidx.room;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class RoomDatabase$JournalMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RoomDatabase$JournalMode f2354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final RoomDatabase$JournalMode f2355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final RoomDatabase$JournalMode f2356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ RoomDatabase$JournalMode[] f2357d;

    static {
        RoomDatabase$JournalMode roomDatabase$JournalMode = new RoomDatabase$JournalMode("AUTOMATIC", 0);
        f2354a = roomDatabase$JournalMode;
        RoomDatabase$JournalMode roomDatabase$JournalMode2 = new RoomDatabase$JournalMode("TRUNCATE", 1);
        f2355b = roomDatabase$JournalMode2;
        RoomDatabase$JournalMode roomDatabase$JournalMode3 = new RoomDatabase$JournalMode("WRITE_AHEAD_LOGGING", 2);
        f2356c = roomDatabase$JournalMode3;
        f2357d = new RoomDatabase$JournalMode[]{roomDatabase$JournalMode, roomDatabase$JournalMode2, roomDatabase$JournalMode3};
    }

    public static RoomDatabase$JournalMode valueOf(String str) {
        return (RoomDatabase$JournalMode) Enum.valueOf(RoomDatabase$JournalMode.class, str);
    }

    public static RoomDatabase$JournalMode[] values() {
        return (RoomDatabase$JournalMode[]) f2357d.clone();
    }
}
