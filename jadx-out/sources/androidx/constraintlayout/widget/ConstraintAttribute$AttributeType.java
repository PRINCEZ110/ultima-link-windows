package androidx.constraintlayout.widget;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ConstraintAttribute$AttributeType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConstraintAttribute$AttributeType f1230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConstraintAttribute$AttributeType f1231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConstraintAttribute$AttributeType f1232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConstraintAttribute$AttributeType f1233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConstraintAttribute$AttributeType f1234e;
    public static final ConstraintAttribute$AttributeType f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ConstraintAttribute$AttributeType f1235g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ ConstraintAttribute$AttributeType[] f1236h;

    static {
        ConstraintAttribute$AttributeType constraintAttribute$AttributeType = new ConstraintAttribute$AttributeType("INT_TYPE", 0);
        f1230a = constraintAttribute$AttributeType;
        ConstraintAttribute$AttributeType constraintAttribute$AttributeType2 = new ConstraintAttribute$AttributeType("FLOAT_TYPE", 1);
        f1231b = constraintAttribute$AttributeType2;
        ConstraintAttribute$AttributeType constraintAttribute$AttributeType3 = new ConstraintAttribute$AttributeType("COLOR_TYPE", 2);
        f1232c = constraintAttribute$AttributeType3;
        ConstraintAttribute$AttributeType constraintAttribute$AttributeType4 = new ConstraintAttribute$AttributeType("COLOR_DRAWABLE_TYPE", 3);
        f1233d = constraintAttribute$AttributeType4;
        ConstraintAttribute$AttributeType constraintAttribute$AttributeType5 = new ConstraintAttribute$AttributeType("STRING_TYPE", 4);
        f1234e = constraintAttribute$AttributeType5;
        ConstraintAttribute$AttributeType constraintAttribute$AttributeType6 = new ConstraintAttribute$AttributeType("BOOLEAN_TYPE", 5);
        f = constraintAttribute$AttributeType6;
        ConstraintAttribute$AttributeType constraintAttribute$AttributeType7 = new ConstraintAttribute$AttributeType("DIMENSION_TYPE", 6);
        f1235g = constraintAttribute$AttributeType7;
        f1236h = new ConstraintAttribute$AttributeType[]{constraintAttribute$AttributeType, constraintAttribute$AttributeType2, constraintAttribute$AttributeType3, constraintAttribute$AttributeType4, constraintAttribute$AttributeType5, constraintAttribute$AttributeType6, constraintAttribute$AttributeType7};
    }

    public static ConstraintAttribute$AttributeType valueOf(String str) {
        return (ConstraintAttribute$AttributeType) Enum.valueOf(ConstraintAttribute$AttributeType.class, str);
    }

    public static ConstraintAttribute$AttributeType[] values() {
        return (ConstraintAttribute$AttributeType[]) f1236h.clone();
    }
}
