package com.google.android.gms.maps;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class MapsInitializer$Renderer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MapsInitializer$Renderer f3770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final MapsInitializer$Renderer f3771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ MapsInitializer$Renderer[] f3772c;

    static {
        MapsInitializer$Renderer mapsInitializer$Renderer = new MapsInitializer$Renderer("LEGACY", 0);
        f3770a = mapsInitializer$Renderer;
        MapsInitializer$Renderer mapsInitializer$Renderer2 = new MapsInitializer$Renderer("LATEST", 1);
        f3771b = mapsInitializer$Renderer2;
        f3772c = new MapsInitializer$Renderer[]{mapsInitializer$Renderer, mapsInitializer$Renderer2};
    }

    public static MapsInitializer$Renderer valueOf(String str) {
        return (MapsInitializer$Renderer) Enum.valueOf(MapsInitializer$Renderer.class, str);
    }

    public static MapsInitializer$Renderer[] values() {
        return (MapsInitializer$Renderer[]) f3772c.clone();
    }
}
