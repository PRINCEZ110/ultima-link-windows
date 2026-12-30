package com.airbnb.lottie.model.layer;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Layer$MatteType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Layer$MatteType f3033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Layer$MatteType f3034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ Layer$MatteType[] f3035c;

    static {
        Layer$MatteType layer$MatteType = new Layer$MatteType("NONE", 0);
        f3033a = layer$MatteType;
        Layer$MatteType layer$MatteType2 = new Layer$MatteType("ADD", 1);
        Layer$MatteType layer$MatteType3 = new Layer$MatteType("INVERT", 2);
        f3034b = layer$MatteType3;
        f3035c = new Layer$MatteType[]{layer$MatteType, layer$MatteType2, layer$MatteType3, new Layer$MatteType("LUMA", 3), new Layer$MatteType("LUMA_INVERTED", 4), new Layer$MatteType("UNKNOWN", 5)};
    }

    public static Layer$MatteType valueOf(String str) {
        return (Layer$MatteType) Enum.valueOf(Layer$MatteType.class, str);
    }

    public static Layer$MatteType[] values() {
        return (Layer$MatteType[]) f3035c.clone();
    }
}
