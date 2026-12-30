package com.airbnb.lottie.model.layer;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Layer$LayerType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Layer$LayerType f3029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Layer$LayerType f3030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Layer$LayerType f3031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ Layer$LayerType[] f3032d;

    static {
        Layer$LayerType layer$LayerType = new Layer$LayerType("PRE_COMP", 0);
        f3029a = layer$LayerType;
        Layer$LayerType layer$LayerType2 = new Layer$LayerType("SOLID", 1);
        Layer$LayerType layer$LayerType3 = new Layer$LayerType("IMAGE", 2);
        f3030b = layer$LayerType3;
        Layer$LayerType layer$LayerType4 = new Layer$LayerType("NULL", 3);
        Layer$LayerType layer$LayerType5 = new Layer$LayerType("SHAPE", 4);
        Layer$LayerType layer$LayerType6 = new Layer$LayerType("TEXT", 5);
        Layer$LayerType layer$LayerType7 = new Layer$LayerType("UNKNOWN", 6);
        f3031c = layer$LayerType7;
        f3032d = new Layer$LayerType[]{layer$LayerType, layer$LayerType2, layer$LayerType3, layer$LayerType4, layer$LayerType5, layer$LayerType6, layer$LayerType7};
    }

    public static Layer$LayerType valueOf(String str) {
        return (Layer$LayerType) Enum.valueOf(Layer$LayerType.class, str);
    }

    public static Layer$LayerType[] values() {
        return (Layer$LayerType[]) f3032d.clone();
    }
}
