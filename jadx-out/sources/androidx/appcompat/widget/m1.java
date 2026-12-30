package androidx.appcompat.widget;

import android.graphics.drawable.Drawable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Field f884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Field f885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Field f886e;
    public static final Field f;

    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    static {
        Method method;
        Field field;
        Field field2;
        Field field3;
        Field field4;
        boolean z4;
        try {
            Class<?> cls = Class.forName("android.graphics.Insets");
            method = Drawable.class.getMethod("getOpticalInsets", null);
            try {
                field = cls.getField("left");
                try {
                    field2 = cls.getField("top");
                    try {
                        field3 = cls.getField("right");
                        try {
                            field4 = cls.getField("bottom");
                            z4 = true;
                        } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused) {
                            field4 = null;
                            z4 = false;
                        }
                    } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused2) {
                        field3 = null;
                    }
                } catch (ClassNotFoundException unused3) {
                    field2 = null;
                    field3 = field2;
                    field4 = null;
                    z4 = false;
                    if (z4) {
                        f883b = method;
                        f884c = field;
                        f885d = field2;
                        f886e = field3;
                        f = field4;
                        f882a = true;
                        return;
                    }
                    f883b = null;
                    f884c = null;
                    f885d = null;
                    f886e = null;
                    f = null;
                    f882a = false;
                } catch (NoSuchFieldException unused4) {
                    field2 = null;
                    field3 = field2;
                    field4 = null;
                    z4 = false;
                    if (z4) {
                        f883b = method;
                        f884c = field;
                        f885d = field2;
                        f886e = field3;
                        f = field4;
                        f882a = true;
                        return;
                    }
                    f883b = null;
                    f884c = null;
                    f885d = null;
                    f886e = null;
                    f = null;
                    f882a = false;
                } catch (NoSuchMethodException unused5) {
                    field2 = null;
                    field3 = field2;
                    field4 = null;
                    z4 = false;
                    if (z4) {
                        f883b = method;
                        f884c = field;
                        f885d = field2;
                        f886e = field3;
                        f = field4;
                        f882a = true;
                        return;
                    }
                    f883b = null;
                    f884c = null;
                    f885d = null;
                    f886e = null;
                    f = null;
                    f882a = false;
                }
            } catch (ClassNotFoundException unused6) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z4 = false;
                if (z4) {
                    f883b = method;
                    f884c = field;
                    f885d = field2;
                    f886e = field3;
                    f = field4;
                    f882a = true;
                    return;
                }
                f883b = null;
                f884c = null;
                f885d = null;
                f886e = null;
                f = null;
                f882a = false;
            } catch (NoSuchFieldException unused7) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z4 = false;
                if (z4) {
                    f883b = method;
                    f884c = field;
                    f885d = field2;
                    f886e = field3;
                    f = field4;
                    f882a = true;
                    return;
                }
                f883b = null;
                f884c = null;
                f885d = null;
                f886e = null;
                f = null;
                f882a = false;
            } catch (NoSuchMethodException unused8) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z4 = false;
                if (z4) {
                    f883b = method;
                    f884c = field;
                    f885d = field2;
                    f886e = field3;
                    f = field4;
                    f882a = true;
                    return;
                }
                f883b = null;
                f884c = null;
                f885d = null;
                f886e = null;
                f = null;
                f882a = false;
            }
        } catch (ClassNotFoundException unused9) {
            method = null;
            field = null;
        } catch (NoSuchFieldException unused10) {
            method = null;
            field = null;
        } catch (NoSuchMethodException unused11) {
            method = null;
            field = null;
        }
        if (z4) {
            f883b = method;
            f884c = field;
            f885d = field2;
            f886e = field3;
            f = field4;
            f882a = true;
            return;
        }
        f883b = null;
        f884c = null;
        f885d = null;
        f886e = null;
        f = null;
        f882a = false;
    }
}
