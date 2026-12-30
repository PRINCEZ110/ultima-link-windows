package o;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final double f9359a = Math.cos(Math.toRadians(45.0d));

    public static float a(float f, float f3, boolean z4) {
        if (!z4) {
            return f;
        }
        return (float) (((1.0d - f9359a) * ((double) f3)) + ((double) f));
    }

    public static float b(float f, float f3, boolean z4) {
        if (!z4) {
            return f * 1.5f;
        }
        return (float) (((1.0d - f9359a) * ((double) f3)) + ((double) (f * 1.5f)));
    }
}
