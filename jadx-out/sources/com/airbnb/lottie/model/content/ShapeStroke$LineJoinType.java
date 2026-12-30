package com.airbnb.lottie.model.content;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ShapeStroke$LineJoinType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ShapeStroke$LineJoinType[] f3025a = {new ShapeStroke$LineJoinType("MITER", 0), new ShapeStroke$LineJoinType("ROUND", 1), new ShapeStroke$LineJoinType("BEVEL", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    ShapeStroke$LineJoinType EF5;

    public static ShapeStroke$LineJoinType valueOf(String str) {
        return (ShapeStroke$LineJoinType) Enum.valueOf(ShapeStroke$LineJoinType.class, str);
    }

    public static ShapeStroke$LineJoinType[] values() {
        return (ShapeStroke$LineJoinType[]) f3025a.clone();
    }
}
