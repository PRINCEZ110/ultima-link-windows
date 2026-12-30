package com.airbnb.lottie.model.content;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class MergePaths$MergePathsMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MergePaths$MergePathsMode f3017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final MergePaths$MergePathsMode f3018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final MergePaths$MergePathsMode f3019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final MergePaths$MergePathsMode f3020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final MergePaths$MergePathsMode f3021e;
    public static final /* synthetic */ MergePaths$MergePathsMode[] f;

    static {
        MergePaths$MergePathsMode mergePaths$MergePathsMode = new MergePaths$MergePathsMode("MERGE", 0);
        f3017a = mergePaths$MergePathsMode;
        MergePaths$MergePathsMode mergePaths$MergePathsMode2 = new MergePaths$MergePathsMode("ADD", 1);
        f3018b = mergePaths$MergePathsMode2;
        MergePaths$MergePathsMode mergePaths$MergePathsMode3 = new MergePaths$MergePathsMode("SUBTRACT", 2);
        f3019c = mergePaths$MergePathsMode3;
        MergePaths$MergePathsMode mergePaths$MergePathsMode4 = new MergePaths$MergePathsMode("INTERSECT", 3);
        f3020d = mergePaths$MergePathsMode4;
        MergePaths$MergePathsMode mergePaths$MergePathsMode5 = new MergePaths$MergePathsMode("EXCLUDE_INTERSECTIONS", 4);
        f3021e = mergePaths$MergePathsMode5;
        f = new MergePaths$MergePathsMode[]{mergePaths$MergePathsMode, mergePaths$MergePathsMode2, mergePaths$MergePathsMode3, mergePaths$MergePathsMode4, mergePaths$MergePathsMode5};
    }

    public static MergePaths$MergePathsMode valueOf(String str) {
        return (MergePaths$MergePathsMode) Enum.valueOf(MergePaths$MergePathsMode.class, str);
    }

    public static MergePaths$MergePathsMode[] values() {
        return (MergePaths$MergePathsMode[]) f.clone();
    }
}
