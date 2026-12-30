package com.airbnb.lottie.model.content;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ShapeTrimPath$Type {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ShapeTrimPath$Type f3026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ShapeTrimPath$Type f3027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ ShapeTrimPath$Type[] f3028c;

    static {
        ShapeTrimPath$Type shapeTrimPath$Type = new ShapeTrimPath$Type("SIMULTANEOUSLY", 0);
        f3026a = shapeTrimPath$Type;
        ShapeTrimPath$Type shapeTrimPath$Type2 = new ShapeTrimPath$Type("INDIVIDUALLY", 1);
        f3027b = shapeTrimPath$Type2;
        f3028c = new ShapeTrimPath$Type[]{shapeTrimPath$Type, shapeTrimPath$Type2};
    }

    public static ShapeTrimPath$Type valueOf(String str) {
        return (ShapeTrimPath$Type) Enum.valueOf(ShapeTrimPath$Type.class, str);
    }

    public static ShapeTrimPath$Type[] values() {
        return (ShapeTrimPath$Type[]) f3028c.clone();
    }
}
