package androidx.appcompat.widget;

import android.os.Build;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class e3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Method f766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Method f767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Method f768c;

    public static void a() {
        if (Build.VERSION.SDK_INT >= 29) {
            throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
        }
    }
}
