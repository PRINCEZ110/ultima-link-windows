package com.airbnb.lottie.model.content;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class GradientType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final GradientType f3009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final GradientType f3010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ GradientType[] f3011c;

    static {
        GradientType gradientType = new GradientType("LINEAR", 0);
        f3009a = gradientType;
        GradientType gradientType2 = new GradientType("RADIAL", 1);
        f3010b = gradientType2;
        f3011c = new GradientType[]{gradientType, gradientType2};
    }

    public static GradientType valueOf(String str) {
        return (GradientType) Enum.valueOf(GradientType.class, str);
    }

    public static GradientType[] values() {
        return (GradientType[]) f3011c.clone();
    }
}
