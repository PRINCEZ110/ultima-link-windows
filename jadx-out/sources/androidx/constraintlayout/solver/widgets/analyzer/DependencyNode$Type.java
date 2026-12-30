package androidx.constraintlayout.solver.widgets.analyzer;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class DependencyNode$Type {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DependencyNode$Type f1161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DependencyNode$Type f1162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final DependencyNode$Type f1163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final DependencyNode$Type f1164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final DependencyNode$Type f1165e;
    public static final DependencyNode$Type f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final DependencyNode$Type f1166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final DependencyNode$Type f1167h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ DependencyNode$Type[] f1168i;

    static {
        DependencyNode$Type dependencyNode$Type = new DependencyNode$Type("UNKNOWN", 0);
        f1161a = dependencyNode$Type;
        DependencyNode$Type dependencyNode$Type2 = new DependencyNode$Type("HORIZONTAL_DIMENSION", 1);
        f1162b = dependencyNode$Type2;
        DependencyNode$Type dependencyNode$Type3 = new DependencyNode$Type("VERTICAL_DIMENSION", 2);
        f1163c = dependencyNode$Type3;
        DependencyNode$Type dependencyNode$Type4 = new DependencyNode$Type("LEFT", 3);
        f1164d = dependencyNode$Type4;
        DependencyNode$Type dependencyNode$Type5 = new DependencyNode$Type("RIGHT", 4);
        f1165e = dependencyNode$Type5;
        DependencyNode$Type dependencyNode$Type6 = new DependencyNode$Type("TOP", 5);
        f = dependencyNode$Type6;
        DependencyNode$Type dependencyNode$Type7 = new DependencyNode$Type("BOTTOM", 6);
        f1166g = dependencyNode$Type7;
        DependencyNode$Type dependencyNode$Type8 = new DependencyNode$Type("BASELINE", 7);
        f1167h = dependencyNode$Type8;
        f1168i = new DependencyNode$Type[]{dependencyNode$Type, dependencyNode$Type2, dependencyNode$Type3, dependencyNode$Type4, dependencyNode$Type5, dependencyNode$Type6, dependencyNode$Type7, dependencyNode$Type8};
    }

    public static DependencyNode$Type valueOf(String str) {
        return (DependencyNode$Type) Enum.valueOf(DependencyNode$Type.class, str);
    }

    public static DependencyNode$Type[] values() {
        return (DependencyNode$Type[]) f1168i.clone();
    }
}
