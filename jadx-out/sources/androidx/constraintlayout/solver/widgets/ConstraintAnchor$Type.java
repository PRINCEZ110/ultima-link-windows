package androidx.constraintlayout.solver.widgets;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ConstraintAnchor$Type {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConstraintAnchor$Type f1148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConstraintAnchor$Type f1149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConstraintAnchor$Type f1150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConstraintAnchor$Type f1151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConstraintAnchor$Type f1152e;
    public static final ConstraintAnchor$Type f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ConstraintAnchor$Type f1153g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ConstraintAnchor$Type f1154h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ ConstraintAnchor$Type[] f1155i;

    /* JADX INFO: Fake field, exist only in values array */
    ConstraintAnchor$Type EF0;

    static {
        ConstraintAnchor$Type constraintAnchor$Type = new ConstraintAnchor$Type("NONE", 0);
        ConstraintAnchor$Type constraintAnchor$Type2 = new ConstraintAnchor$Type("LEFT", 1);
        f1148a = constraintAnchor$Type2;
        ConstraintAnchor$Type constraintAnchor$Type3 = new ConstraintAnchor$Type("TOP", 2);
        f1149b = constraintAnchor$Type3;
        ConstraintAnchor$Type constraintAnchor$Type4 = new ConstraintAnchor$Type("RIGHT", 3);
        f1150c = constraintAnchor$Type4;
        ConstraintAnchor$Type constraintAnchor$Type5 = new ConstraintAnchor$Type("BOTTOM", 4);
        f1151d = constraintAnchor$Type5;
        ConstraintAnchor$Type constraintAnchor$Type6 = new ConstraintAnchor$Type("BASELINE", 5);
        f1152e = constraintAnchor$Type6;
        ConstraintAnchor$Type constraintAnchor$Type7 = new ConstraintAnchor$Type("CENTER", 6);
        f = constraintAnchor$Type7;
        ConstraintAnchor$Type constraintAnchor$Type8 = new ConstraintAnchor$Type("CENTER_X", 7);
        f1153g = constraintAnchor$Type8;
        ConstraintAnchor$Type constraintAnchor$Type9 = new ConstraintAnchor$Type("CENTER_Y", 8);
        f1154h = constraintAnchor$Type9;
        f1155i = new ConstraintAnchor$Type[]{constraintAnchor$Type, constraintAnchor$Type2, constraintAnchor$Type3, constraintAnchor$Type4, constraintAnchor$Type5, constraintAnchor$Type6, constraintAnchor$Type7, constraintAnchor$Type8, constraintAnchor$Type9};
    }

    public static ConstraintAnchor$Type valueOf(String str) {
        return (ConstraintAnchor$Type) Enum.valueOf(ConstraintAnchor$Type.class, str);
    }

    public static ConstraintAnchor$Type[] values() {
        return (ConstraintAnchor$Type[]) f1155i.clone();
    }
}
