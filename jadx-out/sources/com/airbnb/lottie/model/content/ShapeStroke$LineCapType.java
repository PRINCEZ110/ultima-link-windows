package com.airbnb.lottie.model.content;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ShapeStroke$LineCapType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ShapeStroke$LineCapType[] f3024a = {new ShapeStroke$LineCapType("BUTT", 0), new ShapeStroke$LineCapType("ROUND", 1), new ShapeStroke$LineCapType("UNKNOWN", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    ShapeStroke$LineCapType EF5;

    public static ShapeStroke$LineCapType valueOf(String str) {
        return (ShapeStroke$LineCapType) Enum.valueOf(ShapeStroke$LineCapType.class, str);
    }

    public static ShapeStroke$LineCapType[] values() {
        return (ShapeStroke$LineCapType[]) f3024a.clone();
    }
}
