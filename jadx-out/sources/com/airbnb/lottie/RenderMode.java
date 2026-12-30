package com.airbnb.lottie;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class RenderMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RenderMode f2962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final RenderMode f2963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final RenderMode f2964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ RenderMode[] f2965d;

    static {
        RenderMode renderMode = new RenderMode("AUTOMATIC", 0);
        f2962a = renderMode;
        RenderMode renderMode2 = new RenderMode("HARDWARE", 1);
        f2963b = renderMode2;
        RenderMode renderMode3 = new RenderMode("SOFTWARE", 2);
        f2964c = renderMode3;
        f2965d = new RenderMode[]{renderMode, renderMode2, renderMode3};
    }

    public static RenderMode valueOf(String str) {
        return (RenderMode) Enum.valueOf(RenderMode.class, str);
    }

    public static RenderMode[] values() {
        return (RenderMode[]) f2965d.clone();
    }
}
