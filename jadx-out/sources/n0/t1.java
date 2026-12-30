package n0;

import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public abstract class t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Field f9137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Field f9138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Field f9139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f9140d;

    static {
        try {
            Field declaredField = View.class.getDeclaredField("mAttachInfo");
            f9137a = declaredField;
            declaredField.setAccessible(true);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            Field declaredField2 = cls.getDeclaredField("mStableInsets");
            f9138b = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = cls.getDeclaredField("mContentInsets");
            f9139c = declaredField3;
            declaredField3.setAccessible(true);
            f9140d = true;
        } catch (ReflectiveOperationException e7) {
            Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e7.getMessage(), e7);
        }
    }
}
