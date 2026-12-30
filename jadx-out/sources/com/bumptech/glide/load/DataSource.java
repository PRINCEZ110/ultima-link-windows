package com.bumptech.glide.load;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class DataSource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ DataSource[] f3239a = {new DataSource("LOCAL", 0), new DataSource("REMOTE", 1), new DataSource("DATA_DISK_CACHE", 2), new DataSource("RESOURCE_DISK_CACHE", 3), new DataSource("MEMORY_CACHE", 4)};

    /* JADX INFO: Fake field, exist only in values array */
    DataSource EF5;

    public static DataSource valueOf(String str) {
        return (DataSource) Enum.valueOf(DataSource.class, str);
    }

    public static DataSource[] values() {
        return (DataSource[]) f3239a.clone();
    }
}
